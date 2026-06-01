package com.zhy.samplevar;

/*
    charŒ^•Ï”‚Ì‰Šú‰»
*/
class SampleVar07{
    public static void main(String[] args){
        char c1 = 'A';
        char c2 = '\u0041'; //unicode

        char c3 = 0x41;
        char c4 = 65;       //ASCIIƒR[ƒh

        //char c5 = 65536;  //•„†‚È‚µ®”‚Å‚Ì‚P‚Uƒrƒbƒg”ÍˆÍi‚O`‚U‚T‚T‚R‚Tj‚ğ’´‚¦‚½B
        //char c6 = 0L;     //long’l‚É‚æ‚Á‚Ä‰Šú‰»‚Å‚«‚È‚¢B

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println(c4);
    }
}