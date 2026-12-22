import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int remove = 26 - k;

        for (int i = 0; i < remove; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}