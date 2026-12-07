package com.basicmaths;

public class RecursiveDigitCount {
    static int countDigit(int n)
    {
        if(n==0)
        {
            return 0;

        }
        return 1+ countDigit(n/10);

    }
    public static void main(String[] args) {
        int n = 123545;
        System.out.println("Number of Digits are : " + countDigit(n));
    }
}
