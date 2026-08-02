package com.istad.pisey.e_commerce.feature.tag;

import com.istad.pisey.e_commerce.feature.tag.dto.CreateTagRequest;
import com.istad.pisey.e_commerce.feature.tag.dto.TagResponse;
import com.istad.pisey.e_commerce.feature.tag.dto.UpdateTagRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class TagServiceImplTest {

    @Autowired
    private TagRepository.TagService tagService;

    @Test
    void testCrud() {
        // Create
        CreateTagRequest createRequest = new CreateTagRequest("Test Tag");
        TagResponse created = tagService.createNew(createRequest);
        assertNotNull(created.id());
        assertEquals("Test Tag", created.name());
        assertFalse(created.isDeleted());

        // Find by ID
        TagResponse found = tagService.findById(created.id());
        assertEquals(created.id(), found.id());
        assertEquals("Test Tag", found.name());

        // Update
        UpdateTagRequest updateRequest = new UpdateTagRequest("Updated Tag");
        TagResponse updated = tagService.updateById(created.id(), updateRequest);
        assertEquals("Updated Tag", updated.name());

        // Find all
        Page<TagResponse> all = tagService.findAll(PageRequest.of(0, 10));
        assertTrue(all.getTotalElements() > 0);

        // Delete
        tagService.deleteById(created.id());
        assertThrows(Exception.class, () -> tagService.findById(created.id()));
    }
}
