package com.coforge;

import java.util.Scanner;
import java.util.Arrays;

public class MergeSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of elements in first array: ");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        System.out.println("Enter " + n1 + " elements (in sorted order):");
        for (int i = 0; i < n1; i++)
            arr1[i] = sc.nextInt();
        
        System.out.print("Enter number of elements in second array: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        System.out.println("Enter " + n2 + " elements (in sorted order):");
        for (int i = 0; i < n2; i++)
            arr2[i] = sc.nextInt();
        
        int[] merged = new int[n1 + n2];
        
        int i = 0, j = 0, k = 0;
        
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j])
                merged[k++] = arr1[i++];
            else
                merged[k++] = arr2[j++];
        }
        
        while (i < arr1.length)
            merged[k++] = arr1[i++];
        while (j < arr2.length)
            merged[k++] = arr2[j++];
        
        System.out.println("Merged sorted array: " + Arrays.toString(merged));
        
        sc.close();
    }
}