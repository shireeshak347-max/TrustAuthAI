import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AuthService authService = new AuthService();

        int choice;

        System.out.println("==============================================");
        System.out.println("             🔐 TRUSTAUTH AI");
        System.out.println(" Adaptive Risk-Based E-Authentication System");
        System.out.println("==============================================");

        do {

            System.out.println();
            System.out.println("--------------- MAIN MENU ----------------");
            System.out.println("1. Register User");
            System.out.println("2. Login");
            System.out.println("3. Logout");
            System.out.println("4. Exit");
            System.out.println("--------------------------------------------");

            System.out.print("Enter your choice: ");

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Please enter a valid number.");
                choice = 0;
            }

            switch (choice) {

                case 1:
                    authService.register(scanner);
                    break;

                case 2:
                    authService.login(scanner);
                    break;

                case 3:
                    authService.logout();
                    break;

                case 4:
                    System.out.println();
                    System.out.println("Thank you for using TrustAuth AI! 🔐");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        scanner.close();
    }
}