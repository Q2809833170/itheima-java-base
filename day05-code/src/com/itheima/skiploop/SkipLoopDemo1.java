package com.itheima.skiploop;

//跳转控制语句
//continue:跳过本次循环,继续执行下次循环
//break:结束整个循环
public class SkipLoopDemo1 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            if(i==3){
                continue;
            }
            System.out.println("小老虎在吃第"+i+"个包子");
        }
    }
}
