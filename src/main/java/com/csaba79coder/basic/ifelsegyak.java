package com.csaba79coder.basic;

import java.util.Scanner;

public class ifelsegyak {
    static void main() {
        int i = 0;
        while (i < 5){
            i++;
        Scanner olvaso = new Scanner(System.in);
        System.out.println("Add meg a számot: ");
        int input = olvaso.nextInt();
        if(input < 5){
            System.out.println("kisebb mint 5");
        } else if (input == 5) {
            System.out.println("Pontosan 5");
        } else System.out.println("nagyobb mint 5");
    }}
}
