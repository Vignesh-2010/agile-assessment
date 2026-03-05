package com.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PalindromeTest {

    @Test
    public void testPalindrome() {
        Palindrome p = new Palindrome();
        assertTrue(p.check("madam"), "Should return true for madam");
        assertFalse(p.check("hello"), "Should return false for hello");
    }
    @Test
    public void testEmptyAndSingleChar() {
        Palindrome p = new Palindrome();
        assertTrue(p.check(""), "Empty string is a palindrome");
        assertTrue(p.check("a"), "Single character is a palindrome");
    }
}