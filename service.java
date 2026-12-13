SERVICE

package com.example.studentmanagement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.Entities.Book;
import com.example.studentmanagement.Entities.Category;
import com.example.studentmanagement.Entities.Publisher;
import com.example.studentmanagement.Entities.Status;
import com.example.studentmanagement.Repository.BookRepo;
import com.example.studentmanagement.Repository.PublisherRepo;

import jakarta.transaction.Transactional;

@Service
public class BookService {
	
	@Autowired
	BookRepo b_repo;
	
	@Autowired
	PublisherRepo p_repo;
	
	
	public List<Publisher> getAllPublishersByCountry(String country){
		return p_repo.findByCountry(country);
	}
	
	public String addNewBook(Book book, long publisher_id) {
		
		Publisher publisher = p_repo.findById(publisher_id).orElseThrow();
		
		book.setPublisher(publisher);
		
		b_repo.save(book);
		return book.getTitle() + " Added to the database!";
	}
	
	public List<Book> getAllByStatusAndCategory(Category category){
		return b_repo.findByStatusAndCategory(Status.AVAILABLE, category);
	}
	
	@Transactional
	public String deleteByStatusAndPublisher(long publisher_id) {
		
		Publisher publisher = p_repo.findById(publisher_id).orElseThrow();
		
		b_repo.deleteByStatusAndPublisher(Status.OUT_OF_STOCK, publisher);
		return "Data deleted";
	}
	
	@Transactional
	public String updateByPublisherAndBookTitle(int price, long publisher_id, String title) {
		
		Book book = b_repo.findByPublisher_IdAndTitle(publisher_id, title);
		
		if(book == null) return null;
		
		book.setPrice(price);
		return "Price for book " + title + " Updated to " + price + "Rs.";
	}
	
	

}


