package exercicio01;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager();
        Seller seller = new Seller();
        Attendant attendant = new Attendant();

        String name, email, password;

        Employee user = new Employee();
        ArrayList<Employee> systemUser = new ArrayList<>();
        Scanner scan = new Scanner(System.in);
        String operation;

        systemUser.add(new Manager("david", "dks@gmail","2101", true));
        systemUser.add(new Seller("cr","g@cr","2702", false));
        systemUser.add(new Attendant("Ing","din@hot.com","2508",false));

        System.out.println("Class hierarchy!");
        System.out.println("Store management system");

        do {
            System.out.print("""
                1 - Login
                2 - Exit system
                """);

            operation = scan.nextLine();
            switch (operation) {

                case "1", "login" -> {
                    System.out.print("Name: ");
                    name = scan.nextLine();
                    System.out.print("Password: ");
                    password = scan.nextLine();

                    for (Employee employee : systemUser) {
                        if (employee.getName().equals(name)) {
                            user = employee;
                            break;
                        }
                    }
                    user.login(name, password);
                }

                case "2", "exit system" -> System.exit(0);

                default -> System.out.println("Option does not exist");

            }
        }while(!user.getUserOn());

        System.out.printf("Name: %s - Admin: %s\n", user.getName(), user.getAdmin());

        while(user.getUserOn()){

            System.out.println("Operation of user: ");
            System.out.print("""
                    1 - Update profile
                    2 - Update password
                    3 - Generate financial report
                    4 - Consult sales
                    5 - New sale
                    6 - Received payment
                    7 - logout
                    """);

            operation = scan.nextLine();

            switch (operation) {
                case "1", "update profile" -> {
                    System.out.print("New Name: ");
                    name = scan.nextLine();
                    System.out.print("New Email: ");
                    email = scan.nextLine();
                    System.out.print("New Password: ");
                    password = scan.nextLine();

                    user.updateProfile(name, email, password);
                    System.out.printf("Name: %s - Email: %s - Password: %s\n", user.getName(), user.getEmail(), user.getPassword());
                }
                case "2", "update password" -> {
                    System.out.print("New Password: ");
                    password = scan.nextLine();

                    user.updatePassword(password);

                    System.out.printf("New password: %s\n", user.getPassword());

                }

                case "3", "Generate financial report" ->
                        manager.generateFinancialReport(seller.getSalesCount(), attendant.getCashBalance(), user.getAdmin());

                case "4", "Consult sales" -> manager.consultSales(seller.getSalesCount(), user.getAdmin());

                case "5", "New sale" -> seller.newSale();

                case "6", "Received payment" -> {
                    System.out.print("Product value:");
                    int value = scan.nextInt();
                    attendant.receivedPayment(value);
                    scan.nextLine();
                }

                case "7", "Logout" -> user.logout();
            }
        }
    }
}