package com.csaba79coder.loop;

import static com.csaba79coder.util.Printer.SEPARATOR;
import static com.csaba79coder.util.Printer.print;


/*
 * ===========================================================================
 * | Kulcsszó  | Hatás                           | Scope
 * ===========================================================================
 * | break     | Kilép a ciklusból               | Csak a ciklust hagyja el
 * ---------------------------------------------------------------------------
 * | continue  | Kihagyja az aktuális iterációt  | Következő iteráció
 * ---------------------------------------------------------------------------
 * | return    | Kilép a metódusból              | Az EGÉSZ metódust befejezi
 * ===========================================================================
 */
public class ForLoopExample {

    static void main() {
        int[] numbers = {1, 2, 3, 4, 5};
        int[] nums = {1, 2, 3, 4, 3};
        int num = 4;
        String numFoundInText = "Megtaláltuk a számot";

        // for each loop - enhanced for loop
        // akkor használjuk, ha kifejezetten nincs szükség az indexre!!
        for (int number : numbers) {
            System.out.println("Number -> " + number); // minden számot új sorba kiírtunk!
        }
        print(SEPARATOR);

        for (int number : numbers) {
            if (number == num) {
                print(number);
                print(numFoundInText);
            }
        }
        print(SEPARATOR);

        for (int number : numbers) {
            if (number == 3) {
                print(numFoundInText);
            }
            print(number);
        }
        print(SEPARATOR);

        for (int number : numbers) {
            print(number);
            if (number == 3) {
                print(numFoundInText);
            }
        }
        print(SEPARATOR);

        // 1, 2, 3, 4, 5
        for (int number : numbers) {
            if (number == 3) {
                print(numFoundInText);
            } else {
                print(number);
            }
        }
        print(SEPARATOR);

        for (int number : nums) {
            if (number == 3) {
                print(numFoundInText);
                break; // break the loop
            }
        }
        print(SEPARATOR);

        // 1, 2, 3, 4, 3
        for (int number : nums) {
            if (number == 3) {
                print(numFoundInText);
                continue; // skip the current iteration and continue at the next one
            }
            print(number);
        }
        print("********");

        /*
        // RETURN - kilép a TELJES main() metódusból! de ha nem a main-ben vagyunk, akkor abból a metódusból, ahol épp vagy!
        for (int number : nums) {
            if (number == 3) {
                print(numFoundInText);
                return; // jelen esetben kilép a main()-ből, a program azonnal befejeződik!
            }
            print(number);
        }
        print(SEPARATOR);  // ❌ Ez a sor SOHA nem fut le!
        print("Vége");      // ❌ Ez sem!
         */
        foundNumber(0, numbers); // 1, 2, 3, 4, 5
        print("********");
        foundNumber(3, numbers); // 1, 2, 3, 4, 5
        System.out.println("Main fut tovább");
        print("********");
        int index = foundNumber(nums, 3); // 1, 2, 3, 4, 3
        System.out.println("Index -> " + index);
    }

    private static void foundNumber(int number, int[] numbers) {
        for (int num : numbers) {
            if (num == number) {
                print(number);
                print("Megvan!");
                return; // ebből a metódusból lépteti ki, aki meghivja az fut tovább! jelenleg a main() fut tovább!
            }
            print(num);
            print("if-en kivül vagyok!");
        }
        print(SEPARATOR); // ❌ Ez a sor SOHA nem fut le!
        print("Vége!"); // ❌ Ez sem!
    }

    // method overload, oop alapelv, compile time polymorphism (forditásidejű több alakúság)
    private static int foundNumber(int[] numbers, int number) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == number) {// index: 0, 1, 2, 3, 4
                return i; // int index = foundNumber(nums, 3); // 1, 2, 3, 4, 3
            }
        }
        // return Integer.MAX_VALUE;
        // return Integer.MIN_VALUE;
        return -1;
    }
}
