import java.util.Arrays;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];

        Arrays.fill(L, 1);
        Arrays.fill(R, 1);

        // Longest arithmetic subarray ending at each index.
        for (int i = 1; i < n; i++) {
            L[i] = (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
                    ? L[i - 1] + 1 : 2;
        }

        // Longest arithmetic subarray starting at each index.
        for (int i = n - 2; i >= 0; i--) {
            R[i] = (i <= n - 3 && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1])
                    ? R[i + 1] + 1 : 2;
        }

        int best = 0;

        // Case 1: No element is changed.
        for (int length : L) {
            best = Math.max(best, length);
        }

        // Cases 2 and 3: Extend one run or join two runs by changing nums[i].
        for (int i = 0; i < n; i++) {
            if (i >= 1) {
                best = Math.max(best, L[i - 1] + 1);
            }
            if (i <= n - 2) {
                best = Math.max(best, R[i + 1] + 1);
            }

            if (i >= 1 && i <= n - 2 && (nums[i + 1] - nums[i - 1]) % 2 == 0) {
                int d = (nums[i + 1] - nums[i - 1]) / 2;

                int left = (i >= 2 && nums[i - 1] - nums[i - 2] == d)
                        ? L[i - 1] : 1;
                int right = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d)
                        ? R[i + 1] : 1;

                best = Math.max(best, left + 1 + right);
            }
        }

        return Math.min(best, n);
    }
}
