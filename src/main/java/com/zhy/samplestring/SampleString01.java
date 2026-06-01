package com.zhy.samplestring;

/*
    String型変数の初期化を理解するプログラム
*/
class SampleString01{
    public static void main(String[] args){
        String s1 = "こんにちは。";
        String s2 = "AB\nCD";
        String s3 = "";
        String s4 = "true";
        String s5 = "\0041";
        
        //String型変数を文字列リテラル以外のリテラル(文字リテラルも含む)で初期化できない、「互?性のない型」
        //String s6 = 12;
        //String s7 = 1.23;
        //String s8 = true;
        //String s9 = 'A';

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
    }
}