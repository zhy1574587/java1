package com.zhy.sep;

/*
    桁区切りを利用したサンプルグラム
*/
class SampleSep{
    public static void main(String[] args){
        //8進数の０の直後に使えます。
        System.out.println(0_377);

        //16進数を表示
        System.out.println(0xFF_FF);

        //2進数を表示
        System.out.println(0b1111_1111);

        //千分法
        System.out.println(10_000_000);

        //万分法
        System.out.println(10_0000_0000);
    }
}