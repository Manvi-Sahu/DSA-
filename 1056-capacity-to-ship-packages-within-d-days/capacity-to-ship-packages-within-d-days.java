class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int st = 0, end = 0;

        for (int i = 0; i < weights.length; i++) {
            st = Math.max(st, weights[i]);
            end += weights[i];
        }

        int res = -1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (valid(weights, mid, days)) {
                res = mid;
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return res;
    }

    public boolean valid(int[] weights, int cap, int days) {
        int count = 1;
        int sum = 0;

        for (int i = 0; i < weights.length; i++) {
            if (sum + weights[i] > cap) {
                count++;
                sum = weights[i];
            } else {
                sum += weights[i];
            }
        }

        return count <= days;
    }
}