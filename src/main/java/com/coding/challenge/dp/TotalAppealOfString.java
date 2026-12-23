package com.coding.challenge.dp;

class TotalAppealOfString {
	private static final int ALPHABET_SIZE = 26;
	private static final char FIRST_LETTER = 'a';

	TotalAppealOfString() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		assert appealSum("abcccdeb") == 87;
		assert appealSum("abbca") == 28;
		assert appealSum("code") == 20;
	}

	static long appealSum(String s) {
		final int n = s.length();
		final int[] lastIdx = new int[ALPHABET_SIZE];
		// init.
		for (int i = 0; i < ALPHABET_SIZE; i++)
			lastIdx[i] = -1;

		long totalAppeal = 0;
		for (int i = 0, currAppeal = 0; i < n; i++) {
			final char ch = s.charAt(i);
			currAppeal = currAppeal + i - lastIdx[ch - FIRST_LETTER];
			totalAppeal = totalAppeal + currAppeal;
			lastIdx[ch - FIRST_LETTER] = i;
		}
		return totalAppeal;
	}
}
