class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        int distinct = 0;
        for (char ch : s.toCharArray()) {
            if (freq[ch - 'a'] == 0) {
                distinct++;
            }
            freq[ch - 'a']++;
        }
        if (distinct <= k)
            return 0;

        int remove = distinct - k;
        int ans = 0;
        int temp = 1;
        while (remove > 0) {
            for (int i = 0; i < 26; i++) {
                if (freq[i] == temp) {
                    freq[i] = 0;
                    ans += temp;
                    remove--;
                }
                if (remove == 0) {
                    break;
                }
            }
            temp++;
        }
        return ans;
    }
}