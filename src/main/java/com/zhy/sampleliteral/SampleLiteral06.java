package com.zhy.sampleliteral;

/*
    文字列リテラルを理解するプログラム１
*/
class SampleLiteral06{
    public static void main(String[] args){
        // 文字列「Hello, Java!」を標準出力
        System.out.println("Hello, Java!");

        // 文字列「A」を標準出力
        System.out.println("A");

        // 文字列「ab\ncd」を標準出力
        System.out.println("ab\ncd");

        // 空文字列を標準出力
        System.out.println();

        // エスケープシーケンスによる文字列「ABC」を標準出力
        System.out.println("\u0041\u0042\u0043");

        // エスケープシーケンス「\"」を含む文字列を標準出力
        System.out.println("\"");
    }
}