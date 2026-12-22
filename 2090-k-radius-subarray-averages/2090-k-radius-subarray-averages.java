class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int[] avgs = new int[n];
        Arrays.fill(avgs, -1);

        long win = 2L * k + 1;
        if (win > n) {
            return avgs;
        }

        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }

        int size = (int) win;
        for (int i = k; i < n - k; i++) {
            long sum = pre[i + k + 1] - pre[i - k];
            avgs[i] = (int) (sum / size);
        }

        return avgs;
    }
}