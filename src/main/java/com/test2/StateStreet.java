package com.test2;

public class StateStreet {

//    Question:
//    Move all 0s to the left and 1s to the right in the string:
//
//    Input:
//            0101110010010
//    Output:
//            0000001111111
    public static void main(String[] args) {

        String input = "0101110010010";
                int zeros = 0;
                int ones = 0;

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '0') {

                zeros++;
            }else if(input.charAt(i)=='1'){
                ones++;

            }
        }

        StringBuilder result = new StringBuilder(input.length());
        for (int i = 0; i < zeros; i++) {
            result.append('0');
        }

        for (int i = 0; i < ones; i++) {
            result.append('1');
        }
        System.out.println(result.toString());
    }
}
