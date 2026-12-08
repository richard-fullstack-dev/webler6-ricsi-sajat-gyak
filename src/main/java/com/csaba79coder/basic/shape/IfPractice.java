package com.csaba79coder.basic.shape;

import java.util.Scanner;

public class IfPractice{
    static void main() {
        Scanner scanner = new Scanner(System.in);
            System.out.println("Írd be a számot: ");
            int input = scanner.nextInt();
            String napname = maiap(input);
            System.out.println("Nap: " + napname);
    }

    public static String maiap(int input){
    String napname;
    if (input == 1){
        napname = "Hétfő";
    }else if (input == 2){
        napname = "Kedd";
    } else if (input == 3) {
        napname = "Szerda";
    } else if (input == 4) {
        napname = "Csütörtök";
    } else if (input == 5) {
        napname = "Péntek";
    } else {
        napname ="ismeretlen";
    }
    return  napname;

    }
}

