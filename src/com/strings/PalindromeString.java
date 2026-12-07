package com.strings;

import java.util.Scanner;

// Approach 1 by without using boolean method
public class PalindromeString {
    public static void isPalindrome(String str)
    {
        String origninal =  str;
        String rev = "";
        for(int i = str.length()-1; i>=0; i--)
        {
            rev = rev + str.charAt(i);
        }
        System.out.println(rev);
        if(rev.equals(origninal))
        {
            System.out.println(rev + " is Palindrome String");
        }
        else
        {
            System.out.println(rev + " is not a Palindrome String");
        }
    }

    // Approach with th e help of boolean method
    static boolean isPalindromeString(String str)
    {
        String original = str;
        String rev = "";
        for(int i = str.length()-1; i>=0; i--)
        {
             rev = rev + str.charAt(i);
        }
        if(original.equals(rev))
        {
            return true;
        }
        else
        {
            return false;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String to check is palindrome or not : ");
        String str = sc.nextLine().toLowerCase();
        isPalindrome(str);
        System.out.println("with the help of isBoolean() method : " + str + " " +  isPalindromeString(str));


    }
}
