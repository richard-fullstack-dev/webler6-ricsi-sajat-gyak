package com.csaba79coder.loop;

import com.csaba79coder.util.Bus;
import com.csaba79coder.util.Printer;

import java.util.List;

import static com.csaba79coder.util.Printer.SEPARATOR;
import static com.csaba79coder.util.Printer.print;

public class ForiLoopExample {

    // fori loop
    // általában az indexre szükségünk, van olyankor használjuk!
    static void main() {
        int[] numbers = {10, 20, 30, 40, 50, 10};
        String hello = "hello-bello";
        List<String> names = List.of("Csabi", "Timi", "Dia", "Ricsi");
        int length = numbers.length;
        System.out.println("Length of array: " + length);
        int res = length * 2;
        System.out.println("Length of array: " + numbers.length);
        length = hello.length();
        System.out.println("Length of text: " + length);
        int size = names.size();
        System.out.println("Size of collection: " + size);
        System.out.println("Length of array: " + numbers.length);
        System.out.println("Length of array: " + numbers.length);
        System.out.println("Length of array: " + numbers.length);
        System.out.println("Length of array: " + numbers.length);

        // Printer az objektum típusa
        // printer szabad elnevezése a példánynak a neve (általában osztállyal megegyezik a neve)
        // new kulcsszó a konstruktor elé példányosit
        // Printer() a konstruktor, alapértelmezett paraméter nélküli vagy paraméteres is lehet
        Printer printer = new Printer();
        printer.printNonStatic();
        String separator = Printer.SEPARATOR;
        String text = Printer.text;
        Printer.print(separator);

        Bus greenBus = new Bus();
        Bus blueBus = new Bus();

        // ez igy nem szép. mivel négyszer hozunk kétre belőle egy példányt, nics váltzó nevünk, nem tudjuk a példányt újra használni
        new Printer().printNonStatic(); // kizárólag akkor szép, ha nincs szükség az objektumunkat tárolni, azaz egyszer használunk
        new Printer().printNonStatic();
        new Printer().printNonStatic();
        new Printer().printNonStatic();

        printer.printNonStatic();
        printer.printNonStatic();

        int index = 0;
        int element;
        int valueOfElement;

        for (int i = 0; i < numbers.length; i++) {
            index = i;
            element = i + 1;
            valueOfElement = numbers[i];
            System.out.println("At index: " + index + " is the: " + element
                    + ". element of the array, where value is " + valueOfElement);
        }
        Printer.print(separator);
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
        print(SEPARATOR);
        for (int i = 2; i <= 10; i++) {
            System.out.println(i);
        }
        print(SEPARATOR);
        for (int i = 0; i < 3; i++) {
            System.out.println(10);
        }
        print(SEPARATOR);
        for (int i = 0; i < 3; i += 3) {
            System.out.println(i);
        }
        print(SEPARATOR);
        for (int i = 1; i < 100; i *= 10) {
            System.out.println(i);
        }
        print(SEPARATOR);
        for (int i = 4; i > 0; i--) {
            System.out.println(i);
        }
        print(SEPARATOR);
        for (int i = 0; i > 0; i++) {
            System.out.println(i);
        }
        print(SEPARATOR);
        /*
        for (int i = 1; i > 0; i++) {
            System.out.println(i);
        }
        */
        for (int i = 0; i < 10; ++i) {
            System.out.println(i);
        }
        print(SEPARATOR);
        System.out.println("++");
        int counter = 0;
        System.out.println(++counter); // 1
        counter = 0;
        System.out.println(counter++); // 0
        System.out.println(counter); // 1
    }
}
