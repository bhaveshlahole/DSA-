package com.strings;

public class ReverseOfString {
    static void reverseString(String str)
    {

        String rev = "";
        for(int i = str.length()-1; i >=0; i--)
        {
            rev = rev + str.charAt(i);
        }
        System.out.print("Original String is : "+ str + "\nReverse of String is : " + rev + " ");
    }
    public static void main(String[] args) {
        String str = "Strings Are Immutable in Java";
        reverseString(str);
    }
}
