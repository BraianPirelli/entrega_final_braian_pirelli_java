package com.libreria.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.libreria.exception.ResourceNotFoundException;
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
	public Libro findBook(Integer id) {
		return findBookOrThrow(id);
	}

	@Override
	public Libro addBook(Libro libro) {
		return libroRepository.save(libro);
	}

	@Override
	public Libro updateBook(Integer id, Libro libro) {
		Libro existing = findBookOrThrow(id);

		existing.setName(libro.getName());
		existing.setPages(libro.getPages());
		existing.setUrlFrontCover(libro.getUrlFrontCover());
		existing.setCategory(libro.getCategory());
		
		return libroRepository.save(existing);
	}

	@Override
	public void deleteBook(Integer id) {
		findBookOrThrow(id);
		libroRepository.deleteById(id);
	}

	private Libro findBookOrThrow(Integer id) {
		return libroRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Libro", id));
	}
}
