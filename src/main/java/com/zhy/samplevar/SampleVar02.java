package com.zhy.samplevar;

/*
    long型変数の初期化
*/
class SampleVar02{
    public static void main(String[] args){
        long x1 = 213L;         //long値によって初期化している。
        System.out.println(x1);

        long x2 = 2147483648L;  //long値によって初期化している。
        System.out.println(x2);

        long x3 = 0;            //int値によって初期化している。
        System.out.println(x3); // 代入時に、３２ビット表現から６４ビット表現へ変換されて、メモリ領域に格納される
    }
}