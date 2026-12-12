/*
Coding Question 6: Sum and Count of Digits Using 
Recursion 
Unit: Unit 5: Function and Recursion 

Write a Java program that reads a positive integer n and uses recursive methods to find (a) the 
sum of its digits and (b) the number of digits in it. Loops must not be used for these calculations. 
Hint: the last digit of n is n % 10 and the remaining digits form the number n / 10. 

Input Format: A single integer n. 
Output Format: Line 1: Sum of digits = <sum of the digits>. Line 2: Count of digits = <number 
of digits>. 

Constraints: 1 <= n <= 1000000000
 */

import java.util.Scanner;

public class P07 {

    static int CountDigit(int val){
        if(val < 10){
            return 1;
        }

        return 1+CountDigit(val/10);
    }

    static int sum(int val){
        if(val==0){
            return 0;
        }
        return val%10 + sum(val/10);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int val = sc.nextInt();

        System.out.println("Sum : "+ sum(val));
        System.out.println("Count : " + CountDigit(val));

        sc.close();
    }
}
