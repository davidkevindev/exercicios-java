package exercicio02;
import org.junit.Test;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        Clock clock = new Clock();

        String clockType;

        System.out.println("International clock");
        System.out.print("""
            Clock Type?
            American
            Brazilian
            --""");

        clockType = scan.nextLine();

        clock.clockTime(clockType, 21, 49, 33);

    }
}
