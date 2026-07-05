package com.coforge;

import java.util.Scanner;
import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        
        // Binary search requires sorted array
        Arrays.sort(arr);
        System.out.println("Sorted array (required for binary search): " + Arrays.toString(arr));
        
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        
        int low = 0, high = arr.length - 1;
        boolean found = false;
        
        while (low <= high) {
            int mid = (low + high) / 2;
            
            if (arr[mid] == key) {
                System.out.println("Element found at index: " + mid);
                found = true;
                break;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        if (!found)
            System.out.println("Element not found");
        
        sc.close();
    }
}