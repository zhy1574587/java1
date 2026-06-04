package com.zhy.sampleoverload;

public class SampleOverload {
    static void meth(short x, int y) {
        System.out.println("meth(short, int)���Ăяo������܂����B");
    }

    static void meth(int x, short y) {
        System.out.println("meth(int, short)���Ăяo������܂����B");
    }

    public static void main(String[] args) {
        byte b1 = 1, b2 = 2;
        // �R���p�C���G���[�ƂȂ�Fmeth(short, int) �� meth(int, short)�������K�����܂�
        //meth(b1, b2);
    }
}
