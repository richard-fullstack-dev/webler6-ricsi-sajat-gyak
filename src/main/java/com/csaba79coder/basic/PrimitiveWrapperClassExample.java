package com.csaba79coder.basic;

import java.math.BigDecimal;

public class PrimitiveWrapperClassExample {

    static void main() {
        int primitiveNumber = 100;
        Integer wrapperInteger = primitiveNumber; // autoboxing
        primitiveNumber = wrapperInteger; // unboxing

        Integer wrapperInteger2 = Integer.valueOf(primitiveNumber); // Unnecessary boxing

        // nagyon nagy értékű szám esetében ez jusson eszetekbe! amúgy a Number-ből származik ...
        BigDecimal factorial = new BigDecimal("15641456464643131674946146497974977979797979745616497979746161979617979761");

        int fact = 5;
        Double factorial2 = Double.valueOf(fact); // jelzi, hogy ezt a boxing-ot is távolitsam el!
        // közvetlen adatkonverzió - két primitiv között
        Double factorial3 = (double) fact; // csak erre a sorra lesz belőle double (cast), amúgy Ő marad int, hiszen int-ként hoztam létre!
    }
}
