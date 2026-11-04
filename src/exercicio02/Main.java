package exercicio02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        Clock clock = null;

        String clockType;

        System.out.println("International clock");
        System.out.print("""
            Clock Type?
            American
            Brazilian
            --""");

        while(true) {
            clockType = scan.nextLine();

            if (clockType.equalsIgnoreCase("American")) {
                clock = new AmericanClock();
            } else if (clockType.equalsIgnoreCase("Brazilian")) {
                clock = new BrazilianClock();
            } else {
                return;
            }

            clock.setHour(24);
            clock.setMinute(60);
            clock.setSecond(60);

            clock.setTime(clock);
            System.out.println(clock.getTime());
        }

    }
}
