package com.csaba79coder.loop;

import static com.csaba79coder.util.Printer.print;

// rekurzió, egy metódus/függvény meghívja önmagát!
public class RecursionExample {

    static void main() {
        countDown(5);
        // call(); // Ez a tipikus StackOverflowError
    }

    private static void countDown(int startNumber) {
        if (startNumber == 0) {
            return;
        }
        print(startNumber);
        /*startNumber -= 1;
        countDown(startNumber);*/
        /*startNumber--;
        countDown(startNumber);*/
        // countDown(startNumber - 1);
        countDown(--startNumber);
    }

    // itt a metódus önmagát hivja meg!!! - ez a rekurzió
    /*
    Exception in thread "main" java.lang.StackOverflowError
	    at com.csaba79coder.loop.RecursionExample.call(RecursionExample.java:32)
     */
    private static void call() {
        call();
    }
}
