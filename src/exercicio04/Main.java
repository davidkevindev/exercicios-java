package exercicio04;
import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args){

        String product;
        System.out.println("Product taxes");

        do {
            System.out.println("""
                    1 - food
                    2 - health and well being
                    3 - clothing
                    4 - culture
                    0 - exit""");
            System.out.print("Enter the product: ");
            product = scan.nextLine().toLowerCase();

            switch (product) {
                case "1","food" -> foodTax();
                case "2","health" -> healthTax();
                case "3","clothing" -> clothingTax();
                case "4","culture" -> cultureTax();
                case "0","exit" -> System.exit(0);
                default -> System.out.println("Invalid product");
            }
        }while(true);
    }
    static void foodTax(){
        System.out.print("Enter the product value to calculate tax: ");
        double valueProduct = scan.nextDouble();
        System.out.print("Product tax: " + (new Food().calculateTax(valueProduct)) + " Product value: " + valueProduct);
        scan.nextLine();
    }

    static void healthTax(){
        System.out.print("Enter the product value to calculate tax: ");
        double valueProduct = scan.nextDouble();
        System.out.print("Product tax: " + (new HealthAndWellBeing().calculateTax(valueProduct)) + " Product value: " + valueProduct);
        scan.nextLine();
    }

    static void clothingTax(){
        System.out.print("Enter the product value to calculate tax: ");
        double valueProduct = scan.nextDouble();
        System.out.print("Product tax: " + (new Clothing().calculateTax(valueProduct)) + " Product value: " + valueProduct);
        scan.nextLine();
    }

    static void cultureTax(){
        System.out.print("Enter the product value to calculate tax: ");
        double valueProduct = scan.nextDouble();
        System.out.print("Product tax: " + (new Culture().calculateTax(valueProduct)) + " Product value: " + valueProduct);
        scan.nextLine();
    }
}
