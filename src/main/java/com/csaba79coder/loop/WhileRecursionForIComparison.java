package com.csaba79coder.loop;

import com.csaba79coder.util.Printer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import static com.csaba79coder.util.Printer.SEPARATOR;
import static com.csaba79coder.util.Printer.print;

// Összegzés
// Ciklus tíusa   | Használat                                        | Mikor?
// For each       | Elemenként iterálás a kollekcióban               | Ha nem kell index, csak bejárás
// Fori (classic) | Kontrollált iteráció index alapján               | Ha pontos iteráció és index kell
// While          | Feltétel igazsága szerint ismétlődik             | Ha nem ismert az iterációk száma előre
// Do-while       | Legalább egyszer lefut, majd feltételt ellenőriz | Ha legalább egy iteráció garantált
public class WhileRecursionForIComparison {

    /*
    A for-i loop a while loop és a rekurzió egymással kompatibilis, ergo felcserélhető!
    Megoldható-e másképp is?
        - do-while: igen, de vigyázz - a do-while mindig legalább egyszer lefut, ezért kell plusz ellenőrzés
        - forEach: nem igazán, mert a forEach kollekciókkal/stream-ekkel dolgozik, számokkal nem. Meg lehet oldani Stream API-val, de az nem egyenértékű
    */
    static void main() {
        int start = 5;
        int end = 0;

        print("For-i loop");
        countDownForiLoop(start, end);
        print(SEPARATOR);
        print("While loop");
        countDownWhileLoop(start, end);
        print(SEPARATOR);
        print("Recursion");
        countDownRecursive(start, end);
        print(SEPARATOR);
        print("Do-while loop (extra)");
        countDownDoWhile(start, end);
        print(SEPARATOR);
        print("For each (extra)");
        contDownForEach(start, end);
    }

    private static void countDownForiLoop(int start, int end) {
        for (int i = start; i > end; i--) {
            print(i);
        }
    }

    private static void countDownWhileLoop(int start, int end) {
        while (start > end) {
            print(start);
            start--;
        }
    }

    private static void countDownDoWhile(int start, int end) {
        if (start <= end) {
            return; // Védelem, különben egyszer lefutna
        }
        do {
            print(start);
            start--;
        } while (start > end);
    }

    private static void countDownRecursive(int start, int end) {
        if (start == end) {
            return;
        }
        print(start);
        countDownRecursive(--start, end);
    }

    private static void contDownForEach(int start, int end) {
        int length = start - end;
        int[] numbers = new int[length];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = start - i;
        }
        for (int number : numbers) {
            print(number);
        }
    }

    private static void contDownForEach2(int start, int end) {
        int length = Math.max(0, start - end);
        int[] numbers = new int[length];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = start - i;
        }
        for (int number : numbers) {
            print(number);
        }
    }

    private static void contDownForEach3(int start, int end) {
        int[] numbers = IntStream
                .iterate(start, i -> i > end, i -> i - 1)
                .toArray();
        for (int number : numbers) {
            print(number);
        }
    }

    private static void contDownForEach4(int start, int end) {
        IntStream
                .iterate(start, i -> i > end, i -> i - 1)
                .forEach(Printer::print);
    }

    private static void contDownForEach5(int start, int end) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = start; i > end; i--) {
            numbers.add(i);
        }
        for (int number : numbers) {
            print(number);
        }
    }
}
