package com.arrays;

import java.util.Scanner;

/*
 * Write a program to calculate student marks and find out the average
 * */
public class SumAndAverage {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            // Finding the Array Length that is the number of the subjects

            System.out.println("Enter the number of Subjects : ");
            int NoOfSubjects = sc.nextInt();
            int[] marks = new int[NoOfSubjects];

            int sum = 0;
            for (int i = 0; i < marks.length; i++) {
                System.out.println("Enter the marks of each subject : " + (1 + i));
                marks[i] = sc.nextInt();
                sum = sum + marks[i];
            }
            System.out.println("Sum of the marks is : " + sum);
            double average = (double) sum / NoOfSubjects;
            System.out.println("Average of the Marks is : " + average);
        }
    }
}
