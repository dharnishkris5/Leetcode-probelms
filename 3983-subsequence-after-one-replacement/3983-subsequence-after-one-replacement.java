class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // pref[i]: earliest index in t that matches s[0..i] in order (-1 if impossible)
        int[] pref = new int[n];
        int p = 0;
        for (int i = 0; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p < m) {
                pref[i] = p;
                p++;
            } else {
                pref[i] = -1;
            }
        }

        // Already a subsequence without any replacement
        if (pref[n - 1] != -1) {
            return true;
        }

        // suff[i]: latest index in t that matches s[i..n-1] in order (-1 if impossible)
        int[] suff = new int[n];
        int q = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            if (q >= 0) {
                suff[i] = q;
                q--;
            } else {
                suff[i] = -1;
            }
        }

        // Case 1: replace s[0]; s[1..n-1] must fit in t with at least one char before suff[1]
        if (n == 1 || (suff[1] != -1 && suff[1] > 0)) {
            return true;
        }

        // Case 2: replace s[n-1]; s[0..n-2] must fit in t with at least one char after pref[n-2]
        if (pref[n - 2] != -1 && pref[n - 2] < m - 1) {
            return true;
        }

        // Case 3: replace s[i] for 0 < i < n - 1
        // Need at least one character in t strictly between pref[i - 1] and suff[i + 1]
        for (int i = 1; i < n - 1; i++) {
            int left = pref[i - 1];
            int right = suff[i + 1];
            if (left != -1 && right != -1 && left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}