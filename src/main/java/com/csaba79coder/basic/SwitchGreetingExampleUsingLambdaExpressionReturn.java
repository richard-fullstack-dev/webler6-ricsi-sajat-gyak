package com.csaba79coder.basic;

import java.util.Scanner;

public class SwitchGreetingExampleUsingLambdaExpressionReturn {

    static void main() {
        print("What's your name?");
        print(format("Hello Hello %s!", greet(new Scanner(System.in).nextLine())));
        /*
        String firstName = new Scanner(System.in).nextLine();
        String who = format("Hello Hello %s!", greet(firstName));
        print(who);
        */
    }

    // lambda (névtelen, egyszer használatos függvény) syntax (param1, param2 ... paramn) -> ...
    private static String greet(String name) {
        return switch (name) {
            case "Csabi", "Zoli", "Timi", "Blanka", "Dia", "Ricsi", "Eddie" -> name;
            default -> "unknown user";
        };
    }

    private static String format(String text, String name) {
        return text.formatted(name);
    }

    private static void print(String input) {
        System.out.println(input);
    }
}
