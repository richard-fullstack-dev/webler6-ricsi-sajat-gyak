package com.csaba79coder.basic;

public class IfFizzBuzz {

    // TODO: nézzük meg, hogy a szám osztható-e hárommal és öttel
    // Ha hárommal osztható Fizz ezt irja ki a rendszer
    // Ha öttel osztható Buzz ezt irja ki a rendszer
    // Ha hárommal és öttel is osztató FizzBuzz ezt irja ki a rendszer
    // Minden más esetben pedig azt, hogy Not FizzBuzz
    static void main() {
        int number = 3;

        // ezek egymás után önálló feltételek vizsgálata
        if (number % 3 == 0 && number % 5 == 0) {
            System.out.println("FizzBuzz");
        }
        if (number % 3 == 0) {
            System.out.println("Fizz");
        }

        if (number % 3 == 0 && number % 5 == 0) {
            System.out.println("FizzBuzz");
        } else if (number % 3 == 0) {
            System.out.println("Fizz");
        }  else if (number % 5 == 0) {
            System.out.println("Buzz");
        } else  {
            System.out.println("Not FizzBuzz");
        }

        // itt a sorrend nem jó, mert nem azt valósitja meg amit a mi feladatunk elvár!
        if (number % 3 == 0) {
            System.out.println("Fizz");
        } else if (number % 5 == 0) {
            System.out.println("Buzz");
        } else if (number % 3 == 0 && number % 5 == 0) {
            System.out.println("FizzBuzz");
        } else  {
            System.out.println("Not FizzBuzz");
        }
    }
}
