package com.libreria.service;

import java.util.List;

import com.libreria.model.Libro;

public interface LibroService {
	
	List<Libro> listBooks();

	Libro findBook(Integer id);
	
	Libro addBook(Libro libro);
	
	Libro updateBook(Integer id, Libro libro);
	
	void deleteBook(Integer id);
}
