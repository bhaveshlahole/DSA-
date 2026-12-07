package com.basicmaths;

public class FindingDigits {
    static void digitPrint(int num)
    {
        while(num != 0)
        {
            int digit = num % 10;

            num = num/10;
            System.out.println(digit );
        }
    }
    public static void main(String[] args) {
       int num = 1245;
        digitPrint(num);
    }
}
