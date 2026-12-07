package com.strings;
public class FindingEachChar {
    static void printString(String s)
    {
        int n = s.length();
        for(int i = 0; i<n;i++)
        {
            char ch = s.charAt(i);
            System.out.println("index " + i + " " + ch);
        }
    }
    public static void main(String[] args) {
        String str = "Java is Amazing Language";
        printString(str);
    }
}
