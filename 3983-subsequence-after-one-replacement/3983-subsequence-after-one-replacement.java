class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] pref = new int[n];
        int p = 0;
        for (int i = 0; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p == m) {
                pref[i] = -1;
            } else {
                pref[i] = p;
                p++;
            }
        }

        if (pref[n - 1] != -1) {
            return true;
        }

        int[] suff = new int[n];
        int q = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            if (q < 0) {
                suff[i] = m;
            } else {
                suff[i] = q;
                q--;
            }
        }

        for (int i = 0; i < n; i++) {
            boolean leftOk = (i == 0) || (pref[i - 1] != -1);
            boolean rightOk = (i == n - 1) || (suff[i + 1] != m);
            if (!leftOk || !rightOk) {
                continue;
            }
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];
            if (right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}