class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        char prev = ' ';
        for (int i=0; i<chars.length; i++) {
            char ch = chars[i];
            if (Character.isLetter(ch)) {
                prev = ch;
            }
            else {
                chars[i] = (char)(prev + (ch - '0'));
            }
        }

        return new String(chars);
    }
}