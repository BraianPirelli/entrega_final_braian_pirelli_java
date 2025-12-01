package com.libreria.service;

import java.util.List;

import com.libreria.model.Libro;

public interface LibroService {
	
	public List<Libro> listBooks();
	public List<Libro> findBook(int id);
	
	public boolean addBook(Libro libro);
	
	public boolean updateBook(int id, Libro libro);
	
	public boolean deleteBook(int id);
}
