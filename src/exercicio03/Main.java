/*
Exercício focado em interface e lambda
MessageService definida como interface funcional e lambda, no Main a expressão
lambda utiliza a mensagem armazenada pelo método da interface Funcional.
 */

package exercicio03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Messaging System");
        MessageService smsService = message -> System.out.println("Message sent by SMS: " + message);
        MessageService emailService = message -> System.out.println("Message sent by Email: " + message);
        MessageService socialMediaService = message -> System.out.println("Message sent by Social Media: " + message);
        MessageService whatsAppService = message -> System.out.println("Message sent by WhatsApp: " + message);

        String option;
        String message;

        System.out.print("Enter your message: ");

        message = scan.nextLine();

        do {
            System.out.println("""
                    1 - SMS
                    2 - Email
                    3 - Redes Sociais
                    4 - WhatsApp
                    0 - Exit""");

            option = scan.nextLine().toLowerCase();

            switch (option) {
                case "1", "sms" -> smsService.sendMessage(message);
                case "2", "email" -> emailService.sendMessage(message);
                case "3", "social media" -> socialMediaService.sendMessage(message);
                case "4", "whatsapp" -> whatsAppService.sendMessage(message);
                case "0", "exit" -> System.exit(0);
                default -> System.out.println("Invalid option");
            }
        } while (true);
    }
}
