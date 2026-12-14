/**
 *
 */
package com.sivalabs.jcart.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.sivalabs.jcart.entities.Category;

/**
 * @author rajakolli
 *
 */
@RunWith(SpringRunner.class)
@DataJpaTest
public class CategoryRepositoryTest {

	@PersistenceContext
	EntityManager entityManager;

	@Autowired
	CategoryRepository categoryRepository;

	private String description = "JUNIT Description";

	private String name = "JUNIT";

	/**
	 * Test method for
	 * {@link com.sivalabs.jcart.catalog.CategoryRepository#getByName(java.lang.String)}.
	 */
	@Test
	public void testGetByName() {
		Category category = new Category();
		category.setName(name);
		category.setDescription(description);
		entityManager.persist(category);

		Category persistedCategory = categoryRepository.getByName(name);
		assertNotNull(persistedCategory);
		assertNotNull(persistedCategory.getId());
		assertEquals(description, persistedCategory.getDescription());
	}

}
