package com.itheima.test;

//判断数组中是否存在指定元素
public class Test7 {
    public static void main(String[] args) {
        int[] arr = {14, 35, 29, 36, 54, 99, 87, 10, 65};
        boolean flag = contains(arr, 18);
        System.out.println(flag);

    }

    public static boolean contains(int[] arr, int number) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                return true;
            }
        }
        return false;
    }
}
