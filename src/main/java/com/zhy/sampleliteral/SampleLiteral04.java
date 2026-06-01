package com.zhy.sampleliteral;

/*
    文字リテラルを理解するプログラム
*/
class SampleLiteral04{
    public static void main(String[] args){
        // 文字リテラル「a」の標準出力
        System.out.println('a');

        // 文字リテラル「"」の標準出力
        System.out.println('\"');

        // 文字コード（16進数）0041に対応する文字Aの標準出力
        System.out.println('\u0041');

        // 復帰 Hello->Hillo
        System.out.println("Hello World\rHi");

        // タブ文字 Tab相当
        System.out.println("this is a tab->|\t|<-tab");
    }
}