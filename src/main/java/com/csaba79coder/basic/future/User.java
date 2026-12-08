package com.csaba79coder.basic.future;

// osztály példányositása: User user = new User("Csaba", "Vadász");
// osztály példányositása: User csaba = new User("Csaba", "Vadász");
// osztály példányositása: User csabi = new User("Csaba", "Ostorics");
// üres konsturktorral: User eddie = new User(); -> ahol a firstName és lastName felveszi a String alapértelmezett értékét
// fenti példában User(null, null);
public class User {

    private static int counter = 0; // ezt ugy hivjuk meg (nem privát esetében): User.counter

    private String firstName; // (nem privát láthatóság esetén) new User().firstName ha van objektum akkor csabi.firstName
    private String lastName;

    // üres konstruktor alapértelmezetten rendelkezésre áll, addig, mig legalább egy másik konstruktor nincs megirva
    /*public User() {

    }*/

    public User(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        counter++;
    }

    // meghivása a static miatt: User.printUser();
    public static void printUser() {
        System.out.println("Statikus metódus vagyok a User osztályból");
        System.out.println("User-ek száma: " + counter);
    }
}
