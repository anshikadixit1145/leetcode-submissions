class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark intervals illuminated by existing working bulbs
        for (int i = 0; i < n; i++) {
            int radius = lights[i];
            if (radius > 0) {
                int left = Math.max(0, i - radius);
                int right = Math.min(n - 1, i + radius);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Sweep through the road and greedily cover dark runs
        int activeLights = 0;
        int darkRun = 0;
        int addedBulbs = 0;

        for (int i = 0; i < n; i++) {
            activeLights += diff[i];
            if (activeLights == 0) {
                darkRun++;
            } else {
                addedBulbs += (darkRun + 2) / 3;
                darkRun = 0;
            }
        }

        // Add bulbs for any trailing dark segment at the end of the road
        addedBulbs += (darkRun + 2) / 3;

        return addedBulbs;
    }
}
