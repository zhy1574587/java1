package com.zhy;

public class MethodEx0118 {
    //–â‘è‚P
    static void greet() {
        System.out.println("Hello");
    }

    //–â‘è‚Q
    public static void printMessage(String str) {
        System.out.println(str);
    }

    //–â‘è‚R
    public static double convert(double d) {
        return (int)d * 100 / 100.0;
    }

    //–â‘è‚S
    public static double avg(int x, int y) {
        return convert((x + y) / 2);
    }

    //–â‘è‚T
    public static double avg(int x, int y, int z) {
        return convert((x + y + z) / 3);
    }

    //–â‘è‚U
    public static double avg(int a, int b, int c, int d) {
        return convert((a + b + c + d) / 4);
    }

    //–â‘è‚V
    public static double avg(int... array) {
        int sum = 0;
        
        for(int i : array) {
            sum += i;
        }

        return convert(sum / array.length);
    }

    //–â‘è‚W
    public static boolean is_evenNumber(int x) {
        return (x % 2 == 0);
    }

    //–â‘è‚X
    public static int fact(int x) {
        int result = 0;

        for(int i = 1; i <= x; i++) {
            result *= i;
        }
        
        return result;
    }

    //–â‘è‚P‚O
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

    //–â‘è‚P‚P
    static int[] arrayCopy(int[] oldArray) {
        int[] newArray;
        newArray = oldArray;
        return newArray;
    }

    //–â‘è‚P‚Q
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