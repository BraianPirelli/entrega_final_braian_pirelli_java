package com.libreria.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.libreria.model.Libro;
import com.libreria.service.LibroService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;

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
		return libroService.findBook(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public Libro addBook(@Valid @RequestBody Libro libro) {
		return libroService.addBook(libro);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Libro> updateBook(@PathVariable int id, @Valid @RequestBody Libro libro) {
		Libro actualizado = libroService.updateBook(id, libro);
		if(actualizado == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(actualizado);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable int id) {
		if(libroService.findBook(id).isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		libroService.deleteBook(id);
		return ResponseEntity.noContent().build();
	}
}






