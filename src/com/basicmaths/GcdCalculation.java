package com.basicmaths;

public class GcdCalculation {
    static int getGcd(int ans, int b)
    {
        while(b!=0)

        {
            int valb = b;
            b = ans %b;
            ans = valb;
        }
        return ans ;
    }
    public static void main(String[] args) {


        System.out.println("Gcd of the Entered numbers is : " + getGcd(18,12));
    }
}
