package com.csaba79coder.basic;

import java.util.Scanner;

public class gyak {
    static void main() {
        String input = " ";
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello World");
        System.out.println("Kék ég");
        input =scanner.nextLine();
        if (input.equals("Kék ég")){
            System.out.println("Kék ég");
        } else {System.out.println("Hello World");}
    }
}
