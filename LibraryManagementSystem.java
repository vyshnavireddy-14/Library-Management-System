import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Book implements Serializable {
    String id;
    String title;
    String author;
    int year;

    Book(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String toString() {
        return "ID: " + id +
               ", Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }
}

class Library {
    private ArrayList<Book> books;
    private final String FILE_NAME = "library.dat";

    Library() {
        books = loadBooks();
    }

    @SuppressWarnings("unchecked")
    private ArrayList<Book> loadBooks() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (ArrayList<Book>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private void saveBooks() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    void addBook(Book book) {
        for (Book b : books) {
            if (b.id.equals(book.id)) {
                System.out.println("Book ID already exists.");
                return;
            }
        }
        books.add(book);
        saveBooks();
        System.out.println("Book added successfully.");
    }

    void removeBook(String id) {
        for (Book b : books) {
            if (b.id.equals(id)) {
                books.remove(b);
                saveBooks();
                System.out.println("Book removed successfully.");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void searchBook(String keyword) {
        boolean found = false;
        for (Book b : books) {
            if (b.title.toLowerCase().contains(keyword.toLowerCase()) ||
                b.author.toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("Library Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. View All Books");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    try {
                        System.out.print("Enter Book ID: ");
                        String id = sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Year: ");
                        int year = Integer.parseInt(sc.nextLine());

                        if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
                            System.out.println("All fields are required.");
                            break;
                        }

                        library.addBook(new Book(id, title, author, year));
                    } catch (NumberFormatException e) {
                        System.out.println("Year must be a number.");
                    }
                    break;

                case "2":
                    System.out.print("Enter Book ID to remove: ");
                    library.removeBook(sc.nextLine());
                    break;

                case "3":
                    System.out.print("Enter title or author to search: ");
                    library.searchBook(sc.nextLine());
                    break;

                case "4":
                    library.displayBooks();
                    break;

                case "5":
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Select 1–5.");
            }
        }
    }
}