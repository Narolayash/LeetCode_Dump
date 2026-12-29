class Solution {
    public int findPermutationDifference(String s, String t) {
        int[] indexes = new int[26];

        for (int i=0; i<s.length(); i++) {
            indexes[s.charAt(i) -  'a'] = i;
        }

        int difference = 0;
        for (int i=0; i<t.length(); i++) {
            difference += Math.abs(indexes[t.charAt(i) - 'a'] - i);
        }

        return difference;
    }
}