package com.coding.challenge.simulation;

class TrafficSignalColor {
	private static final String GREEN = "Green";
	private static final String ORANGE = "Orange";
	private static final String RED = "Red";
	private static final String INVALID = "Invalid";
	private static final int GREEN_TIME = 0;
	private static final int ORANGE_TIME = 30;
	private static final int RED_TIME_START = 31;
	private static final int RED_TIME_END = 90;

	TrafficSignalColor() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		assert RED.equals(trafficSignal(60));
		assert INVALID.equals(trafficSignal(5));
	}

	static String trafficSignal(int timer) {
		if (timer == GREEN_TIME)
			return GREEN;
		if (timer == ORANGE_TIME)
			return ORANGE;
		if (timer >= RED_TIME_START && timer <= RED_TIME_END)
			return RED;

		return INVALID;
	}
}
