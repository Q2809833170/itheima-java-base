package com.itheima.home;

public class HomeTest2 {
    //获取最小值
    public static void main(String[] args) {
        double[] arr = {12.9, 53.54, 75.0, 99.1, 3.14};
        int min=0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[min] > arr[i]) {
                min = i;
            }
        }
        System.out.println(arr[min]);
    }
}
