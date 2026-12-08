package com.basicmaths;

import java.util.Scanner;

public class PalindromeNumber {
    public static boolean isPalindrome(int num)
    {
        int original = num;
        int revNum = 0;
        while(num !=0)
        {
            int lastDigit = num%10;
            revNum = (revNum * 10) + lastDigit;
            num /= 10;

        }

        return original == revNum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to check is palindrome or not : ");
        int num = sc.nextInt();
        System.out.println(num + " is a palindrome number : " + isPalindrome(num));
    }
}
