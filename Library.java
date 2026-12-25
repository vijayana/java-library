import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class Library {
    static ArrayList<Book> books = new ArrayList<>();

    static void save() {
        try {
            PrintWriter out = new PrintWriter("books.txt");
            for (Book b : books) out.println(b.title + "," + b.author + "," + b.isBorrowed);
            out.close();
        } catch (IOException e) { System.out.println("Save error"); }
    }

    static void load() {
        try {
            BufferedReader in = new BufferedReader(new FileReader("books.txt"));
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split(",");
                Book b = new Book(p[0], p[1]);
                b.isBorrowed = Boolean.parseBoolean(p[2]);
                books.add(b);
            }
            in.close();
        } catch (IOException e) { /* first run, no file yet */ }
    }

    public static void main(String[] args) {
        load();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Add  2. List  3. Borrow  4. Return  5. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                System.out.print("Title: ");
                String title = sc.nextLine();
                System.out.print("Author: ");
                books.add(new Book(title, sc.nextLine()));
                save();
                System.out.println("Added");
            } else if (choice == 2) {
                if (books.isEmpty()) System.out.println("No books");
                for (int i = 0; i < books.size(); i++) System.out.println((i + 1) + ". " + books.get(i));
            } else if (choice == 3 || choice == 4) {
                System.out.print("Book number: ");
                int n = sc.nextInt() - 1;
                sc.nextLine();
                if (n < 0 || n >= books.size()) System.out.println("Invalid number");
                else {
                    Book b = books.get(n);
                    if (choice == 3 && b.isBorrowed) System.out.println("Already borrowed");
                    else if (choice == 4 && !b.isBorrowed) System.out.println("Not borrowed");
                    else {
                        b.isBorrowed = (choice == 3);
                        save();
                        System.out.println((choice == 3 ? "Borrowed: " : "Returned: ") + b.title);
                    }
                }
            } else if (choice == 5) {
                System.out.println("Bye");
                break;
            } else System.out.println("Invalid choice");
        }
        sc.close();
    }
}
