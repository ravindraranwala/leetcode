package com.coding.challenge.hash.table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ToggleLightBulbs {
	private static final int INITIAL_STATUS = 0;

	ToggleLightBulbs() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		final List<Integer> bulbs1 = List.of(10, 30, 20, 10);
		assert List.of(20, 30).equals(toggleLightBulbs(bulbs1));

		final List<Integer> bulbs2 = List.of(100, 100);
		assert toggleLightBulbs(bulbs2).isEmpty();
	}

	static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
		final Map<Integer, Integer> bulbStatus = new HashMap<>();
		for (Integer bulbId : bulbs) {
			if (!bulbStatus.containsKey(bulbId)) {
				bulbStatus.put(bulbId, INITIAL_STATUS);
			}

			// flip the bit using the logical XOR operator.
			bulbStatus.put(bulbId, bulbStatus.get(bulbId) ^ 1);
		}

		final List<Integer> onBulbs = new ArrayList<>();
		for (Integer bulbId : bulbStatus.keySet()) {
			if (bulbStatus.get(bulbId) == 1) {
				onBulbs.add(bulbId);
			}
		}
		Collections.sort(onBulbs);
		return onBulbs;
	}
}
