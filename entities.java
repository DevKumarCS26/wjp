ENTITIES

package com.example.studentmanagement.Entities;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity	
@Table(name = "publisher")
public class Publisher {
	
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private long id; //auto incr, pk
	
	@Column(name = "name", length = 100, unique = true)
	private String name; //unique
	
	@Column(name = "email", length = 100, unique = true)
	private String email; //Unique
	
	@Column(name = "country", length = 100)
	private String country;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "publisher_type", length = 100)
	private PublisherType publisherType;
	
	@Column(name = "est_date", length = 100)
	private LocalDate establishedDate;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public PublisherType getPublisherType() {
		return publisherType;
	}

	public void setPublisherType(PublisherType publisherType) {
		this.publisherType = publisherType;
	}

	public LocalDate getEstablishedDate() {
		return establishedDate;
	}

	public void setEstablishedDate(LocalDate establishedDate) {
		this.establishedDate = establishedDate;
	}
	
}

-----


package com.example.studentmanagement.Entities;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "book")
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name = "title", nullable = false)
	private String title;
	
	@Column(name = "auth", nullable = false)
	private String author;
	
	@Column(name = "price", nullable = false)
	private int price;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "category", nullable = false)
	private Category category;
	
	@Column(name = "pubDate", nullable = false)
	private LocalDate publishedDate;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false)
	private Status status;
	
	@ManyToOne
	@JoinColumn(name = "publisher_id", nullable = false)
	private Publisher publisher;
	
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}


	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public LocalDate getPublishedDate() {
		return publishedDate;
	}

	public void setPublishedDate(LocalDate publishedDate) {
		this.publishedDate = publishedDate;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public Publisher getPublisher() {
		return publisher;
	}

	public void setPublisher(Publisher publisher) {
		this.publisher = publisher;
	}
	
}

