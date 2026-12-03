package com.itheima.test;

public class Test9 {
    public static void main(String[] args) {
        int number =100;
        System.out.println("调用change方法前："+number);
        change(number);
        System.out.println("调用change方法后："+number);
    }
    //传递基本数据类型时，传递的是真实的数据，形参改变，实参不会改变
    public static void change(int number){
        number = 200;
        System.out.println("调用change方法中："+number);
        //变量只能在所属的方法里面有效
    }
}
