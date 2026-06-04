package com.libreria.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.libreria.exception.ResourceNotFoundException;
import com.libreria.model.Libro;
import com.libreria.service.LibroService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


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
	public ResponseEntity<Libro> findBook(@PathVariable int id) {
		Libro libro = libroService.findBook(id)
				.orElseThrow(() -> new ResourceNotFoundException("Libro", id));
		return ResponseEntity.ok(libro);
	}
	
	@PostMapping
	public ResponseEntity<Libro> addBook(@RequestBody Libro libro) {
		Libro saved = libroService.addBook(libro);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Libro> updateBook(@PathVariable int id, @RequestBody Libro libro) {
		Libro actualizado = libroService.updateBook(id, libro);
		return ResponseEntity.ok(actualizado);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable int id) {
		libroService.deleteBook(id);
		return ResponseEntity.noContent().build();
	}
}






