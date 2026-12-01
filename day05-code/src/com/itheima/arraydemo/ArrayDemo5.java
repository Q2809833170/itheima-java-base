package com.itheima.arraydemo;

public class ArrayDemo5 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        //长度:5
        //最小索引:0
        //最大索引:4(数组长度-1)
//        System.out.println(arr[10]);索引越界异常

        System.out.println(arr[0]);
//        Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 5
//	at com.itheima.arraydemo.ArrayDemo5.main(ArrayDemo5.java:9)


    }
}
