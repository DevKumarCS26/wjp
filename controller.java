package com.example.studentmanagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanagement.Entities.Book;
import com.example.studentmanagement.Entities.Category;
import com.example.studentmanagement.Entities.Publisher;
import com.example.studentmanagement.Service.BookService;

@RestController
@RequestMapping("/REST")
public class Controller {
	
	@Autowired
	private BookService serve;
	
	
	@GetMapping("/Get/country=/{country}")
	public List<Publisher> findPublishersByCountry(@PathVariable String country) {
		return serve.getAllPublishersByCountry(country);
	}
	
	@GetMapping("/Get/category/{category}")
	public ResponseEntity<List<Book>> findAvailableBooksByCategory(@PathVariable Category category){
		List<Book> result = serve.getAllByStatusAndCategory(category);
		
		if (result.isEmpty()) return ResponseEntity.status(404).body(null);
		
		return ResponseEntity.status(200).body(result);
		
	}
	
	
	@PostMapping("/Post")
	public ResponseEntity<String> addNewBook(@RequestBody Book book) {
		String result = serve.addNewBook(book, book.getPublisher().getId());
		
		return ResponseEntity.status(201).body(result);
	}
	
	
	@DeleteMapping("/Delete/{publisher_id}")
	public String deleteByPublisherId(@PathVariable long publisher_id) {
		serve.deleteByStatusAndPublisher(publisher_id);
		
		return "Book deleted";
	}
	
	@PutMapping("/Update/{publisher_id}/{title}/{price}")
	public ResponseEntity<String> updateBook(
	        @PathVariable long publisher_id,
	        @PathVariable String title,
	        @PathVariable int price) {

	    String result = serve.updateByPublisherAndBookTitle(
	        price, publisher_id, title);

	    if (result == null) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                             .body("Book not found");
	    }

	    return ResponseEntity.ok(result);
	}
	
	
}
