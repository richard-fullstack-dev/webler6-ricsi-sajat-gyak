package com.csaba79coder.basic;

import java.util.Scanner;

public class SwitchGreetingExampleUsingLambdaExpression {

    static void main() {
        print("What's your name?");
        print(format("Hello Hello %s!", greet(new Scanner(System.in).nextLine())));
    }

    // lambda (névtelen, egyszer használatos függvény) syntax (param1, param2 ... paramn) -> ...
    private static String greet(String name) {
        String who = switch (name) {
            case "Csabi", "Zoli", "Timi", "Blanka", "Dia", "Ricsi", "Eddie" -> name;
            default -> "unknown user";
        };
        return who;
    }

    private static String format(String text, String name) {
        return text.formatted(name);
    }

    private static void print(String input) {
        System.out.println(input);
    }
}
