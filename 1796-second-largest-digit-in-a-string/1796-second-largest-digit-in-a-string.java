class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secondmax = -1;

        for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') {
                int digit = ch - '0';

                if (digit > max) {
                    secondmax = max;
                    max = digit;
                }
                else if (digit > secondmax && digit != max) 
                    secondmax = digit;
            }
        }

        return secondmax;
    }
}