package com.basicmaths;

public class GcdCalculation {
    static int getGcd(int a, int b)
    {
        while(b!=0)

        {
            int valb = b;
            b = a%b;
            a = valb;
        }
        int ans = a;
        return ans ;
    }
    public static void main(String[] args) {


        System.out.println("Gcd of the Entered numbers is : " + getGcd(18,12));
    }
}
