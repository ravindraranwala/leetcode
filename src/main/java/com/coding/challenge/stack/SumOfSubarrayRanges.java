package com.coding.challenge.stack;

import java.util.ArrayDeque;
import java.util.Deque;

class SumOfSubarrayRanges {
	SumOfSubarrayRanges() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		final int[] nums1 = { 1, 2, 3 };
		assert subArrayRanges(nums1) == 4;

		final int[] nums2 = { 1, 3, 3 };
		assert subArrayRanges(nums2) == 4;

		final int[] nums3 = { 4, -2, -3, 4, 1 };
		assert subArrayRanges(nums3) == 59;

		final int[] nums4 = { 22, -12, 88, 56, -3, -96 };
		assert subArrayRanges(nums4) == 1613;
	}

	static long subArrayRanges(int[] nums) {
		final int n = nums.length;
		long rangeSum = 0;
		long maxSum = 0;
		long minSum = 0;
		final Deque<Integer> incStack = new ArrayDeque<>();
		final Deque<Integer> decStack = new ArrayDeque<>();

		for (int i = 0; i < n; i++) {
			// attribute to the one element sub array first.
			maxSum = maxSum + nums[i];
			while (!decStack.isEmpty() && nums[decStack.peek()] < nums[i]) {
				int maxValIdx = decStack.pop();
				final long subArrCnt = decStack.isEmpty() ? maxValIdx + 1 : maxValIdx - decStack.peek();
				maxSum = maxSum + (nums[i] - nums[maxValIdx]) * subArrCnt;
			}
			decStack.push(i);

			// attribute to the one element sub array first.
			minSum = minSum + nums[i];
			while (!incStack.isEmpty() && nums[incStack.peek()] > nums[i]) {
				final int minValIdx = incStack.pop();
				final long subArrCnt = incStack.isEmpty() ? minValIdx + 1 : minValIdx - incStack.peek();
				minSum = minSum + (nums[i] - nums[minValIdx]) * subArrCnt;
			}

			incStack.push(i);
			rangeSum = rangeSum + maxSum - minSum;
		}
		return rangeSum;
	}
}
