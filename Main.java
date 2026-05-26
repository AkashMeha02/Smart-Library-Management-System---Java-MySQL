import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== SMART LIBRARY SYSTEM =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Register Student");
            System.out.println("3. Student Login");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (LibraryService.adminLogin()) {
                        adminMenu();
                    } else {
                        System.out.println("Invalid Admin!");
                    }
                    break;

                case 2:
                    LibraryService.registerStudent();
                    break;

                case 3:
                    int id = LibraryService.studentLogin();
                    if (id != -1) studentMenu();
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }

    public static void adminMenu() throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Logout");

            int ch = sc.nextInt();

            switch (ch) {

                case 1: LibraryService.addBook(); break;
                case 2: LibraryService.viewBooks(); break;
                case 3: LibraryService.issueBook(); break;
                case 4: LibraryService.returnBook(); break;
                case 5: return;
            }
        }
    }

    public static void studentMenu() throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. Search Book");
            System.out.println("2. Logout");

            int ch = sc.nextInt();

            switch (ch) {

                case 1: LibraryService.searchBook(); break;
                case 2: return;
            }
        }
    }
}