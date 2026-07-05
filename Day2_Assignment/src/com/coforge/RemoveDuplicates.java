package com.coforge;

import java.util.Scanner;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        
        Set<Integer> uniqueSet = new LinkedHashSet<>();
        
        for (int num : arr)
            uniqueSet.add(num);
        
        System.out.println("Array without duplicates:");
        for (int num : uniqueSet)
            System.out.println(num);
        
        sc.close();
    }
}