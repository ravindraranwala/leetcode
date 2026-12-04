package com.coding.challenge.string;

class FirstMatchingCharacterFromBothEnds {
	FirstMatchingCharacterFromBothEnds() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		assert firstMatchingIndex("abcacbd") == 1;
		assert firstMatchingIndex("abc") == 1;
		assert firstMatchingIndex("abcdab") == -1;
	}

	static int firstMatchingIndex(String s) {
		final int n = s.length();
		final int mid = (n + 1) / 2;
		for (int i = 0; i < mid; i++)
			if (s.charAt(i) == s.charAt(n - 1 - i))
				return i;

		return -1;
	}
}
