package com.nit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.nit.model.*;

@RestController
@RequestMapping("/books")
public class Controller {

	@PostMapping("/book")
	public ResponseEntity<Book> getAllBook() {

		Book b = new Book();
		b.setId(1);
		b.setAuthor("Ramkrusha");
		b.setPrice(200D);
		b.setTitle("Narayana");

		return new ResponseEntity<Book>(b, HttpStatus.OK);
	}

}
