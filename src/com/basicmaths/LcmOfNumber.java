package com.basicmaths;

public class LcmOfNumber {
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
    static int getLcm(int a , int b)
    {

       int gcd = getGcd(a,b);
       int prod = a*b;

        return prod/gcd;
    }
    public static void main(String[] args) {
        System.out.println("Lcm of the number is : " + getLcm(18,12));
    }
}
