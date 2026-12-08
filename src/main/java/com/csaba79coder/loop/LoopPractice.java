package com.csaba79coder.loop;

public class LoopPractice {

    private static final String SEPARATOR = "------------------";

    static void main() {
        // 1, 2, 3, 4, 5, (egymás mellé kiirassuk!) - egy sorban
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + ", ");
        }
        System.out.println(SEPARATOR); // itt a separátor a for loop-al egy sorban folytatódott!
        // 1, 2, 3, 4, 5, (egymás alá kiirassuk!) - soronként
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + ", ");
        }
        System.out.println(SEPARATOR);
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println(SEPARATOR);
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println();
        }
        System.out.println(SEPARATOR);
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i * j + "\t");
            }
        }
        System.out.println("*****");
        // elindtom inkább nulláról, hogy lássuk, hogy az i és a j milyen pozicióban van, mi az indexe!
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println(SEPARATOR);
        for (int i = 0; i < 5; i++) {
            System.out.println(i + " ");
        }
        System.out.println(SEPARATOR);
        /*
        értéke  T  I  B  I
        elem    1  2  3  4
        index   0  1  2  3
         */
        // itt az indexeit iratom ki az elemeknek!
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println();
        }
        System.out.println();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(i + "/" + j + " ");
            }
            System.out.println();
        }
    }
}
