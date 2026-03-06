package com;

import javax.persistence.*;

@Entity
@Table(name = "Book_Information")
public class BookInformation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Book_Id")
	private int id;

	@Column(name = "Book_Title", nullable = false)
	private String title;

	@Column(name = "Book_Author", nullable = false)
	private String author;

	@Column(name = "Book_Price", nullable = false)
	private double price;

	public BookInformation() {
	}

	public BookInformation(int id, String title, String author, double price) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "BookInformation [id=" + id + ", title=" + title + ", author=" + author + ", price=" + price + "]";
	}
}