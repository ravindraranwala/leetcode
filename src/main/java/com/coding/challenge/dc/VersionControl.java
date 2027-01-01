package com.coding.challenge.dc;

class VersionControl {
	private static final int FIRST_BAD_VERSION = 1702766719;

	public VersionControl() {

	}

	public boolean isBadVersion(int version) {
		return version >= FIRST_BAD_VERSION;
	}
}
