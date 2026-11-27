/*
Exercício focado em polimorfismo e interface.
 */

package exercicio05;
import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args){

        int option;

        System.out.println("Geometric area calculator");


        do {
            System.out.println("""
                1 - Calculate geometric area
                2 - Exit system""");
            System.out.print("Choose an option: ");
            option = scan.nextInt();
            scan.nextLine();
            switch (option) {
                case 1 -> geometricAreaCalculate();
                case 2 -> System.exit(0);
                default -> System.out.println("Invalid option");
            }
        }while(true);
    }

    public static void geometricAreaCalculate(){

        System.out.println("""
                1 - Square
                2 - Triangle
                3 - Circle
                4 - Rectangle""");

        String option = scan.nextLine().toLowerCase();

        switch(option){
            case "1", "square" -> {
                System.out.println("Enter the dimensions side");
                System.out.print("Side: ");
                int side = scan.nextInt();
                scan.nextLine();
                SquareArea square = new SquareArea(side);
                System.out.println(square.calculateArea() + "m²");

            }
            case "2", "triangle" -> {
                System.out.println("Enter the dimensions");
                System.out.print("Height: ");
                int height = scan.nextInt();
                scan.nextLine();
                System.out.print("Base: ");
                int base = scan.nextInt();
                scan.nextLine();
                TriangleArea triangle = new TriangleArea(height, base);
                System.out.println(triangle.calculateArea() + "m²");

            }
            case "3", "circle" -> {
                System.out.print("Enter the radius: ");
                int radius = scan.nextInt();
                scan.nextLine();
                CircleArea circle = new CircleArea(radius);
                System.out.println(circle.calculateArea() + "m²");

            }
            case "4", "rectangle" -> {
                System.out.println("Enter the dimensions");
                System.out.print("Side A: ");
                int sideA = scan.nextInt();
                scan.nextLine();
                System.out.print("Side B: ");
                int sideB = scan.nextInt();
                scan.nextLine();
                RectangleArea rectangle = new RectangleArea(sideA, sideB);
                System.out.println(rectangle.calculateArea() + "m²");
            }
            default -> System.out.println("Invalid option");
        }
    }


}
