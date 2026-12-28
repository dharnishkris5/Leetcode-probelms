class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        boolean[] lit = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            lit[i] = cur > 0;
        }
        int ans = 0;
        int i = 0;
        while (i < n) {
            if (lit[i]) {
                i++;
            } else {
                ans++;
             
                i += 3;
            }
        }

        return ans;
    }
}