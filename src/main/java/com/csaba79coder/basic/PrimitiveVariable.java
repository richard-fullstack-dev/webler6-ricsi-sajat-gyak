package com.csaba79coder.basic;

import java.util.Locale;

// publikus osztály
public class PrimitiveVariable {

    // ez a PrimitiveVariable osztályhoz tartozó statikus változó! DEEE nem tartozik az osztály példányához a static
    // kulcsszó miatt!
    // láthatjuk, hogy megkapta az alap default értéke!!!
    public static byte num2 = 126; // deklarálás -> csak a változót vezetem be, kezdeti értéket nem adok neki!
    public static boolean isValidPassword;

    // metóduson belül lokális változó van
    static void main() {
        // TODO try this with other values! Check range! It is important!
        // én most mindehova alapértelmezett értéket adtam meg az egyenlőség jel után
        // amennyiben nem adok alap értéket, akkor ezeket az értékeket veszi alapból

        // Egész számok:

        // byte: -128 és 127 között, alapértelmezett érték: 0, mérete 8 bit
        byte num1 = 0; // incializálás -> kezdeti értéket is adok
        // ha már van egy változód, előző érték nem kell, akkor a korábbi felül lehet írni, új értéket rendeksz hozzá
        // az új értékkel a korábbi értéket már soha, sehogy nem kapod vissza! tehát ha kell a num1 előzú értéke,
        // legyen egy új változó
        //num1 = 100; // viszont típust nem adsz meg újra! hiszen a num1 típusát egyszer már meghatároztad,
        // és az is marad örökre :)

        System.out.println("num1 = " + num1);
        System.out.println("num2 = " + num2);

        // short: -32,768 és 32,767 között, alapértelmezett érték: 0, mérete 16 bit
        short num3 = 0;

        // int: -2^31 és (2^31)-1 között (-2147483648 to 2147483647), alapértelmezett érték: 0, mérete 32 bit
        int num4 = 0;

        // long: -2^63 és (2^63)-1 között (-9223372036854775808 to 9223372036854775807), alapértelmezett érték: 0,
        // mérete 64 bit
        long num5 = 0; // default értéknél nem kell L betű
        long num6 = 0L; // de az sem baj, hogy ott a L betű
        //             2147483647
        long num7 = 1111111000000L; // L at the end!!! (long)

        // Lebegőpontos számok:
        // float: kb. 1.4E-45 és kb. 3.4E+38 között (positive or negative) -> 1.40239846e-45f to 3.40282347e+38f,
        // alapértelmezett érték: 0.0, mérete 32 bit
        float num8 = 0.0f; // f at the end!!! (float)

        // double: kb. 4.9E-324 és kb. 1.8E+308 között (positive or negative) ->
        // 4.94065645841246544e-324 to 1.79769313486231570e+308, alapértelmezett érték: 0.0, mérete 64 bit
        double num9 = 0.0;

        // Karakter!
        // char: Unicode karakterek, alapértelmezett érték: '\u0000', mérete 16 bit
        // range '\u0000' (or 0) to '\uffff' (or 65,535 inclusive)
        char letter1 = '\u0000';
        char letter2 = 'a';
        System.out.println("letter1 = " + letter1);
        System.out.println("letter2 = " + letter2);

        // Boolean (igaz / hamis) -> ebből adódan a méret 1 bit
        // boolean: true vagy false, alapértelmezett érték: false
        // elnevezés, vagy is vagy has szóval szép kezdeni, is ha van neki valami, létezés, vagy has ha van valamilye
        boolean hasHair = true;
        boolean isValidEmail = false;
        System.out.println("Annak az embernek van haja? Válasz: " + hasHair);
        System.out.println("isValidEmail = " + isValidEmail);
        System.out.println("isValidPassword = " + isValidPassword);

        System.out.println("--------------");

        // Változók kiíratása új sorba
        // akkor a fenti mószerrel a println amit használunk, az ln egy new line!
        System.out.println("Változók új sorba: ");
        System.out.println("Num3: " + num3);
        System.out.println("Num4: " + num4);

        System.out.println("--------------");

        // Egymás mellé kiíratás
        // figyelem nincs szóköz!!!!!!
        System.out.println("Változók egymás mellé, még szóköz sem lesz ... : ");
        System.out.printf("byteVariable: " + num1);
        System.out.printf("shortVariable: " + num2);

        // Egymás mellé kiíratás helyett új sorba, de escape karakterrel ami a \n
        System.out.println("Változók új sorba, escape karakter használatával, de elválasztó előtt nem volt: ");
        System.out.printf("byteVariable: " + num1 + "\n");
        System.out.printf("shortVariable: " + num2);
        System.out.println("--------------");

        // Egymás mellé kiíratás helyett új sorba, de escape karakterrel ami a \n
        System.out.println("Változók új sorba, escape karakter használatával: ");
        System.out.printf("byteVariable: " + num1 + "\n");
        System.out.printf("shortVariable: " + num2);
        System.out.println("\n--------------"); // akár ide, akár a másik sor végére tesszük végre fogja hajtani ...

        // IntelliJ-ben az alapértelmezett beállítás -> 1 tab = 4 szóköz
        // a \t egy escape char. lásd extra anyagokban, felsorolva mind!
        // legjobb módszer, ha kipróbálod!!!
        // TODO: homework / házi feladat, ezeket is gyakorolni kell :)
        System.out.println("byteVariable:\t" + num1);
        System.out.println("--------------");

        // Escape char in case of ' and "
        System.out.println("A termék neve: \"Elverázsol\"");
        System.out.println("A termék neve: 'Elvarázsol'");
        // Ez String
        System.out.println("Első esetében -> " + "\"");
        // Ez char
        System.out.println("Második esetében -> " + '"');
        // Ez String
        System.out.println("Harmadik esetében -> " + "'");
        // Ez char
        System.out.println("Negyedik esetében -> " + '\'');
        System.out.println("--------------");
        int number = 10;
        int anotherNumber = 100;
        double pi = 3.14159;
        // https://www.geeksforgeeks.org/format-specifiers-in-java/
        // a 2f az min. két széles (mezőszélességre utal) karaktert jelent, nem tizedes jegy!
        // %f -> ez alapaértelmezetten mindig 6 tizedesjegyig mutat! ezért itt 3.141590
        System.out.printf("A szám: %d, az értéke: %2f \n", number, pi); // 3.141590
        System.out.printf("A szám: " + number + ", az értéke: " + pi + "\n"); // 3,14159
        /*
        Fenti output különbsége:
            A szám: 10, az értéke: 3,141590
            A szám: 10, az éréke: 3.14159
        Vessző vs Tizedespont
            Java locale beállitás (magyar locale = vessző)
            Locale.getDefault() = magyar -> , (vessző)
         */

        /*
        LÉNYEG:
        Literalok (idézőjelben) → String Pool-BA KERÜL ✅
        Formázott/összefűzött EREDMÉNYEK → Heap-RE KERÜL ✅
         */
        // "A szám: %d, az értéke: %.2f \n" → String Pool ✅
        // Az eredmény (formázott string) → NEM jön létre mint String objektum! Csak kiírás!
        System.out.printf("A szám: %d, az értéke: %.2f \n", number, pi); // 3,14

        // "A szám: %d, az értéke: %.2f" → String Pool ✅
        // Az eredmény: "A szám: 10, az értéke: 3,14" → HEAP! ide kerül!
        String message = String.format("A szám: %d, az értéke: %.2f", number, pi);

        System.out.println("----------");
        System.out.printf("3,14 két tizedes: " + "%.2f%n", Math.PI); // 3.14 (2 tizedes jegyig)
        System.out.println("----------");

        // "A szám: " → String Pool ✅
        // ", az értéke: " → String Pool ✅
        // Az eredmény összefűzés (concatenation) → HEAP! oda kerül!
        String otherMessage = "A szám: " + number + ", az értéke: " + pi;
        System.out.println(message);

        String text = String.format("A pi értéke: %s", pi); // 3.14159
        System.out.println(text);
        text = String.format("A pi értéke: %.4f", pi);
        System.out.println(text); // 3,1416 (vigyázz magyar vessző!)
        System.out.println("--------------");

        text = String.format(Locale.GERMAN, "A pi értéke - locale german: %.4f", pi);
        System.out.println(text);
        text = String.format(Locale.US, "A pi értéke - locale us: %.4f", pi);
        System.out.println(text);
        text = String.format("%.4f", pi);
        System.out.println(text);
        /*
        Exception in thread "main" java.lang.NumberFormatException: For input string: "3,1416"
            at java.base/jdk.internal.math.FloatingDecimal.check(FloatingDecimal.java:2324)
            at java.base/jdk.internal.math.FloatingDecimal.readJavaFormatString(FloatingDecimal.java:1969)
            at java.base/jdk.internal.math.FloatingDecimal.parseDouble(FloatingDecimal.java:110)
            at java.base/java.lang.Double.parseDouble(Double.java:971)
            at com.csaba79coder.basic.PrimitiveVariable.main(PrimitiveVariable.java:165)
         */
        // double newPi = Double.parseDouble(text);
        text = String.format(Locale.US, "%.4f", pi);
        double newPi = Double.parseDouble(text);
        System.out.println(newPi);

        System.out.println("--------------");
        System.out.printf(Locale.US, "Pi 2 tizedes: %.2f \n", pi); // Pi 2 tizedes: 3.14
        System.out.printf(Locale.US, "Pi 4 tizedes: %.4f \n", pi); // Pi 4 tizedes: 3.1416
        System.out.printf(Locale.US, "Pi 6 tizedes: %.6f \n", pi); // Pi 6 tizedes: 3.141590

        // Egyéb formázás:
        // VIGYÁZZ EZ NEM MATEK, szöveg formázás. number = 10 az anotherNumber = 100 ...
        System.out.printf("A szám: %d x 10 az érték: %d \n", number, anotherNumber); // A szám: 10 x 10 az érték: 100
        System.out.printf("A szám: %d x %d az érték: %d \n", number, number, anotherNumber); // A szám: 10 x 10 az érték: 100
        System.out.println("--------------");

        /*
        1. %f - alapértelmezett: 6 tizedes jegy, jobbra igazitva output: 3,141590
        2. %10.2f - szélesség + tizedesjegy: Kimenet: [      3,14] -> 6 szóköz (jobbra igazít, összesen 10 karakter) output: 3,14
        3. %-10.2f - balra igazítás: Kimenet: [3,14      ] -> 6 szóköz (balra igazít, összesen 10 karakter)
        4. %010.2f - nullákkal tölti: Kimenet: [0000003,14] -> nullák (jobbra igazít, 10 karakter)
         */
        System.out.printf("[%f]\n", pi);         // [3,141590]
        System.out.printf("[%.2f]\n", pi);       // [3,14]
        System.out.printf("[%10.2f]\n", pi);     // [      3,14]  (jobbra)
        System.out.printf("[%-10.2f]\n", pi);    // [3,14      ]  (balra)
        System.out.printf("[%010.2f]\n", pi);    // [0000003,14]  (nullákkal)
        System.out.printf("[%+.2f]\n", pi);      // [+3,14]       (előjel)
        System.out.printf("[% .2f]\n", pi);      // [ 3,14]       (szóköz)
        /*
        TEHÁT:
            %f vagy %.2f → NINCS igazítás, csak a szám (3,14)
            %10.2f → JOBBRA igazít 10 karakterre (      3,14)
            %-10.2f → BALRA igazít 10 karakterre (3,14      )
         */
    }

    /*
    ÖSSZEFOGLALVA:

    Kód                                  | String Pool                      | Heap
    -------------------------------------|----------------------------------|------------------------------------------
    System.out.printf("A szám: %d...")   | "A szám: %d..." (template)       | - (nincs String objektum!)
    String.format("A szám: %d...")       | "A szám: %d..." (template)       | "A szám: 10, az értéke: 3,14" (eredmény)
    "A szám: " + number + ...            | "A szám: ", ", az értéke: "      | "A szám: 10, az értéke: 3.14159" (eredmény)

    */
}
