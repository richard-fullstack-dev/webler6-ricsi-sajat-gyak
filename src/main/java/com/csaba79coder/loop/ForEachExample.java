package com.csaba79coder.loop;

public class ForEachExample {

    static String firstName = "Csabi";

    static void main() {
        String[] names = {"Kati", "Tamás", "Ádám", "Géza"};
        double[] temperatures = {33, 6, 18.6, 33.16, -16.2};
        System.out.println("Hello " + firstName);

        String firstName = "Blanka";
        System.out.println("Hello " + firstName);

        for (String name : names) {
            firstName = name;
            System.out.println(name);
        }

        System.out.println("Az utolsó név a tömbben: " + firstName);

        for (double temperature : temperatures) {
            if (temperature == 6) {
                System.out.println("mindössze hat fok van!");
            } else {
                System.out.println("nincs hat fok");
            }
        }
    }
}
