package com.zhy.samplevar;

/*
    double,float型変数の初期化
*/
class SampleVar04{
    public static void main(String[] args){
        double d1 = 12.0f;  //double型変数は、float値またはdouble値によって初期化できる。　３２ビットー＞６４ビット
        double d2 = 12.0;

        float f1 = 2.3f;
        //float f2 = 2.3;     //float型変数は、doubleで初期化できない、「精度が落ちている可能性がある」エラーとなる
        
        //float,doubleは、整数リテラルで初期化できる。
        //代入時に小数点以下「.0」が付与される。
        float f2 = 10;
        float f3 = 20L;

        double d3 = 30;
        double d4 = 40L;

        System.out.println(d1);
        System.out.println(d2);
        System.out.println(f1);

        System.out.println(f2);
        System.out.println(f3);
        System.out.println(d3);
        System.out.println(d4);
    }
}