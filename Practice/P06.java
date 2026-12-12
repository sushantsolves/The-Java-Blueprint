/*
Write a Java program that inserts a given element at a given position in a one-dimensional 
array. All elements from that position onwards must be shifted one place to the right. Do not use 
any built-in list or collection methods; shift the elements manually using a loop. 

Input Format: Line 1: integer n (size of the array). Line 2: n space-separated integers. Line 3: 
two integers pos and val, where pos is the 1-based position at which val is to be inserted. 

Output Format: A single line containing the array after insertion, with elements separated by 
single spaces. 

Constraints: 1 <= n <= 50; 1 <= pos <= n + 1; -1000 <= array elements, val <= 1000 
 */

import java.util.Scanner;

public class P06 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n+1];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int pos = sc.nextInt();
        int val = sc.nextInt();


        for(int i=n; i>pos; i--){
            arr[i] = arr[i-1];
        }
        arr[pos] = val;


        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
