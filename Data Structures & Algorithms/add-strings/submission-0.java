//from leetcode - https://leetcode.com/problems/add-strings/
class Solution {
    public String addStrings(String num1, String num2) {
        
        int longLength = -1;
        int shortLength = -1;

        String longString = "";
        String shortString = "";

        //first, get the lengths
        if(num1.length()>num2.length()){
            longLength = num1.length();
            longString = num1;
            shortLength = num2.length();
            shortString = num2;
        }else{
            longLength = num2.length();
            longString = num2;
            shortLength = num1.length();
            shortString = num1;
        }

        //second, go over the longLength
        String result = "";
        int carry = 0;
        int sIdx = shortLength-1;
        for(int i=longLength-1; i>=0; i--){

            //get first digit
            int v1 = longString.charAt(i) - '0';

            //get secodn digit
            int v2 = 0;
            if(sIdx>=0){
                v2 = shortString.charAt(sIdx) - '0';
            }else{
                v2 = 0;
            }
            sIdx--;
            
            //sum
            int sum = v1 + v2 + carry;

            //get digit and carry
            //note that to get carry we divide, to get r we mod
            int r = sum % 10;
            int c = sum / 10;
            carry = c;

            //append to result
            result = Integer.toString(r) + result;
        }

        //this is important
        //dont ignore the remaining carry
        if (carry > 0) {
            result = Integer.toString(carry) + result;
        }

        return result;
    }
}
