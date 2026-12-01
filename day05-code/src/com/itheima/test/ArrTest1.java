package com.itheima.test;

public class ArrTest1 {
    public static void main(String[] args) {
        //遍历数组求和
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println("数组的和为:" + sum);
    }
}

