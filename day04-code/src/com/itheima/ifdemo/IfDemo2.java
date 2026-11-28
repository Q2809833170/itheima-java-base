package com.itheima.ifdemo;
//if(关系表达式){
//  语句体;
// }
//
//if的注意点:
//   1.如果大括号中的语句体只有一条，那么大括号可以省略不写
//   2.如果大括号省略了，那么if只能控制距离他最近的那一条语句。
//   3.如果我们要对一个布尔类型的变量进行判断，不要写==，直接把变量写在小括号中即可。
public class IfDemo2 {
    public static void main(String[] args) {
        int number = 20;
        if(number>=10){
            System.out.println("number大于等于10");
        }

        boolean flag = true;
        if (flag){
            System.out.println("flag的值为true");
        }
    }
}
