class Solution {
    public long appealSum(String s) {
        long total = 0;
        long current = 0;
        int[] lastSeen = new int[26];

        for (int i = 0; i < 26; i++) {
            lastSeen[i] = -1;
        }

        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';

            current += i - lastSeen[index];
            total += current;

            lastSeen[index] = i;
        }

        return total;
    }
}