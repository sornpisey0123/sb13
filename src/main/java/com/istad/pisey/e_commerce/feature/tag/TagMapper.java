package com.istad.pisey.e_commerce.feature.tag;

import com.istad.pisey.e_commerce.feature.tag.dto.CreateTagRequest;
import com.istad.pisey.e_commerce.feature.tag.dto.TagResponse;
import com.istad.pisey.e_commerce.feature.tag.dto.UpdateTagRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TagMapper {

    Tag mapCreateTagRequestToTag(CreateTagRequest createTagRequest);

    TagResponse mapTagToTagResponse(Tag tag);

    void fromUpdateTagRequest(UpdateTagRequest updateTagRequest, @MappingTarget Tag tag);
}
