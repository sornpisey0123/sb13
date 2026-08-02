package com.istad.pisey.e_commerce;

import com.istad.pisey.e_commerce.feature.category.Category;
import com.istad.pisey.e_commerce.feature.category.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ECommerceApiSb13ApplicationTests {

	@Autowired
	private CategoryRepository categoryRepository;

	@Test
	void test_selectCategories(){
		List<Category> categories = categoryRepository.findAll();
		IO.println("=========<Categories>============");
		categories.forEach(category -> {
			IO.println("ID:" + category.getId());
			IO.println("NAME:" + category.getName());
			IO.println("ICON:" + category.getIcon());
			IO.println("IsDeleted:" + category.getIsDeleted());
			IO.println("====================================");
		});
	}

	// Test save data into category table
	@Test
	void test_saveCategory(){
		// Create entity
		Category category = new Category();
		category.setName("Categories");
		category.setIcon("default.icon.png");
		category.setDescription("something about categories");
		category.setIsDeleted(false);
		// Save the entity
		categoryRepository.save(category);
	}

}
