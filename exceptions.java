package com.example.studentmanagement.Controller;

import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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
    public ResponseEntity<List<Publisher>> findPublishersByCountry(@PathVariable String country) {
        return ResponseEntity.ok(serve.getAllPublishersByCountry(country));
    }

    @GetMapping("/Get/category/{category}")
    public ResponseEntity<List<Book>> findAvailableBooksByCategory(@PathVariable Category category) {
        return ResponseEntity.ok(serve.getAllByStatusAndCategory(category));
    }

    @PostMapping("/Post")
    public ResponseEntity<String> addNewBook(@RequestBody Book book) {
        if (book.getPublisher() == null) {
            return ResponseEntity.badRequest().body("Publisher is required");
        }
        try {
            String result = serve.addNewBook(book, book.getPublisher().getId());
            return ResponseEntity.status(201).body(result);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(404).body("Publisher not found");
        }
    }

    @DeleteMapping("/Delete/{publisher_id}")
    public ResponseEntity<String> deleteByPublisherId(@PathVariable long publisher_id) {
        try {
            String result = serve.deleteByStatusAndPublisher(publisher_id);
            return ResponseEntity.ok(result);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(404).body("Publisher not found");
        }
    }

    @PutMapping("/Update/{publisher_id}/{title}/{price}")
    public ResponseEntity<String> updateBook(@PathVariable long publisher_id,
            @PathVariable String title, @PathVariable int price) {
        if (price < 0) {
            return ResponseEntity.badRequest().body("Price cannot be negative");
        }
        String result = serve.updateByPublisherAndBookTitle(price, publisher_id, title);
        if (result == null) {
            return ResponseEntity.status(404).body("Book not found");
        }
        return ResponseEntity.ok(result);
    }
}
