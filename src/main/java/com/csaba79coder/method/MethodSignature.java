package com.csaba79coder.method;

public class MethodSignature {

    static void main() {
        int[] numbers = {1, 2, 3, 4, 5};
        int result = sumElements(numbers);
        System.out.println("Result is: " + result);
        // print("Result is from print method: ", result);
        String text = "Result is from print method: ";
        print(text, result);
        int res = multiplyElements(numbers);
        System.out.println("Result is: " + res);
        print(text, res);
    }

    /**
     * Static metódus, amely összeadja a bemeneti tömb elemeit.
     * A metódus statikus, így példányosítás nélkül, közvetlenül
     * az osztály nevén keresztül hívható meg. Itt ebben az osztályban írtuk
     * ezért nem kell az Osztály nevét sem leírni
     * Mivel ebben az osztályban használom most még csak, ezért akár privát láthatósága is lehetne!
     *
     * @param numbers a bemeneti primitiv int típusú tömb, amelynek elemeit össze akarjuk adni
     * @return int típusú érték, az összeg, amelyet a tömb elemeinek összegéből kapunk meg
     */
    public static int sumElements(int[] numbers) {
        // Szignatúra:
        // - Visszatérési típus: int (az összeg)
        // - Metódusnév: sumElements - mindig igével kezdődik!
        // - Paraméter: int[] numbers (egész számok tömbje) -> ebből csak a típus az, ami a szignatúra része (a paraméter neve nem!)

        // Paraméter:
        // - int[] numbers: az input paraméter, egy egész számok tömbje

        // Body (metódusmag):
        // - Itt történik az összeadás logikája
        // - Kezdetben az összeg 0
        int sum = 0;
        // Ciklus:
        // - Egy for ciklus segítségével iterálunk végig a bemeneti tömb elemein
        // - A tömb hosszúsága (arr.length) határozza meg az iterációk számát
        /*
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        */
        for (int number : numbers) { // ezzel ugyanazt érjük el, de itt közvetlen az értékhez férünk hozzá! index nem érdekel
            sum += number;
        }
        return sum;
    }

    public static int multiplyElements(int[] numbers) {
        int result = 1;
        for (int number : numbers) {
            result *= number;
        }
        return result;
    }

    // ha nincs visszatérési érték, akkor void
    private static void print(String text, int number) {
        System.out.println(text + number);
    }
}
