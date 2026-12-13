package com.coding.challenge.string;

class ReplaceAllDigitsWithCharacters {
	private static final char ZERO = '0';
	private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

	ReplaceAllDigitsWithCharacters() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		assert "abcdef".equals(replaceDigits("a1c1e1"));
		assert "abbdcfdhe".equals(replaceDigits("a1b2c3d4e"));
	}

	static String replaceDigits(String s) {
		final int n = s.length();
		final char[] a = new char[n];
		char lastSeenLetter = s.charAt(0);
		a[0] = s.charAt(0);

		for (int i = 1; i < n; i++) {
			final char ch = s.charAt(i);
			if (Character.isLetter(ch)) {
				a[i] = ch;
				lastSeenLetter = ch;
			} else
				a[i] = ALPHABET.charAt(lastSeenLetter - ALPHABET.charAt(0) + s.charAt(i) - ZERO);
		}
		return new String(a);
	}
}
