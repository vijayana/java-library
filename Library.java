import java.util.Scanner;

public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        boolean isBorrowed = false;

        while (true) {
            System.out.println("\n1. Borrow  2. Return  3. Show  4. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                if (isBorrowed) System.out.println("Already borrowed");
                else { isBorrowed = true; System.out.println("Borrowed: " + title); }
            } else if (choice == 2) {
                if (!isBorrowed) System.out.println("Not borrowed");
                else { isBorrowed = false; System.out.println("Returned: " + title); }
            } else if (choice == 3) {
                System.out.println(title + " by " + author + " | Borrowed: " + isBorrowed);
            } else if (choice == 4) {
                System.out.println("Bye");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}
