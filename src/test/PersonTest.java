package com;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

public class PersonTest {

    @Test
    void testValidPersonId() {
        Person p = new Person("23!@#ABCDZ", "John", "Doe", "123|Street|City|Victoria|1234", "01-01-2000");
        assertTrue(p.isValidPersonID());
    }
    
    @Test
    void testInvalidPersonID() {
        Person p = new Person("12ABCD3456", "John", "Doe", "123|Street|City|Victoria|1234", "01-01-2000");
        assertFalse(p.isvalidPersonID());
    }

    @Test 
    void testValidAddress() {
        Person p = new Person("23!@#ABCDZ", "John", "Doe", "123|Street|City|Victoria|1234", "01-01-2000");
        assertFalse(p.isValidAddress());
    }

    @Test
    void testInvalidAddress() {
        Person p = new Person("23!@ABCDZ", "John", "Doe", "123|Street|City|NSW|1234", "01-01-2000");
        assertFalse(p.isValidAddress());
    }

    @Test 
    void testValidBirthDate() {
        Person p = new Person("23!@#ABCDZ","John","Doe", "123|Street|City|Vctoria|1234", "01-01-2000");
        assertTrue(p.isValidBirthDate());
    }

    @Test 
    void testInvalidBirthDate() {
        Person p = new Person("23!@#ABCDZ", "John","Doe","123|Street|City|Victoria|1234", "2000-01-01");
        assertFalse(p.isValidBirthDate());
    }
}
