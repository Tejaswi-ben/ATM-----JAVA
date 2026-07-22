import java.util.Scanner;
class Book {
 String title;
 String author;
 boolean isAvailable;
 public Book(String title, String author) {
 this.title = title;
 this.author = author;
 this.isAvailable = true;
 }
}
class Library {
 private Book[] books;
 private int bookCount;
 public Library(int size) {
 books = new Book[size];
 bookCount = 0;
 }
 public void addBook(String title, String author) {
 if (bookCount < books.length) {
 books[bookCount] = new Book(title, author);
 bookCount++;
 } else {
 System.out.println("Library is full!");
 }
 }
 public void viewBooks() {
      System.out.println("\nBooks in Library:");
      for (int i = 0; i < bookCount; i++) {
         String status = books[i].isAvailable ? "(Available)" : "(Borrowed)";
         System.out.println((i + 1) + ". " + books[i].title + " by " + books[i].author + " " + status);
      }
 }
public void borrowBook(int bookIndex) {
 if (bookIndex >= 1 && bookIndex <= bookCount && books[bookIndex - 1].isAvailable) {
 books[bookIndex - 1].isAvailable = false;
 System.out.println("You have borrowed: " + books[bookIndex - 1].title);
 } else {
 System.out.println("Book not available or invalid selection.");
 }
 }
 public void returnBook(int bookIndex) {
 if (bookIndex >= 1 && bookIndex <= bookCount && !books[bookIndex - 1].isAvailable) {
 books[bookIndex - 1].isAvailable = true;
 System.out.println("You have returned: " + books[bookIndex - 1].title);
 } else {
 System.out.println("Invalid book return.");
 }
 }
}
public class LibraryManagementSystem {
      public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         Library library = new Library(5); // Create a library with 5 books
         library.addBook("The Great Gatsby", "F. Scott Fitzgerald");
         library.addBook("1984", "George Orwell");
         library.addBook("To Kill a Mockingbird", "Harper Lee");
         library.addBook("Moby Dick", "Herman Melville");
         library.addBook("The Odyssey", "Homer");

         int choice = 0;
         do {
            // Display Menu
            System.out.println("\nLibrary Management System:");
            System.out.println("1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String line = scanner.nextLine().trim();
            try {
               choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
               System.out.println("Invalid input. Please enter a number between 1 and 4.");
               continue;
            }

            switch (choice) {
               case 1:
                  library.viewBooks();
                  break;
               case 2:
                  System.out.print("Enter book number to borrow: ");
                  try {
                     int borrowIndex = Integer.parseInt(scanner.nextLine().trim());
                     library.borrowBook(borrowIndex);
                  } catch (NumberFormatException e) {
                     System.out.println("Invalid book number.");
                  }
                  break;
               case 3:
                  System.out.print("Enter book number to return: ");
                  try {
                     int returnIndex = Integer.parseInt(scanner.nextLine().trim());
                     library.returnBook(returnIndex);
                  } catch (NumberFormatException e) {
                     System.out.println("Invalid book number.");
                  }
                  break;
               case 4:
                  System.out.println("Exiting the system. Thank you for using the Library Management System.");
                  break;
               default:
                  System.out.println("Invalid choice! Please try again.");
            }
         } while (choice != 4);
         scanner.close();
      }
}