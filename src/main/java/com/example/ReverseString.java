package com.example;

import java.util.Scanner;

public class ReverseString {

    void main() {
        String str = "Nikhil";

        char[] arr = str.toCharArray();
        int i = 0;
        int j = arr.length - 1;

        while(i < j)
        {
            char temp = arr[i];
            arr[i++] = arr[j];
            arr[j--] = temp;
        }

        System.out.println(arr);

    }
}
