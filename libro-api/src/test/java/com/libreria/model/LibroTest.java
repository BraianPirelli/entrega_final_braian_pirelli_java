package com.libreria.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LibroTest {

	@Test
	void noArgConstructor_createsInstance() {
		Libro libro = new Libro();
		assertNotNull(libro);
		assertNull(libro.getSerialNumber());
		assertNull(libro.getName());
		assertEquals(0, libro.getPages());
		assertNull(libro.getUrlFrontCover());
		assertEquals(0, libro.getCategory());
	}

	@Test
	void allArgConstructor_setsAllFields() {
		Libro libro = new Libro(1, "Clean Code", 464, "http://example.com/clean.jpg", 1);

		assertEquals(1, libro.getSerialNumber());
		assertEquals("Clean Code", libro.getName());
		assertEquals(464, libro.getPages());
		assertEquals("http://example.com/clean.jpg", libro.getUrlFrontCover());
		assertEquals(1, libro.getCategory());
	}

	@Test
	void settersAndGetters_workCorrectly() {
		Libro libro = new Libro();

		libro.setSerialNumber(5);
		libro.setName("Test Book");
		libro.setPages(200);
		libro.setUrlFrontCover("http://example.com/test.jpg");
		libro.setCategory(3);

		assertEquals(5, libro.getSerialNumber());
		assertEquals("Test Book", libro.getName());
		assertEquals(200, libro.getPages());
		assertEquals("http://example.com/test.jpg", libro.getUrlFrontCover());
		assertEquals(3, libro.getCategory());
	}

	@Test
	void toString_containsAllFields() {
		Libro libro = new Libro(1, "Clean Code", 464, "http://example.com/clean.jpg", 1);

		String result = libro.toString();

		assertTrue(result.contains("serialNumber=1"));
		assertTrue(result.contains("name=Clean Code"));
		assertTrue(result.contains("pages=464"));
		assertTrue(result.contains("urlFrontCover=http://example.com/clean.jpg"));
		assertTrue(result.contains("category=1"));
	}
}
