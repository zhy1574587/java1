package com.zhy.sampleliteral;

/*
    booleanリテラルを理解するプログラム
*/
class SampleLiteral05{
    public static void main(String[] args){
        // 当 Java 比較同類型的数字時，
        // 它会自動将“較小”的類型提升為“較大”的類型。
        // 過程：32bit的7被変換為64bit的7
        // 整数之間的転換没有精度損失所以結果為true。
        System.out.println(7 == 7L);

        // 小数之間互相転換有精度損失所以結果為false。
        // 原因：10進数的 0.2 在2進数制中是一个无限循環小数
        // float（32位）会在第 23 个2進数位左右截断。double（64位）会一直存続到第 52 个2進数制位才截断。
        // 結果： 当 float 的 12.2f 提升到 double 進行比較，缺失的那部分精度会被帰0，
        // 導致它与原生 double 的 12.2 在小数的末尾不一致。
        System.out.println(12.2==12.2f);
    }
}