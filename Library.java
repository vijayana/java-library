import java.util.Scanner;
import java.util.ArrayList;

public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> titles = new ArrayList<>();
        ArrayList<Boolean> borrowed = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add  2. List  3. Borrow  4. Return  5. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Title: ");
                titles.add(sc.nextLine());
                borrowed.add(false);
                System.out.println("Added");
            } else if (choice == 2) {
                if (titles.isEmpty()) System.out.println("No books");
                for (int i = 0; i < titles.size(); i++) {
                    System.out.println((i + 1) + ". " + titles.get(i) + " | Borrowed: " + borrowed.get(i));
                }
            } else if (choice == 3 || choice == 4) {
                System.out.print("Book number: ");
                int n = sc.nextInt() - 1;
                sc.nextLine();
                if (n < 0 || n >= titles.size()) System.out.println("Invalid number");
                else if (choice == 3 && borrowed.get(n)) System.out.println("Already borrowed");
                else if (choice == 4 && !borrowed.get(n)) System.out.println("Not borrowed");
                else {
                    borrowed.set(n, choice == 3);
                    System.out.println((choice == 3 ? "Borrowed: " : "Returned: ") + titles.get(n));
                }
            } else if (choice == 5) {
                System.out.println("Bye");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}
