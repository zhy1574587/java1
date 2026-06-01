package com.zhy.op;

/*
    文字列の連結に関するサンプログラム
*/
class SampleOp04{
    public static void main(String[] args){
        System.out.println("日本電子"+"専門学校"); //String + String

        //　ほかのリテラルと文字列リテラルとつながると、計算結果は文字列リテラルとなります。
        System.out.println("日本電子"+12);  //String + int
        System.out.println(12+"日本電子");  //int + String

        //　文字リテラル（char）はASCIIコードで計算されてます
        System.out.println('A'+'\u0041');   //char + char
        System.out.println("A"+'\u0042');   //String + char
        System.out.println('A'+"\u0042");   //char + String

        // 三つ以上のリテラルが＋演算されている場合は、左側から計算されます。
        System.out.println(1+'A');          //int + char
        System.out.println(1+'A'+"A");      //int + char + String
        System.out.println("A"+1+'A');      //String + int + char
        System.out.println("A"+1*'A');      //String + int * char
    }
}