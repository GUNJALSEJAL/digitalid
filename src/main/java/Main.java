package com;

import com.Person;

public class Main {
    public static void main(String[] args) {

        // Test case 1 - valid person
        Person p1 = new Person("23!@#ABCDZ", "Alice", "Smith", "32|Highland Street|Melbourne|Victoria|Australia", "15-02-1995");
        System.out.println("Test 1 (Valid): " + p1.addPerson());

        // Test case 2 - invalid person id
        Person p2 = new Person("123", "Bob", "Brown", "32|Highland Street|Melbourne|Victoria|Australia","16-12-2000");
        System.out.println("Test 2 (Invalid ID):" + p2.addPerson());

        // Test case 3 - invalid state
        Person p3 = new Person("56s_d%fAB", "John", "Lee","32|Highland Street|Melbourne|NSW|Australia", "19-10-2002");
        System.out.println("Test 3 (Invalid State):" + p3.addPerson());

        // Test case 4 - Invalid birthdate
        Person p4 = new Person("56s_d%fAB", "Emma","White","32|Highland Street|Melbourne|Victoria|Australia", "1990-11-15");
        System.out.println("Test 4 (Invalid Birthdate):" + p4.addPerson());

        // Test Case 5 - Not enough special characters
        Person p5 = new Person("56abcdefAB", "Liam", "Taylor", "32|Highland Street|Melbourne|Victoria|Australia", "15-11-1990");
        System.out.println("Test 5 (Invalid Special Chars:" + p5.addPerson());

    }
}
