package com.libreria.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CategoriaTest {

	@Test
	void noArgConstructor_createsInstance() {
		Categoria cat = new Categoria();
		assertNotNull(cat);
		assertEquals(0, cat.getId());
		assertNull(cat.getName());
		assertNull(cat.getDescription());
	}

	@Test
	void allArgConstructor_setsAllFields() {
		Categoria cat = new Categoria(1, "Fiction", "Fiction books");

		assertEquals(1, cat.getId());
		assertEquals("Fiction", cat.getName());
		assertEquals("Fiction books", cat.getDescription());
	}

	@Test
	void settersAndGetters_workCorrectly() {
		Categoria cat = new Categoria();

		cat.setId(2);
		cat.setName("Science");
		cat.setDescription("Science books");

		assertEquals(2, cat.getId());
		assertEquals("Science", cat.getName());
		assertEquals("Science books", cat.getDescription());
	}

	@Test
	void toString_containsAllFields() {
		Categoria cat = new Categoria(1, "Fiction", "Fiction books");

		String result = cat.toString();

		assertTrue(result.contains("id=1"));
		assertTrue(result.contains("name=Fiction"));
		assertTrue(result.contains("description=Fiction books"));
	}
}
