package com.coding.challenge.prefix.sum;

class MinimumAverageDifference {
	MinimumAverageDifference() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		final int[] nums1 = { 2, 5, 3, 9, 5, 3 };
		assert minimumAverageDifference(nums1) == 3;

		final int[] nums2 = { 0 };
		assert minimumAverageDifference(nums2) == 0;
	}

	static int minimumAverageDifference(int[] nums) {
		long sum = 0;
		for (int v : nums)
			sum = sum + v;

		final int n = nums.length;
		int k = -1;
		int minAvgDiff = Integer.MAX_VALUE;
		long preSum = 0;
		for (int i = 0; i < n - 1; i++) {
			preSum = preSum + nums[i];
			final int currAvgDiff = (int) Math.abs(preSum / (i + 1) - (sum - preSum) / (n - i - 1));
			if (currAvgDiff < minAvgDiff) {
				k = i;
				minAvgDiff = currAvgDiff;
			}
		}

		if (sum / n < minAvgDiff) {
			minAvgDiff = (int) (sum / n);
			k = n - 1;
		}

		return k;
	}
}
