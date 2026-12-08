package com.csaba79coder.loop;

import static com.csaba79coder.util.Printer.SEPARATOR;
import static com.csaba79coder.util.Printer.print;

public class WhileLoopExample {

    // while ciklus elől tesztelős → Először ellenőrzi a feltételt, és csak akkor hajtja végre a ciklusmagot, ha a feltétel igaz
    // while nem garantált, hogy lefut egyszer!
    // do while hátul tesztelős → Először végrehajtja a ciklusmagot legalább egyszer, és utána ellenőrzi a feltételt
    // do while garantált, hogy egyszer legalább lefut!
    static void main() {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println(numbers[0]);
        System.out.println(numbers[1]);

        // while loop
        int index = 0;
        /*
        végtelen ciklus, mivel az index nincs kezelve!
        i++ / i-- hiánya egy végtelen ciklus, ahol ezt ismétli: Index: 0 element: 1
        mivel az index soha nem fog nőni / csokkenni / változni !!!
        ARRA is vigyázni, hogy növelem az indexet, de az sem mindegy, hol! :D -> ez is végtelen ciklus!
        while (index < numbers.length) {
            print("Index " + index + " element: " + numbers[index]);
        }
         */
        while (index < numbers.length) {
            print("Index " + index + " element: " + numbers[index]);
            index++;
        }

        print(SEPARATOR);
        index = 0;
        do {
            print("Index " + index + " element: " + numbers[index]);
            index++;
        } while (index < numbers.length);

        print(SEPARATOR);
        print("Ez is egyszer lefut, feltétel függetlenül!");
        int age = 19;
        // hátultesztelő!
        do {
            print("Lefutottam pedig a a kor: " + age);
            age++;
        } while (age > 18 && age < 25);

        age = 20;
        while (age > 18 && age < 25) {
            System.out.println("Vehetsz 18 karikás terméket!"); // ez sosem fut, mert előbb tesztel (előltesztelő)
            age++;
        }
        System.out.println("Hihi, de nem vagy 18 :D");
    }
}
