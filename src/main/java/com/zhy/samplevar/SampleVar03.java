package com.zhy.samplevar;

/*
    byte,short,int型変数の初期化
*/
class SampleVar03{
    public static void main(String[] args){
        byte b1 = 127;
        byte b2 = -128;
        // byte b3 = 128 「精度が落ちている可能性がある」エラーとなる

        short s1 = 32767;
        short s2 = -32768;
        // short s3 = 32768 「精度が落ちている可能性がある」エラーとなる

        int i1 = 2147483647;
        int i2 = -2147483648;
        // int i3 = 2147483648 「精度が落ちている可能性がある」エラーとなる

        System.out.println(b1);
        System.out.println(b2);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(i1);
        System.out.println(i2);
    }
}