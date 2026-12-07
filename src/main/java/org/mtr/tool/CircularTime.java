package org.mtr.tool;

/** Calculates the shortest signed difference between two times in a repeating schedule. */
public final class CircularTime {

	private CircularTime() {
	}

	public static long difference(long first, long second, long period) {
		// Backport the constant-time timetable calculation from Transport Simulation Core (76d9f17).
		if (first == second) {
			return 0;
		}
		if (period <= 0) {
			throw new IllegalArgumentException("The circular range must be positive");
		}

		final long halfPeriod = period / 2;
		long difference = Math.floorMod(first, period) - Math.floorMod(second, period);
		if (difference > halfPeriod) {
			difference -= period;
		} else if (difference < -halfPeriod) {
			difference += period;
		}
		if ((period & 1) == 0 && Math.abs(difference) == halfPeriod) {
			return first > second ? halfPeriod : -halfPeriod;
		}
		return difference;
	}
}
