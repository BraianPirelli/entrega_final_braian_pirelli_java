package com.libreria.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.libreria.model.Libro;
import com.libreria.service.LibroService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/libros")
public class LibroController {

	private final LibroService libroService;

	@Autowired
	public LibroController(LibroService libroService) {
		this.libroService = libroService;
	}

	@GetMapping
	public List<Libro> listBooks() {
		return libroService.listBooks();
	}

	@GetMapping("/{id}")
	public Libro findBook(@PathVariable int id) {
		return libroService.findBook(id);
	}

	@PostMapping
	public Libro addBook(@RequestBody Libro libro) {
		return libroService.addBook(libro);
	}

	@PutMapping("/{id}")
	public Libro updateBook(@PathVariable int id, @RequestBody Libro libro) {
		return libroService.updateBook(id, libro);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable int id) {
		libroService.deleteBook(id);
		return ResponseEntity.noContent().build();
	}
}
