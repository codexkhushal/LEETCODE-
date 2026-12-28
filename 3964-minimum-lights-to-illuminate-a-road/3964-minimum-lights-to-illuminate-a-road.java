class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                diff[r + 1]--;
            }
        }

        int[] lit = new int[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            lit[i] = cur;
        }

        int ans = 0;
        int i = 0;
        while (i < n) {
            if (lit[i] > 0) {
                i++;
            } else {
                ans++;
                i += 3;
            }
        }

        return ans;
    }
}