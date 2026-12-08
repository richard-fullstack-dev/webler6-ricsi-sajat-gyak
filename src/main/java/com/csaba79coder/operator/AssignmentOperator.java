package com.csaba79coder.operator;

public class AssignmentOperator {

    static void main() {
        int number = 10;
        number %= 5;
        System.out.println("Modulo: " + number);
        number = 10;
        number /= 5;
        System.out.println(number);
    }
}
