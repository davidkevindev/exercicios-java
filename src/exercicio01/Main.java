package exercicio01;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String name, email, password;

        Employee user = new Employee();
        ArrayList<Employee> systemUser = new ArrayList<>();
        Scanner scan = new Scanner(System.in);
        String operation;

        systemUser.add(new Manager("david", "dks@gmail","2101"));
        systemUser.add(new Seller("cr","g@cr","2702"));
        systemUser.add(new Attendant("Ing","din@hot.com","2508"));

        System.out.println("Class hierarchy!");
        System.out.println("Store management system");
        System.out.print("""
                1 - Login
                2 - Logout
                """);

        operation = scan.nextLine();

        switch (operation) {

            case "1","login" -> {
                System.out.print("Name: ");
                name = scan.nextLine();
                System.out.print("Password: ");
                password = scan.nextLine();

                for(int i = 0; i < systemUser.size(); i++){
                    if(systemUser.get(i).getName().equals(name)){
                        user = systemUser.get(i);
                        break;
                    }
                }
                user.login(name, password);
            }

            case "logout" -> user.logout();

        }

        while(user.userOn){
            System.out.println("Operation of user: " + user.getClass());
            System.out.println();
            switch (operation){
                case "1", "update profile" -> {
                    System.out.print("New Name: ");
                    name = scan.nextLine();
                    System.out.print("New Email: ");
                    email = scan.nextLine();
                    System.out.print("New Password: ");
                    password = scan.nextLine();

                    user.updateProfile(name, email, password, user.getUserOn());
                }
                case "2", "update password" -> {
                    System.out.print("New Password: ");
                    password = scan.nextLine();

                    user.updatePassword(password);
                }
            }
        }
    }
}