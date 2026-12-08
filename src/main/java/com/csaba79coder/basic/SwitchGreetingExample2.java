package com.csaba79coder.basic;

import java.util.Scanner;

public class SwitchGreetingExample2 {

    static void main() {
        print("What's your name?");
        print(format("Hello Hello %s!", greet(new Scanner(System.in).nextLine())));
        /*
        String firstName = new Scanner(System.in).nextLine();
        String who = format("Hello Hello %s!", greet(firstName));
        print(who);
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

    private static String format(String text, String name) {
        return text.formatted(name);
    }

    private static void print(String input) {
        System.out.println(input);
    }
}
