package com.strings;

public class FindingLength {
    // Approach 1: by classical for loop
    static void findLength(String str)
    {
        int count = 0;
        int n = str.length();
        for(int i=0; i<str.length();i++)
        {
            count++;
        }
        System.out.println("for() loop : length of the String is : "+count);
    }




    // Approach 2: by For Each loop
    static int getlength(String str)
    {
        int count = 0;
         char ch [] = str.toCharArray();
        for(char c : ch)
        {
            count++;
        }
        return count;

    }
    public static void main(String[] args) {
        String str = "India is my Country.";
        findLength(str);
        System.out.println("tocharArray() : Length of the String is : " + getlength(str));
    }
}
