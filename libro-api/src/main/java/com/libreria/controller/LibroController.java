package com.libreria.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.libreria.model.Libro;
import com.libreria.service.LibroService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;



@RestController

@RequestMapping("api/libros")
public class LibroController {

	private LibroService libroService;
	
	@Autowired
	public LibroController(LibroService libroService) {
		this.libroService = libroService;
	}
	
	@GetMapping
	public List<Libro> listBooks() {
		return libroService.listBooks();
	}
	
	@GetMapping("/{id}")
	public List<Libro> findBook(@RequestParam int id) {
		return libroService.findBook(id);
	}
	
	@PostMapping()
	public boolean addBook(@RequestBody Libro libro) {
		return libroService.addBook(libro);
	}
	
	
	@PutMapping("/{id}")
	public boolean updateBook(@PathVariable int id, @RequestBody Libro libro) {
		return libroService.updateBook(id, libro);
	}
	
	@DeleteMapping("/{id}")
	public boolean deleteBook(@PathVariable int id) {
		return libroService.deleteBook(id);
	}
}
