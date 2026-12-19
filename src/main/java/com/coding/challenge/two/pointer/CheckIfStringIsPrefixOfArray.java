package com.coding.challenge.two.pointer;

class CheckIfStringIsPrefixOfArray {
	CheckIfStringIsPrefixOfArray() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		final String[] words1 = { "i", "love", "leetcode", "apples" };
		assert isPrefixString("iloveleetcode", words1);

		final String[] words2 = { "apples", "i", "love", "leetcode" };
		assert !isPrefixString("iloveleetcode", words2);
	}

	static boolean isPrefixString(String s, String[] words) {
		final int n = s.length();
		final int m = words.length;
		boolean ans = true;
		int i = 0;
		int w = 0;
		int l = 0;

		while (i < n && w < m) {
			ans = ans && s.charAt(i) == words[w].charAt(l);
			i = i + 1;
			l = l + 1;
			if (l == words[w].length()) {
				w = w + 1;
				l = 0;
			}
		}
		return i == n && l == 0 && ans;
	}
}
