package com.coding.challenge.greedy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class MinimumLightsToIlluminateRoad {
	private static final int ADDITIONAL_BULB_COVERAGE = 3;

	MinimumLightsToIlluminateRoad() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		final int[] lights1 = { 0, 0, 0, 0 };
		assert minLights(lights1) == 2;

		final int[] lights2 = { 0, 0, 0, 2, 0 };
		assert minLights(lights2) == 1;

		final int[] lights3 = { 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 7, 0, 0 };
		assert minLights(lights3) == 1;
	}

	static int minLights(int[] lights) {
		final int n = lights.length;
		// init.
		final List<int[]> visibleIntervals = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			final int v = lights[i];
			if (v > 0) {
				final int start = Math.max(0, i - v);
				final int end = Math.min(n - 1, i + v);
				visibleIntervals.add(new int[] { start, end });
			}
		}
		Collections.sort(visibleIntervals, (a, b) -> Integer.compare(a[0], b[0]));

		int b = 0;
		int maxVisible = -1;
		for (int[] visibleInterval : visibleIntervals) {
			final int currStart = visibleInterval[0];
			final int currEnd = visibleInterval[1];
			if (currStart <= maxVisible + 1) {
				// merge the two visible intervals together.
				maxVisible = Math.max(maxVisible, currEnd);
			} else {
				// Dark interval found. Let's install some additional bulbs.
				final int darkSlots = currStart - maxVisible - 1;
				b = b + (darkSlots + 2) / ADDITIONAL_BULB_COVERAGE;
				maxVisible = currEnd;
			}
		}

		b = b + (n - 1 - maxVisible + 2) / ADDITIONAL_BULB_COVERAGE;
		return b;
	}
}
