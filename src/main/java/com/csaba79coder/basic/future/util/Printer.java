package com.csaba79coder.basic.future.util;

public class Printer {

    // ha minden statikus az osztályban ->  nem kell példányositani -> privát konstruktorral megakadályozom (megnehezitem)
    private Printer() {

    }

    // meghivása máshonnan: Printer.print("valami");
    public static void print(String text) {
        System.out.println(text);
    }
}
