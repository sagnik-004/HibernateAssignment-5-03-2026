package com;

import java.util.List;
import java.util.Scanner;

import javax.persistence.*;

public class BookServiceImpl implements BookService {

	Scanner sc = new Scanner(System.in);

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("Book_Management_System_By_Using_Hibernate");

	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();

	@Override
	public void addBook() {

		BookInformation book = new BookInformation();

		System.out.println("Enter Title");
		book.setTitle(sc.nextLine());

		System.out.println("Enter Author");
		book.setAuthor(sc.nextLine());

		System.out.println("Enter Price");
		book.setPrice(sc.nextDouble());
		sc.nextLine();

		et.begin();
		em.persist(book);
		et.commit();

		System.out.println("Book Added");
	}

	@Override
	public void viewAllBooks() {

		Query q = em.createQuery("select book from BookInformation book");

		List<BookInformation> list = q.getResultList();

		for (BookInformation b : list) {
			System.out.println();
			System.out.println(b.getId());
			System.out.println(b.getTitle());
			System.out.println(b.getAuthor());
			System.out.println(b.getPrice());
		}
	}

	@Override
	public void updateBookPrice() {

		System.out.println("Enter Book Id");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter Author");
		String author = sc.nextLine();

		BookInformation book = em.find(BookInformation.class, id);

		if (book != null && book.getAuthor().equals(author)) {
			System.out.println("Enter New Price");
			double price = sc.nextDouble();

			et.begin();
			book.setPrice(price);
			et.commit();

			System.out.println("Price Updated");
		} else {
			System.out.println("Book Not Found");
		}
	}

	@Override
	public void deleteBook() {

		System.out.println("Enter Book Id");
		int id = sc.nextInt();

		BookInformation book = em.find(BookInformation.class, id);

		if (book != null) {
			et.begin();
			em.remove(book);
			et.commit();

			System.out.println("Book Deleted");
		} else {
			System.out.println("Book Not Found");
		}
	}

	@Override
	public void displayBookByTitle() {

//        sc.nextLine();

		System.out.println("Enter Title");
		String title = sc.nextLine();

		Query q = em.createQuery("select book from BookInformation book where book.title=:t");

		q.setParameter("t", title);

		List<BookInformation> list = q.getResultList();

		for (BookInformation b : list) {
			System.out.println();
			System.out.println(b.getId());
			System.out.println(b.getTitle());
			System.out.println(b.getAuthor());
			System.out.println(b.getPrice());
		}
	}
}