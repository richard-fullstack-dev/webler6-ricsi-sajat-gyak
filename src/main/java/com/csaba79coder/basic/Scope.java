package com.csaba79coder.basic;

public class Scope {

    public static byte num2 = 126; // statikus változó, az osztályhoz tartozik, de nem az osztály egy példányához

    // void nincs visszatérés, végrehajt valamit, de nem ad vissza semmit
    // Ő a metódus (method)
    static void main() {
        // byte num2 = 100;
        byte num = doSomething(num2);
        System.out.println(num);
    }

    // Van visszatérése, méghozza a byte tipus amivel visszatérünk
    // mivel van visszatérés return van benne
    // ha van visszatérés változóhoz rendeljük! lásd -> com.csaba79coder.Main.java
    // Ő a függvény (function)
    public static byte doSomething(byte num2) {
        byte num = num2; // num egy lokális változó
        num += 2;
        return num;
    }
}
