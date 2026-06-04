package com.libreria.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.libreria.model.Libro;
import com.libreria.repository.LibroRepository;

@Service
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
	public Optional<Libro> findBook(Integer id) {
		return libroRepository.findById(id);
	}

	@Override
	public Libro addBook(Libro libro) {
		return libroRepository.save(libro);
	}

	@Override
	public Libro updateBook(Integer id, Libro libro) {
		Optional<Libro> auxR = libroRepository.findById(id);
		if (auxR.isEmpty()) {
			return null;
		}
		Libro aux = auxR.get();

		aux.setName(libro.getName());
		aux.setPages(libro.getPages());
		aux.setUrlFrontCover(libro.getUrlFrontCover());
		aux.setCategory(libro.getCategory());
		
		return libroRepository.save(aux);
	}

	@Override
	public void deleteBook(Integer id) {	
		libroRepository.deleteById(id);
	}
	
}
