package com.coding.challenge.hash.table;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class ReplaceElementsInAnArray {
	ReplaceElementsInAnArray() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		final int[] nums1 = { 1, 2, 4, 6 };
		final int[][] operations1 = { { 1, 3 }, { 4, 7 }, { 6, 1 } };
		final int[] ans1 = { 3, 2, 7, 1 };
		assert Arrays.equals(ans1, arrayChange(nums1, operations1));

		final int[] nums2 = { 1, 2 };
		final int[][] operations2 = { { 1, 3 }, { 2, 1 }, { 3, 2 } };
		final int[] ans2 = { 2, 1 };
		assert Arrays.equals(ans2, arrayChange(nums2, operations2));
	}

	static int[] arrayChange(int[] nums, int[][] operations) {
		final int m = nums.length;
		final int[] arr = new int[m];
		final Map<Integer, Integer> eltToIdx = new HashMap<>();
		// init.
		System.arraycopy(nums, 0, arr, 0, m);
		for (int i = 0; i < m; i++)
			eltToIdx.put(nums[i], i);

		for (int[] op : operations) {
			final int idx = eltToIdx.remove(op[0]);
			arr[idx] = op[1];
			eltToIdx.put(op[1], idx);
		}
		return arr;
	}
}
