package com.csaba79coder.basic;

import java.util.Scanner;

public class IfExampleWithScanner {

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter a number: ");
        int input = scanner.nextInt();
        System.out.println("Number: " + input);
        String dayName;
        if (input == 1) {
            dayName = "Monday";
            System.out.println("első if");
        } else  if (input == 2) {
            dayName = "Tuesday";
            System.out.println("második if");
        } else {
            dayName = "Unknown";
            System.out.println("minden más, azaz else ág");
        }
        System.out.println("Day: " + dayName);
    }
}
