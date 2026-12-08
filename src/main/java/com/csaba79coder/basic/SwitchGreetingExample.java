package com.csaba79coder.basic;

import java.util.Scanner;

public class SwitchGreetingExample {

    /*
    feladat ez lenne, hogy egy üdvözlő üzenetet kéne irni úgy:
        - ha bejön egy (a csoportunk neveit használjuk most, jó?) keresztneve, akkor az ő nevével
        - ha nincs ilyen diák név akkor ismeretlen, azaz "unknown user" névvel
    üdvözölje a diákot.
    Szöveg formátum -> Hello ...!
     */
    static void main() {
        System.out.println("What's your name?");
        String firstName = new Scanner(System.in).nextLine();
        // System.out.println(firstName);
        String who = greet(firstName);
        String hello = "Hello %s!".formatted(who);
        System.out.println(hello);

        /*
        String welcome;
        switch (firstName) {
            case "Csabi", "Zoli", "Timi", "Blanka", "Dia", "Ricsi", "Eddie":
                welcome = String.format("Welcome %s!", firstName);
                break;
            default:
                welcome = "Welcome unknown user!";
        }
        System.out.println(welcome);
        */
    }

    private static String greet(String name) {
        String who;
        switch (name) {
            case "Csabi", "Zoli", "Timi", "Blanka", "Dia", "Ricsi", "Eddie":
                who = name;
                break;
            default:
                who = "unknown user";
        }
        return who;
    }
}
