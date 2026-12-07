package com.strings;

public class CountingVowels {

    // Approach 1 : by using toCharArray();
    static void countVowels(String str)
    {
        int count = 0;
        char ch [] = str.toCharArray();

        for(int i = 0; i<str.length(); i++)
        {
            if(ch[i] == ('a') || ch[i] == ('e') || ch[i] == ('i') || ch[i] == ('o') || ch[i] == ('u') )
            {
                    count ++;
            }
        }
        System.out.println("Total Vowels Count is : " + count);
    }

    // Approach 2 : by using charAt() method

    static int getVowelCount(String str)
    {
        int count = 0;
        for(int i = 0; i<str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch == 'a'|| ch ==  'e' ||  ch ==  'i'|| ch ==  'o'|| ch ==  'u')

            {
                count ++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String str = "Write once read any where";
        str = str.toLowerCase();
        countVowels(str);
        System.out.println("voels count by using charAt(int i) : " + getVowelCount(str));
    }
}
