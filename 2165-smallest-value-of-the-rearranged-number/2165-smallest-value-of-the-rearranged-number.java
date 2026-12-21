class Solution {
    public long smallestNumber(long num) {
        boolean isNegative = num < 0;

        char[] charArr = String.valueOf(Math.abs(num)).toCharArray();
        int n = charArr.length;

        for (int i=1; i<n; i++) {
            char key = charArr[i];
            int j = i - 1;
            while (j >= 0 && charArr[j] > key) {
                charArr[j+1] = charArr[j];
                j--;
            }
            charArr[j+1] = key;
        }

        if (isNegative) {
            for (int i=0; i < n / 2; i++) {
                char temp = charArr[i];
                charArr[i] = charArr[n - i - 1];
                charArr[n - i - 1] = temp;
            }
        }
        else {
            for (int i=0; i < n; i++) {
                if (charArr[i] != '0') {
                    char temp = charArr[0];
                    charArr[0] = charArr[i];
                    charArr[i] = temp;
                    break;
                }
            }
        }

        long ans = Long.parseLong(new String(charArr));

        return isNegative ? -ans : ans;
    }
}