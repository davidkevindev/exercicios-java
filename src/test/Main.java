package test;

import java.util.List;
import java.util.ArrayList;

import test.domain.Contact;
import test.domain.User;

import static test.domain.ContatType.*;
import static test.domain.Sex.*;

public class Main {
    public static void main(String[] args) {

        List<User> users = new ArrayList<>(generateUsers());

        List<User> values = users.stream()
                .filter(u -> u.contacts().stream().anyMatch(c -> c.type() == EMAIL))
                .toList();

        values.forEach(System.out::println);

    }

    private static List<User> generateUsers(){

        List<Contact> contacts1 = List.of(
                new Contact("(11)96707-8724", PHONE),
                new Contact("davidkevin.dk@outlook.com", EMAIL)
        );

        List<Contact> contacts2 = List.of(
                new Contact("(21)99999-9999", PHONE)
        );

        List<Contact> contacts3 = List.of(
                new Contact("(35)94041-9284", EMAIL)
        );

        List<Contact> contacts4 = List.of(
                new Contact("laris@gmail.com", EMAIL),
                new Contact("laryevg@hotmail.com", EMAIL)
        );

        List<Contact> contacts5 = List.of(
                new Contact("(11)99394-5951", PHONE),
                new Contact("(11)91355-7714", PHONE)
        );

        User user1 = new User("David", 29, MALE, new ArrayList<>(contacts1));
        User user2 = new User("Kevin", 19, MALE, new ArrayList<>(contacts2));
        User user3 = new User("Silva", 21, MALE, new ArrayList<>(contacts3));
        User user4 = new User("Larissa", 27, FEMALE, new ArrayList<>(contacts4));
        User user5 = new User("Melissa", 22, FEMALE, new ArrayList<>(contacts5));
        User user6 = new User("Bruna", 25, FEMALE, new ArrayList<>());

        return List.of(user1, user2, user3, user4, user5, user6);

    }
}