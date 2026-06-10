package com.zhy.Ex;

public class MethodEx0118 {
    //問題１
    static void greet() {
        System.out.println("Hello");
    }

    //問題２
    public static void printMessage(String str) {
        System.out.println(str);
    }

    //問題３
    public static double convert(double d) {
        return (int)d * 100 / 100.0;
    }

    //問題４
    public static double avg(int x, int y) {
        return convert((x + y) / 2);
    }

    //問題５
    public static double avg(int x, int y, int z) {
        return convert((x + y + z) / 3);
    }

    //問題６
    public static double avg(int a, int b, int c, int d) {
        return convert((a + b + c + d) / 4);
    }

    //問題７
    public static double avg(int... array) {
        int sum = 0;
        
        for(int i : array) {
            sum += i;
        }

        return convert(sum / array.length);
    }

    //問題８
    public static boolean is_evenNumber(int x) {
        return (x % 2 == 0);
    }

    //問題９
    public static int fact(int x) {
        int result = 0;

        for(int i = 1; i <= x; i++) {
            result *= i;
        }
        
        return result;
    }

    //問題１０
    static int diff(int[] array) {
        int max = array[0];
        int min = array[0];
        
        for(int i : array) {
            if(i > max) {
                max = i;
            }

            if(i < min) {
                min = i;
            }
        }

        return max - min;
    }

    //問題１１
    static int[] arrayCopy(int[] oldArray) {
        int[] newArray;
        newArray = oldArray;
        return newArray;
    }

    //問題１２
    static int[] removeValue(int[] array, int x) {
        int[] result;
        int count = 0;

        for(int i : array) {
            if(x != x) {
                count++;
            }
        }
    }

}