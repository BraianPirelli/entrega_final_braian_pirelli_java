package com.libreria.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.libreria.model.Libro;
import com.libreria.repository.LibroRepository;

public class LibroServiceImpl implements LibroService{
	private final LibroRepository libroRepository;
	
	@Autowired
	public LibroServiceImpl(LibroRepository libroRepository){
		this.libroRepository = libroRepository;
	}

	@Override
	public List<Libro> listBooks() {
		return libroRepository.findAll();
	}	

	@Override
	public List<Libro> findBook(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean addBook(Libro libro) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateBook(int id, Libro libro) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean deleteBook(int id) {
		// TODO Auto-generated method stub
		return false;
	}
	
}
