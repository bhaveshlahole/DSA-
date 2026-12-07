package com.basicmaths;

public class FindingDigits {
    static void digitPrint(int num)
    {
        int count = 0;
        while(num != 0)
        {
            int digit = num % 10;

            num = num/10;
            System.out.println(digit );
            count++;
        }
        System.out.println("Count is : " + count);
    }
    public static void main(String[] args) {
       int num = 1245;
        digitPrint(num);
    }
}
