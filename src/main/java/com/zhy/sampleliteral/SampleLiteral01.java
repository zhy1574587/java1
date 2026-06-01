package com.zhy.sampleliteral;

/*
    整数リテラルを理解するのプログラム１
*/
class SampleLiteral01{
    public static void main(String[] args){
        // 10進数の12を標準出力
        System.out.println(12);
        
        // 8進数の11を標準出力
        System.out.println(011);
        
        // 16進数のfを標準出力
        System.out.println(0xf);
        
        // 32ビットの範囲を超える整数を標準出力
        System.out.println(2147483648L);

        // 7は、32ビット表現する可能な整数ですが、64ビット表現です
        Object val = 7L;
        // type検証
        System.out.println(val + " (Type: " + val.getClass().getSimpleName() + ")");
    }
}