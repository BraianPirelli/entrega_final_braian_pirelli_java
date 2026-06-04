package com.libreria.controller;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.libreria.model.Libro;
import com.libreria.service.LibroService;

@WebMvcTest(LibroController.class)
class LibroControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private LibroService libroService;

	private final ObjectMapper objectMapper = new ObjectMapper();

	private Libro libro1;
	private Libro libro2;

	@BeforeEach
	void setUp() {
		libro1 = new Libro(1, "Clean Code", 464, "http://example.com/clean.jpg", 1);
		libro2 = new Libro(2, "Refactoring", 448, "http://example.com/refactoring.jpg", 2);
	}

	@Test
	void listBooks_returnsAllBooks() throws Exception {
		when(libroService.listBooks()).thenReturn(Arrays.asList(libro1, libro2));

		mockMvc.perform(get("/api/libros"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)))
				.andExpect(jsonPath("$[0].name", is("Clean Code")))
				.andExpect(jsonPath("$[1].name", is("Refactoring")));
	}

	@Test
	void listBooks_returnsEmptyList() throws Exception {
		when(libroService.listBooks()).thenReturn(Collections.emptyList());

		mockMvc.perform(get("/api/libros"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(0)));
	}

	@Test
	void findBook_existingId_returnsBook() throws Exception {
		when(libroService.findBook(1)).thenReturn(Optional.of(libro1));

		mockMvc.perform(get("/api/libros/1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name", is("Clean Code")))
				.andExpect(jsonPath("$.pages", is(464)))
				.andExpect(jsonPath("$.serialNumber", is(1)));
	}

	@Test
	void findBook_nonExistingId_returns404() throws Exception {
		when(libroService.findBook(99)).thenReturn(Optional.empty());

		mockMvc.perform(get("/api/libros/99"))
				.andExpect(status().isNotFound());
	}

	@Test
	void addBook_returnsCreatedBook() throws Exception {
		when(libroService.addBook(any(Libro.class))).thenReturn(libro1);

		mockMvc.perform(post("/api/libros")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(libro1)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name", is("Clean Code")))
				.andExpect(jsonPath("$.pages", is(464)));
	}

	@Test
	void updateBook_existingId_returnsUpdatedBook() throws Exception {
		Libro updated = new Libro(1, "Clean Code 2nd Ed", 500, "http://example.com/clean2.jpg", 3);
		when(libroService.updateBook(eq(1), any(Libro.class))).thenReturn(updated);

		mockMvc.perform(put("/api/libros/1")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(updated)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name", is("Clean Code 2nd Ed")))
				.andExpect(jsonPath("$.pages", is(500)));
	}

	@Test
	void updateBook_nonExistingId_returns404() throws Exception {
		when(libroService.updateBook(eq(99), any(Libro.class))).thenReturn(null);

		mockMvc.perform(put("/api/libros/99")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(libro1)))
				.andExpect(status().isNotFound());
	}

	@Test
	void deleteBook_existingId_returnsNoContent() throws Exception {
		when(libroService.findBook(1)).thenReturn(Optional.of(libro1));
		doNothing().when(libroService).deleteBook(1);

		mockMvc.perform(delete("/api/libros/1"))
				.andExpect(status().isNoContent());

		verify(libroService).deleteBook(1);
	}

	@Test
	void deleteBook_nonExistingId_returns404() throws Exception {
		when(libroService.findBook(99)).thenReturn(Optional.empty());

		mockMvc.perform(delete("/api/libros/99"))
				.andExpect(status().isNotFound());

		verify(libroService, never()).deleteBook(99);
	}
}
