import java.util.Scanner;

public class CrimeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CrimeDAO dao = new CrimeDAO();

        System.out.println("=== CRIME MANAGEMENT SYSTEM ===");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (dao.login(username, password)) {
            System.out.println("\nLogin Successful!\n");
            int choice;
            do {
                System.out.println("------ MENU ------");
                System.out.println("1. Add Criminal");
                System.out.println("2. View Criminals");
                System.out.println("3. Update Criminal");
                System.out.println("4. Delete Criminal");
                System.out.println("5. Search Criminal");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> dao.addCriminal(sc);
                    case 2 -> dao.viewCriminals();
                    case 3 -> dao.updateCriminal(sc);
                    case 4 -> dao.deleteCriminal(sc);
                    case 5 -> dao.searchCriminal(sc);
                    case 6 -> System.out.println("Logging out...");
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } while (choice != 6);
        } else {
            System.out.println("Invalid credentials. Access denied.");
        }

        sc.close();
    }
}
