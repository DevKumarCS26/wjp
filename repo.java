REPO

package com.example.studentmanagement.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentmanagement.Entities.Book;
import com.example.studentmanagement.Entities.Category;
import com.example.studentmanagement.Entities.Publisher;
import com.example.studentmanagement.Entities.Status;



public interface BookRepo extends JpaRepository<Book, Long>{
	
	List<Book> findByStatusAndCategory(Status status, Category category);
	void deleteByStatusAndPublisher(Status status, Publisher publisher);
	Book findByPublisher_IdAndTitle(long publisher_id, String title);
}


---

package com.example.studentmanagement.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentmanagement.Entities.Publisher;

public interface PublisherRepo extends JpaRepository<Publisher, Long>{
	
	public List<Publisher> findByCountry(String country);
}
