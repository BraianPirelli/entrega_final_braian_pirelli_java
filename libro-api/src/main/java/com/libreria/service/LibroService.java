package com.libreria.service;

import java.util.List;
import java.util.Optional;

import com.libreria.model.Libro;

public interface LibroService {
	
	public List<Libro> listBooks();
	public Optional<Libro> findBook(Integer id);
	
	public Libro addBook(Libro libro);
	
	public Libro updateBook(Integer id, Libro libro);
	
	public void deleteBook(Integer id);
}
