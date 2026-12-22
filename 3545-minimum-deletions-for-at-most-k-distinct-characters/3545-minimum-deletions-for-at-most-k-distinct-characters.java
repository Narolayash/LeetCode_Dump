class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        int distinct = 0;

        for (char ch : s.toCharArray()) {
            if (count[ch - 'a'] == 0) distinct++;
            count[ch - 'a']++;
        }

        if (distinct <= k) return 0;

        int minimumDeletions = 0;
        while (distinct > k) {
            int min = Integer.MAX_VALUE;
            int position = 0;
            for (int i=0; i<26; i++) {
                if (count[i] != 0 && count[i] < min) {
                    min = count[i];
                    position = i;
                }
            }

            minimumDeletions += min;
            count[position] = 0;
            distinct--;
        }

        return minimumDeletions;
    }
}