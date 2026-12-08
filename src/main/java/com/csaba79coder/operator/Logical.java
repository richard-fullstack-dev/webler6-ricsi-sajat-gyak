package com.csaba79coder.operator;

/*
| Operátor | Jelentés      | Példa           | Eredmény      |
| -------- | ------------- | --------------- | ------------- |
| `&&`     | **ÉS** (AND)  | `true && true`  | `true`        |
| `||`     | **VAGY** (OR) | `true || false` | `true`        |
| `!`      | **NEM** (NOT) | `!true`         | `false`       |
*/
// precedencia: legmagasabb a tagadás NOT, majd az ÉS, végül a VAGY jön
public class Logical {

    static void main() {
        boolean result = true || false && false; // sorrend false && false -> false majd marad a true || false -> true
        System.out.println(result); // true
        result = true || (false && false); // ugyanaz, csak zárójellel egyértelműsítettem a sorrendet! olvashatóbb
        System.out.println(result);
        result = (true || false) && false; // true and false az true majd true és a false az pedig false, zárójel mindent felborít
        System.out.println(result);

        boolean isValidPassword = true;
        boolean isValidEmail = false;

        System.out.println(isValidEmail && isValidPassword); // false (mert nem mindkettő igaz) - és esetében csak akkor igaz, ha mindkettő igaz!
        System.out.println(true && true); // true
        System.out.println(false && false); // false
        System.out.println(isValidPassword || isValidEmail); // true, mivel legalább az egyik igaz - vagy esetében akkor hamis, ha mindkettő hamis!
        System.out.println(true || true); // true
        System.out.println(false || false); // false

        // felkiáltó jel ún. negálás, azaz tagadás!
        System.out.println(!isValidPassword); // false
        System.out.println(!isValidEmail); // true
        System.out.println(!isValidPassword || isValidEmail); // !true || false → false || false → false
        System.out.println(false || false); // false
        System.out.println(!isValidPassword || !isValidEmail);
        System.out.println(!(isValidPassword || isValidEmail)); // !true -> false

        // Műveleti sorrend (precedencia) - DEEEE HA NEM VAGY BIZTOS A SORRENDBEN, HASZNÁLJ ZÁRÓJELET!
        /*
        A logikai operátorok sorrendje:
        1. ! - NOT
        2. && - ÉS
        3. || - VAGY
        */
        result = true || false && false; // -> true || (false && false) -> false és false = false, és a true vagy false pedig true
        System.out.println(result); // true
        result = (true || false) && false; // true vagy false -> true és false -> false
        System.out.println(result);
        // isValidEmail -> false
        // isValidPassword -> true
        //          true         &&      true     ||  false        ||                 false
        result = (true || false) && (true || false && (true || false) || false && isValidEmail && isValidPassword);
        System.out.println(result); // true

        System.out.println("mi is lett?");
        //                     true
        //                    !false
        //       !(   false      ||     false)
        //       !(true && false ||     false)
        //       !(true && false || false &&     false)
        //       !(true && false || false &&     !true)
        result = !(true && false || false && !(true || false));
        System.out.println(result);
    }
}
