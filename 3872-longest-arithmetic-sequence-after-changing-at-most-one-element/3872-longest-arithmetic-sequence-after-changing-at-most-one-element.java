
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;

        for (int i = 2; i < n; i++) {
            left[i] = (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
                    ? left[i - 1] + 1 : 2;
        }

        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            right[i] = (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1])
                    ? right[i + 1] + 1 : 2;
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        for (int i = 0; i < n; i++) {
            int l = (i > 0) ? left[i - 1] : 0;
            int r = (i < n - 1) ? right[i + 1] : 0;

            ans = Math.max(ans, l + 1);
            ans = Math.max(ans, r + 1);

            if (i > 0 && i < n - 1) {
                int sum = nums[i - 1] + nums[i + 1];

                if (sum % 2 == 0) {
                    int d = (nums[i + 1] - nums[i - 1]) / 2;

                    int leftLen = 1;
                    int rightLen = 1;

                    if (i >= 2 && nums[i - 1] - nums[i - 2] == d) {
                        leftLen = left[i - 1];
                    }

                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                        rightLen = right[i + 1];
                    }

                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }

        return Math.min(ans, n);
    }
}
