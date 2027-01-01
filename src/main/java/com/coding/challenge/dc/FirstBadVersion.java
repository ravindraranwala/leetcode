package com.coding.challenge.dc;

class FirstBadVersion extends VersionControl {
	FirstBadVersion() {

	}

	public static void main(String[] args) {
		assert new FirstBadVersion().firstBadVersion(2126753390) == 1702766719;
	}

	int firstBadVersion(int n) {
		return firstBadVersion(1, n);
	}

	private int firstBadVersion(int i, int j) {
		// base case of the recursion.
		if (i == j) {
			return i;
		}

		final int mid = (int) ((((long) i) + j) / 2);
		if (isBadVersion(mid)) {
			return firstBadVersion(i, mid);
		} else {
			return firstBadVersion(mid + 1, j);
		}
	}
}
