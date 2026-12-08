package com.csaba79coder.basic;

public class IfExample {

    static void main() {
        int number = 5;
        // if ; else if; else
        // else önmagában nem lehet, és a másik kettőnél pedig feltételt is kell adni, ahol a feltétel egy boolean eredményt ad
        // egy ág4ba akkor lépünk be, ha a feltétel igaz!
        // egymás alatt lévő if esetében egymás után végre tudnak hajtódni
        if (number == 5) {
            System.out.println("Number: " + number);
        }

        if (number < 6) {
            System.out.println("Number smaller than: " + number);
        }

        if (number > 6) {
            System.out.println("Number larger than: " + number);
        } else if (number == 6) {
            System.out.println("Number: " + number);
        } else {
            System.out.println("Else");
        }



        if (number == 5) {
            System.out.println("Number: " + number);
        } else if (number < 6) {
            System.out.println("Number smaller than: " + number);
        }
    }
}
