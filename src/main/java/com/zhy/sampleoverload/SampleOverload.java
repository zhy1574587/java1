package com.zhy.samplereturn;

public class SampleOverload {
    static void meth(short x, int y) {
        System.out.println("meth(short, int)が呼び出しされました。");
    }

    static void meth(int x, short y) {
        System.out.println("meth(int, short)が呼び出しされました。");
    }

    public static void main(String[] args) {
        byte b1 = 1, b2 = 2;
        // コンパイルエラーとなる：meth(short, int) と meth(int, short)が両方適合します
        //meth(b1, b2);
    }
}
