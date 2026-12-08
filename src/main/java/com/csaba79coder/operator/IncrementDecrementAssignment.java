package com.csaba79coder.operator;

// i++ vs ++i (növelés előtte vagy utána)
/*
| Kifejezés | Jelentés                                                            |
| --------- | ------------------------------------------------------------------- |
| `i++`     | **Utólagos növelés**: először visszaadja `i` értékét, majd növeli   |
| `++i`     | **Előzetes növelés**: először növeli `i` értékét, utána adja vissza |
*/
public class IncrementDecrementAssignment {
    static void main() {
        int index = 5;
        System.out.println(index); // 5
        System.out.println(index++); // 5 (index értékét a kiiratás után eggyel megnövelem)
        System.out.println(index); // 6
        System.out.println(++index); // 7 (előbb megnöveli az index értékét, majd kiirja azt!)

        int num = 105;
        System.out.println("A szám: " + num);
        num = 1002; // itt felülirja a num korábbi értékét, és ezzel megy tovább a program!
        System.out.println("A szám: " + num);
        int number1 = 102; // ha a num értékét meg akarjuk tartani, akkor új változóba tudjuk a számot helyezni, és num értéke megmarad!
        int number2 = 1002; // ha a num értékét meg akarjuk tartani, akkor új változóba tudjuk a számot helyezni, és num értéke megmarad!

        System.out.println(index--); // itt még 7, majd csökkenti
        System.out.println(index); // itt már csak 6
        System.out.println(--index); // itt a 6-ot előbb csökkenti ötre, majd kiirja a csökkentett értéket ami 5

        // Értékadó operátor
        // legegyszerűbb, valamit valamivel egyenlőv teszünk ...
        int sum = 1217;
        int number = 3;
        System.out.println(sum += number);
        System.out.println(sum);
        // a sum += number az egy rövidebb forma, de alapban ez van a háttérben:
        int sum2 = 1217;
        int num2 = 3;
        sum2 = sum2 + num2; // azaz: sum2 += num2
        System.out.println(sum2);

        int indexExtra = 100;
        indexExtra++;
        System.out.println(indexExtra);
        indexExtra = 100;
        indexExtra += 1;
        System.out.println(indexExtra);
        indexExtra = indexExtra + 1;
        System.out.println(indexExtra);

        int somethingNoMoreIdeaForGoodNamingHeHe = 100;
        somethingNoMoreIdeaForGoodNamingHeHe = somethingNoMoreIdeaForGoodNamingHeHe * 100;
        System.out.println(somethingNoMoreIdeaForGoodNamingHeHe);
        // a köv sor próbálható kikommentelve és látszik a jelentős különbség :)
        somethingNoMoreIdeaForGoodNamingHeHe = 100; // újra beállitottam az értéket egy másik kezdő értékre, ami jelenleg legyen 100
        somethingNoMoreIdeaForGoodNamingHeHe *= 100;
        System.out.println(somethingNoMoreIdeaForGoodNamingHeHe);
    }

}
