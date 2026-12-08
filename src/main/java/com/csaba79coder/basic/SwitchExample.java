package com.csaba79coder.basic;

import java.util.Scanner;

public class SwitchExample {

    static void main() {
        System.out.println("Enter a number: ");
        int dayOfWeek = new Scanner(System.in).nextInt();
        String dayName;
        switch (dayOfWeek) { // itt boolean nem lehet a () között!
            case 4:
                dayName = "Thursday";
                break;
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            default:
                dayName = "Unknown";
        }
        System.out.println(dayName);
    }
}
