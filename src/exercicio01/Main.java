/*
Exercício focado em hierarquia de classes, herança e polimorfismo
Employee define características e comportamentos comuns, e Manager,
Seller e Attendant herdam esses métodos e sobrescrevem.

 */
package exercicio01;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Employee user = null;
        StoreBalance store = new StoreBalance();

        String name, email, password;

        ArrayList<Employee> systemUser = new ArrayList<>();
        Scanner scan = new Scanner(System.in);
        String operation;

        systemUser.add(new Manager("Manager", "manager@email.com","001"));
        systemUser.add(new Seller("Seller","seller@gmail.com","002"));
        systemUser.add(new Attendant("Attendant","attendant@outlook.com","003"));

        System.out.println("Class hierarchy!");
        System.out.println("Store management system");

        do {
            System.out.print("""
                1 - Login
                2 - Exit system
                """);

            operation = scan.nextLine();
            switch (operation) {

                case "1", "Login" -> {
                    System.out.print("Name: ");
                    name = scan.nextLine();
                    System.out.print("Password: ");
                    password = scan.nextLine();

                    for (int i = 0; i < systemUser.size(); i++) {
                        if (systemUser.get(i).getName().equals(name)) {
                            user = systemUser.get(i);
                            break;
                        }
                    }
                    if (user != null) {
                        user.login(name, password);
                    }else{
                        System.out.println("User not found");
                    }
                }
                case "2", "Exit system" -> System.exit(0);

                default -> System.out.println("Option does not exist");

            }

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
                        7 - Logout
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

                    case "3", "Generate financial report" -> user.generateFinancialReport(store.getSalesCount(), store.getCashBalance());

                    case "4", "Consult sales" -> user.consultSales(store.getSalesCount());

                    case "5", "New sale" -> {
                        user.newSale();
                        store.setSalesCount(user.getSalesCount());
                    }

                    case "6", "Received payment" -> {
                        System.out.print("Product value:");
                        int value = scan.nextInt();
                        user.receivedPayment(value);
                        store.setCashBalance(user.getCashBalance());
                        scan.nextLine();
                    }

                    case "7", "Logout" -> user.logout();
                }
            }
        }while(!user.getUserOn());
    }
}