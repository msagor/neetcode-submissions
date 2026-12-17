
//implemented myself
class Solution {

    public String multiply(String num1, String num2) {

        // FIX: Handle multiplication by zero
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        // FIX: Keep stack local to the method
        Stack<String> addMe = new Stack<>();

        int longLength = -1;
        int shortLength = -1;

        String longString = "";
        String shortString = "";

        // First, get the lengths
        if (num1.length() > num2.length()) {
            longLength = num1.length();
            longString = num1;
            shortLength = num2.length();
            shortString = num2;
        } else {
            longLength = num2.length();
            longString = num2;
            shortLength = num1.length();
            shortString = num1;
        }

        int zeroAppend = 0;

        for (int i = longLength - 1; i >= 0; i--) {

            // Get one digit of longString
            int v1 = longString.charAt(i) - '0';

            // Multiply one digit with the entire shortString
            String mult = multSegment(v1, shortString);

            // Append zeros according to place value
            // FIX: Use j instead of i
            for (int j = 0; j < zeroAppend; j++) {
                mult = mult + '0';
            }

            // Increment place value
            zeroAppend++;

            // Push non-zero products into the stack
            if (mult.charAt(0) != '0') {
                addMe.push(mult);
            }
        }

        // Add all the values in the stack
        // FIX: Use String and initialize to "0"
        String result = "0";

        while (!addMe.isEmpty()) {
            result = addStrings(result, addMe.pop());
        }

        return result;
    }

    // Multiply one digit with an entire string
    // FIX: Accept an integer and rename parameters
    public String multSegment(int digit, String num) {

        if (digit == 0) {
            return "0";
        }

        String result = "";
        int carry = 0;

        for (int l = num.length() - 1; l >= 0; l--) {

            int sc = digit;
            int lc = num.charAt(l) - '0';

            int mc = (sc * lc) + carry;

            int r = mc % 10;
            int c = mc / 10;

            carry = c;

            result = Integer.toString(r) + result;
        }

        // Get the remaining carry
        if (carry > 0) {
            result = Integer.toString(carry) + result;
        }

        // FIX: Return the result
        return result;
    }

    // Add two strings and return a string
    public String addStrings(String num1, String num2) {

        int longLength = -1;
        int shortLength = -1;

        String longString = "";
        String shortString = "";

        // First, get the lengths
        if (num1.length() > num2.length()) {
            longLength = num1.length();
            longString = num1;
            shortLength = num2.length();
            shortString = num2;
        } else {
            longLength = num2.length();
            longString = num2;
            shortLength = num1.length();
            shortString = num1;
        }

        String result = "";
        int carry = 0;
        int sIdx = shortLength - 1;

        for (int i = longLength - 1; i >= 0; i--) {

            // Get first digit
            int v1 = longString.charAt(i) - '0';

            // Get second digit
            int v2 = 0;

            if (sIdx >= 0) {
                v2 = shortString.charAt(sIdx) - '0';
            }

            sIdx--;

            // Calculate sum
            int sum = v1 + v2 + carry;

            // Calculate remainder and carry
            int r = sum % 10;
            int c = sum / 10;

            carry = c;

            // Prepend digit to result
            result = Integer.toString(r) + result;
        }

        // Do not ignore remaining carry
        if (carry > 0) {
            result = Integer.toString(carry) + result;
        }

        return result;
    }
}
