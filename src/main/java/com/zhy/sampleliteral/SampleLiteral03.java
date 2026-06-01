package com.zhy.sampleliteral;

/*
    浮動小数点数リテラルを理解するプログラム
*/
class SampleLiteral03{
    public static void main(String[] args){
        // 単精度の2.1を標準出力
        System.out.println(2.1F);
        
        // 単精度の-12.2を標準出力
        System.out.println(-12.2f);

        // 単精度の19.9を標準出力
        System.out.println(19.9f);
        
        // 単精度の2.1*10^3を標準出力
        System.out.println(2.1E3F);
        
        // 空白行
        System.out.println();
        
        // 倍精度の2.1を標準出力
        System.out.println(2.1D);
        
        // 倍精度の-12.2を標準出力
        System.out.println(-12.2d);

        // 倍精度の19.9（何も付けない場合は倍精度となります）を標準出力
        System.out.println(19.9);

        // 倍精度の2.1*10^3を標準出力
        System.out.println(2.1E3);
    }
}