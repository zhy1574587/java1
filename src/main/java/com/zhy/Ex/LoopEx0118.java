package com.zhy.Ex;

public class LoopEx0118 {
    public static void main(String[] args) {
        // 問題１
        // 整数を1つ決め、その数から連続する10個の整数値を出力するプログラムを作成してください。
        System.out.println("問題１：");

        int x1 = 5;

        for (int i = 0; i < 10; i++) {
            System.out.print(x1 + i + " ");
        }

        System.out.println();
        System.out.println();
        
        // 問題２
        // 整数を1つ決め、その数から連続する10個の整数値を出力するプログラムを作成してください。
        System.out.println("問題２：");

        int x2 = 5;
        int sum2 = 0;

        for (int i = 0; i < 10; i++) {
            sum2 += i;
            sum2 += x2;
        }

        System.out.println(sum2);

        System.out.println();

        // 問題３
        // 1000以上の整数を1つ決め、1から順番に数値を足したとき、決めた数字を初めて超えたときの数と
        // いくつを足したときにその数字を超えたかを画面に表示するプログラムを作成してください。
        System.out.println("問題３：");

        int x3 = 2000;
        int sum3 = 0;
        int i3 = 1;

        if (x3 >= 1000) {
            while (sum3 <= x3) {
                sum3 += i3;
                i3++;
            }
            System.out.println(x3 + "を初めて超えた時の数は" + sum3 + "で、"
            + (i3 - 1) + "まで足し算をすると超えます。");
        } else {
            System.out.println("1000以上の整数を入力してください");
        }

        System.out.println();

        // 問題４
        // 1から100までの整数のうち、3の倍数または5の倍数を数え、個数を表示するプログラムを
        // 作成してください。
        System.out.println("問題４：");

        int x4 = 15;
        int count4 = 0;

        for(int i = 1; i <= x4; i++) {
            if(i % 3 == 0 || i % 5 == 0) {
                count4++;
                // System.out.println(i);
            }
        }

        System.out.println("個数：" + count4);

        System.out.println();

        // 問題５
        // 整数を1つ決め、その値が素数かどうかを判定するプログラムを作成してください。
        System.out.println("問題５：");
        int x5 = 17;
        boolean flag = true;
        
        if (x5 < 2) {
            flag = false;
        }
        for (int i = 2; i <= Math.sqrt(x5); i++) {
            if (x5 % i == 0) {
                flag = false;
            }
        }
        if (flag == true) {
            System.out.println("素数です。");
        } else {
            System.out.println("素数ではないです。");
        }

        System.out.println();

        // 問題６
        // 整数を1つ決め、その数の行数まで「*」で階段のような形を作るプログラムを作成してください。
        System.out.println("問題６：");

        int x6 = 4;
        
        for (int i = 0; i < x6; i++) {
            for(int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }

        System.out.println();

        // 問題７
        // 整数を1つ決め、その数の行数まで「*」でピラミッドを作るプログラムを
        // 作成してください。
        System.out.println("問題７：");
        
        int x7 = 3;
        
        for (int i = 1; i <= x7; i++) {
            for(int j = 1; j <= x7 - i; j++) {
                System.out.print(" ");
            }
            
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }

            System.out.println();
        }

        System.out.println();

        // 問題８
        // 掛け算九九の表を表示するプログラムを作成してください。
        System.out.println("問題８：");
        
        for(int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                System.out.print(i * j);
                if(i * j < 10) {
                    System.out.print("  ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}