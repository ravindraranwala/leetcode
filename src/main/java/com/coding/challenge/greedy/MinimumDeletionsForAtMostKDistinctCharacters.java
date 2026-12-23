package com.coding.challenge.greedy;

import java.util.Arrays;

class MinimumDeletionsForAtMostKDistinctCharacters {
	private static final int ALPHABET_SIZE = 26;
	private static final char FIRST_LETTER = 'a';

	MinimumDeletionsForAtMostKDistinctCharacters() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		assert minDeletion("abc", 2) == 1;
		assert minDeletion("aabb", 2) == 0;
		assert minDeletion("yyyzz", 1) == 2;

	}

	static int minDeletion(String s, int k) {
		final int[] f = new int[ALPHABET_SIZE];
		for (char ch : s.toCharArray())
			f[ch - FIRST_LETTER] = f[ch - FIRST_LETTER] + 1;

		Arrays.sort(f);
		int delCnt = 0;
		for (int i = 0, distCnt = ALPHABET_SIZE; distCnt > k; i++) {
			delCnt = delCnt + f[i];
			distCnt = distCnt - 1;
		}
		return delCnt;
	}
}
