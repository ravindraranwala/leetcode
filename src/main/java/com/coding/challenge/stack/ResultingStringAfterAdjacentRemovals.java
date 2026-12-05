package com.coding.challenge.stack;

import java.util.ArrayDeque;
import java.util.Deque;

class ResultingStringAfterAdjacentRemovals {
	private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
	private static final char FIRST_LETTER = 'a';

	ResultingStringAfterAdjacentRemovals() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		assert "c".equals(resultingString("abc"));
		assert resultingString("adcb").isEmpty();
		assert "db".equals(resultingString("zadb"));
		assert "db".equals(resultingString("azdb"));
	}

	static String resultingString(String s) {
		final Deque<Character> stack = new ArrayDeque<>();
		for (char ch : s.toCharArray()) {
			if (stack.isEmpty())
				stack.push(ch);
			else if (adjacentInAlphabet(stack.peek(), ch))
				stack.pop();
			else
				stack.push(ch);
		}

		final StringBuilder ans = new StringBuilder();
		while (!stack.isEmpty())
			ans.append(stack.pop());

		return ans.reverse().toString();
	}

	private static boolean adjacentInAlphabet(char ch1, char ch2) {
		if (successor(ch1) == ch2)
			return true;
		if (predecessor(ch1) == ch2)
			return true;

		return false;
	}

	private static char successor(char ch) {
		return ALPHABET.charAt((index(ch) + 1) % ALPHABET.length());
	}

	private static int index(char ch) {
		return ch - FIRST_LETTER;
	}

	private static char predecessor(char ch) {
		return ALPHABET.charAt(Math.floorMod(index(ch) - 1, ALPHABET.length()));
	}
}
