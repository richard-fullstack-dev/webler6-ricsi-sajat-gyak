package com.csaba79coder.basic.shape;

import java.util.Scanner;

public class Shape {

    // access modifier
    // public, protected, default, private (ahol a default = package-private, azaz semmi nincs irva!)
    static final String SPACE_FOR_DRAWING = " ";
    protected static final String SEPERATOR = "\n--------------------\n";

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Kérem az alakzat méretét: ");
        int size = scanner.nextInt();
        System.out.println("Kérem az alakzatot kirajzoló szimbólumot: ");
        String symbol = scanner.next();
        System.out.println("Egymás mellé: ");
        for (int i = 0; i < size; i++) { // ****
            System.out.print(symbol);
        }
        System.out.print(SEPERATOR);
        System.out.println("Egymás alá: ");
        for (int i = 0; i < size; i++) { // ****
            System.out.println(symbol);
        }
        System.out.println("Négyzet: ");
        /*
        Két infónk van, első a size, második a *
        * * * *
        * * * *
        * * * *
        * * * *
         */
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(symbol + SPACE_FOR_DRAWING);
            }
            System.out.println();
        }
        System.out.println(SEPERATOR);
        System.out.println("Derékszögű háromszög: ");
        for (int i = 1; i <= size; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(symbol + SPACE_FOR_DRAWING);
            }
            System.out.println();
        }
        System.out.println(SEPERATOR);
        System.out.println("Derékszögű háromszög: ");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(symbol + SPACE_FOR_DRAWING);
            }
            System.out.println();
        }
        System.out.println("Számok: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(i + SPACE_FOR_DRAWING);
        }
        System.out.println();
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + SPACE_FOR_DRAWING);
        }
    }
}
