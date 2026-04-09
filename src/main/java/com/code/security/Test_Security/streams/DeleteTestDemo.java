package com.code.security.Test_Security.streams;

public class DeleteTestDemo {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        int temp = arr[arr.length -1] ;
        for(int i = arr.length -1 ; i > 0 ; i--){
            arr[i] = arr[i-1];
        }

        arr[0] = temp;

        for(int a :arr){
            System.out.println(a);
        }
    }
}
