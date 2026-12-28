
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        // Step 1: Mark the coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;

                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        // Step 2: Find positions that are not illuminated
        int coverage = 0;
        int gap = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage == 0) {
                gap++;
            } else {
                // Fill the previous continuous dark segment
                ans += (gap + 2) / 3;
                gap = 0;
            }
        }

        // Step 3: Handle a dark segment at the end
        ans += (gap + 2) / 3;

        return ans;
    }
}
