/*
Exercício focado em hierarquia de classes, herança e polimorfismo
Clock define comportamentos comuns e as classes AmericanClock
e BrazilianClock herdam e sobrescrevem esses métodos.
 */

package exercicio02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        Clock clock;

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

            clock.setHour(14);
            clock.setMinute(57);
            clock.setSecond(8);

            clock.setTime(clock);
            System.out.println(clock.getTime());
        }

    }
}
