package com.csaba79coder.basic;

import java.util.Scanner;

public class SwitchExampleMethod {

    static void main() {
        System.out.println("Enter a number: ");
        int dayOfWeek = new Scanner(System.in).nextInt();
        String dayName = chooseDayName(dayOfWeek);
        System.out.println(dayName);
    }

    // beérkezik egy szám (int)
    // visszaadunk egy szöveget (String)
    // kitalálunk egy jó kis metódus nevet
    // adott a static kulcsszó a statikus main miatt
    // láthatóság -> de ezzel most akár túl is léphetünk hihi
    private static String chooseDayName(int input) {
        String dayName;
        switch (input) { // itt boolean nem lehet a () között!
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
        return dayName;
    }
}
