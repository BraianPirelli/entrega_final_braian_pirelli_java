package com.libreria.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.libreria.model.Libro;
import com.libreria.repository.LibroRepository;

@ExtendWith(MockitoExtension.class)
class LibroServiceImplTest {

	@Mock
	private LibroRepository libroRepository;

	@InjectMocks
	private LibroServiceImpl libroService;

	private Libro libro1;
	private Libro libro2;

	@BeforeEach
	void setUp() {
		libro1 = new Libro(1, "Clean Code", 464, "http://example.com/clean.jpg", 1);
		libro2 = new Libro(2, "Refactoring", 448, "http://example.com/refactoring.jpg", 2);
	}

	@Test
	void listBooks_returnsAllBooks() {
		when(libroRepository.findAll()).thenReturn(Arrays.asList(libro1, libro2));

		List<Libro> result = libroService.listBooks();

		assertEquals(2, result.size());
		assertEquals("Clean Code", result.get(0).getName());
		assertEquals("Refactoring", result.get(1).getName());
		verify(libroRepository, times(1)).findAll();
	}

	@Test
	void listBooks_returnsEmptyList() {
		when(libroRepository.findAll()).thenReturn(Collections.emptyList());

		List<Libro> result = libroService.listBooks();

		assertTrue(result.isEmpty());
		verify(libroRepository, times(1)).findAll();
	}

	@Test
	void findBook_existingId_returnsBook() {
		when(libroRepository.findById(1)).thenReturn(Optional.of(libro1));

		Optional<Libro> result = libroService.findBook(1);

		assertTrue(result.isPresent());
		assertEquals("Clean Code", result.get().getName());
		verify(libroRepository, times(1)).findById(1);
	}

	@Test
	void findBook_nonExistingId_returnsEmpty() {
		when(libroRepository.findById(99)).thenReturn(Optional.empty());

		Optional<Libro> result = libroService.findBook(99);

		assertFalse(result.isPresent());
		verify(libroRepository, times(1)).findById(99);
	}

	@Test
	void addBook_savesAndReturnsBook() {
		when(libroRepository.save(any(Libro.class))).thenReturn(libro1);

		Libro result = libroService.addBook(libro1);

		assertNotNull(result);
		assertEquals("Clean Code", result.getName());
		assertEquals(464, result.getPages());
		verify(libroRepository, times(1)).save(libro1);
	}

	@Test
	void updateBook_existingId_updatesAllFields() {
		Libro updated = new Libro(null, "Clean Code 2nd Ed", 500, "http://example.com/clean2.jpg", 3);

		when(libroRepository.findById(1)).thenReturn(Optional.of(libro1));
		when(libroRepository.save(any(Libro.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Libro result = libroService.updateBook(1, updated);

		assertEquals(1, result.getSerialNumber());
		assertEquals("Clean Code 2nd Ed", result.getName());
		assertEquals(500, result.getPages());
		assertEquals("http://example.com/clean2.jpg", result.getUrlFrontCover());
		assertEquals(3, result.getCategory());
		verify(libroRepository).findById(1);
		verify(libroRepository).save(any(Libro.class));
	}

	@Test
	void updateBook_nonExistingId_throwsException() {
		when(libroRepository.findById(99)).thenReturn(Optional.empty());

		assertThrows(NoSuchElementException.class, () -> {
			libroService.updateBook(99, libro1);
		});
		verify(libroRepository).findById(99);
		verify(libroRepository, never()).save(any());
	}

	@Test
	void deleteBook_callsRepositoryDelete() {
		doNothing().when(libroRepository).deleteById(1);

		libroService.deleteBook(1);

		verify(libroRepository, times(1)).deleteById(1);
	}
}
