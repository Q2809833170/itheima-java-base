package com.itheima.test;

public class Test6 {
    public static void main(String[] args) {
        //求取数组中的最大值
        int[] arr = {14, 35, 29, 36, 54, 99, 87, 10, 65};
        //调用方法,获取最大值
        int max = getMax(arr);
        System.out.println(max);
    }

    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
}
