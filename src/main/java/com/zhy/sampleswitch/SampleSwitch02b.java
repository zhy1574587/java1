package com.zhy.sampleswitch;



/*
    switch•¶ break
*/
class SampleSwitch02b {
    public static void main(String[] args) {
        int x = 2;

        switch(x) {
            case 1:
                System.out.println("One");
                break;
            case 2:
                System.out.println("Two");
            case 3:
                System.out.println("Three");
            default:
                System.out.println("Others");
        }
    }
}