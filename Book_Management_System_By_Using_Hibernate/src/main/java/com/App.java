package com;

import java.util.Scanner;

public class App {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		BookService service = new BookServiceImpl();

		while (true) {
			System.out.println("\n1 Add Book");
			System.out.println("2 View All Books");
			System.out.println("3 Update Book Price");
			System.out.println("4 Delete Book");
			System.out.println("5 Display Book By Title");
			System.out.println("6 Exit");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				service.addBook();
				break;

			case 2:
				service.viewAllBooks();
				break;

			case 3:
				service.updateBookPrice();
				break;

			case 4:
				service.deleteBook();
				break;

			case 5:
				service.displayBookByTitle();
				break;

			case 6:
				System.exit(0);

			default:
				System.out.println("Invalid Choice");
			}
		}
	}
}