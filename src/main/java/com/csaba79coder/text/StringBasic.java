package com.csaba79coder.text;

public class StringBasic {

    // A String immutable, minden egyes + (konkatenáció) esetén új és új String objektum jön létre.
    // Ezek nem feltétlenül kerülnek a String poolba – csak a literálok vagy internált példányok!
    // Ezért for loopban óvatosan használd, mert memória- és teljesítményproblémákat okozhat.
    // Helyette használj StringBuilder-t vagy StringBuffer-t – ezek mutable objektumok!
    static void main() {
        // char szimpla idézőjel, azaz aposztrof
        // String dupla idézőjel
        String csabi = "Csabi"; // String literál!
        System.out.println(csabi);
        String csabi2 = new String("Csabi");// igy létrejön egy Dani objektum, ami a heap memóriába kerül, de értéke nem kerül be a string pool-ba
        System.out.println(csabi2);
        System.out.println(csabi == csabi2); // false
        System.out.println(csabi.equals(csabi2)); // true mivel a .equals() már nem memória cimet vizsgál, hanem konkrét beltartalmat!
        String ricsi = "Csabi"; // elnevezés igy elég megtévesztő!
        System.out.println(ricsi);
        System.out.println(csabi == ricsi); // true mivel ricsi a csabihoz tartozó String pool-ban lévő Csabi string literálra mutat (u.a. memória cim)
        csabi2.intern(); // itt az intern az csak behúzza a String pool-ba, ha még nincs ott, de az objektumot igy nem változtatja
        System.out.println(csabi2 == csabi); // false, mivel itt a String objektumon külön sorban nem változtatott az objektumon
        System.out.println(csabi2.intern() == csabi); // true
        String csabi3 = new String("Csabi").intern(); // ezzel megváltoztattuk a String objektumot is! <- Ő már egy internált példány!!!
        System.out.println(csabi == csabi3); // true
        System.out.println(csabi2 == csabi3); // false, mivel csabi2 még mindig nem változott
        // == az Objektum referenciát, azaz memóriacímet vizsgál
        // ezért fontos a nem primitivek esetében a .equals() alkalmazása
        System.out.println(csabi.equals(csabi3)); // true -> nem azt fogja nézni, hogy hova mutat, hanem karaktereket fogja összehasonlitani, ergo logikailag egyenlőek, mivel ugyanazokat a karaktereket tartalmazza ugyanabban a sorrendben
        String csabiToUpper = "CSABI";
        System.out.println(csabi == csabiToUpper); // false
        System.out.println(csabi.equals(csabiToUpper)); // false
        System.out.println(csabi == csabiToUpper.toLowerCase()); // false
        System.out.println(csabi.equalsIgnoreCase(csabiToUpper)); // true

        // https://www.w3schools.com/java/java_strings_specchars.asp
        System.out.println("Escape char");
        System.out.println('"');
        System.out.println("\"");
        System.out.println("'");
        System.out.println('\'');
        System.out.println("\"\"");
        System.out.println("\"Hello World\"");
    }
}
