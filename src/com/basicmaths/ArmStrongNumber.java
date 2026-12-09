package com.basicmaths;

import java.util.Scanner;

public class ArmStrongNumber {

    static boolean isArmstrong(int num)
    {
        if(num < 0) return false;
        int original = num;
        int sum = 0;
        int digits = power(original);


        while(num !=0)
        {
            int lastDigit = num % 10;

            sum +=  (int) Math.pow(lastDigit, digits);
            num = num/10;
        }
        return sum == original;
    }
    static int power(int num)
    {
        if(num == 0) return 1;
        int count = 0;
        while (num!=0)
        {
            num = num/10;
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();
        System.out.println("The number is Armstrong : " +isArmstrong(num));
        sc.close();
    }
}
