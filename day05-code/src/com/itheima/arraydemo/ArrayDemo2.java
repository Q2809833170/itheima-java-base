package com.itheima.arraydemo;

public class ArrayDemo2 {
    public static void main(String[] args) {
        //利用索引对数组中的元素进行访问
        //1.获取数组里面的元素
        //格式:数组名[索引]

        int[] arr = {10, 20, 30, 40, 50};
        //获取数组中的第一个元素
        //arr[0]表示获取数组arr中的第一个元素
        int number = arr[0];
        System.out.println(number);

        //获取数组中的第二个元素
        System.out.println(arr[1]);
        //2.把数据存储到数组当中
        //格式: 数组名[索引] =具体数据;
        arr[3] = 100;
        System.out.println(arr[3]);//100

    }
}
