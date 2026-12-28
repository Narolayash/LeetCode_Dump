class Solution {
    public int calPoints(String[] operations) {
        int n = operations.length;
        int[] scores = new int[n];
        int pointer = -1;

        for (int i=0; i<n; i++) {
            String ch = operations[i];
            if (ch.equals("D")) {
                scores[++pointer] = scores[pointer - 1] * 2;
            }
            else if (ch.equals("C")) {
                pointer--;
            }
            else if (ch.equals("+")) {
                scores[++pointer] = scores[pointer - 1] + scores[pointer - 2];
            }
            else {
                scores[++pointer] = Integer.parseInt(ch);
            }
        }

        int totalOfAllScores = 0;

        for (int i=0; i<=pointer; i++) {
            totalOfAllScores += scores[i];
        }

        return totalOfAllScores;
    }
}