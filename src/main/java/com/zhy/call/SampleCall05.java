package com.zhy.call;

public class SampleCall05 {
    static void meth(int[] a) {
        a[0] = 100;
    }

    public static void main(String[] args) {
        int[] array = {10, 20 ,30};
        meth(array);

        for(int a : array) {
            System.out.println(a);
        }
    }
}
