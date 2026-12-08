package com.csaba79coder.basic;

import java.util.Scanner;

public class IfExampleMethod {

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter a number: ");
        int input = scanner.nextInt();
        String dayName = renderDayName(input);
        System.out.println("Day: " + dayName);
    }

    // displayDayName tökéletes metódus névnek!
    // egy szöveget adunk vissza, egy input szám alapján
    // metódus van egy láthatósága, van egy visszatérése, és van egy neve és bemenő paraméter (opcionális)
    private static String renderDayName(int input) {
        //csinálunk valamit / visszatérünk valamivel;
        String dayName;
        if (input == 1) {
            dayName = "Monday";
            // System.out.println("első if");
        } else if (input == 2) {
            dayName = "Tuesday";
            // System.out.println("második if");
        } else {
            dayName = "Unknown";
            // System.out.println("minden más, azaz else ág");
        }
        return dayName;
    }
}
