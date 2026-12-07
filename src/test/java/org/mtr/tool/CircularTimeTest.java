package org.mtr.tool;

import org.junit.jupiter.api.Test;
import org.mtr.core.tool.Utilities;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CircularTimeTest {

	private static final long DAY = Utilities.MILLIS_PER_DAY;

	@Test
	void matchesTheOldCodeAcrossMidnightAndAtHalfDay() {
		final long halfDay = DAY / 2;
		final long[] times = {-DAY - 1, -halfDay, -1, 0, 1, halfDay - 1, halfDay, halfDay + 1, DAY - 1, DAY, DAY + 1, 2 * DAY};

		for (final long first : times) {
			for (final long second : times) {
				assertEquals(Utilities.circularDifference(first, second, DAY), CircularTime.difference(first, second, DAY));
			}
		}
	}

	@Test
	void matchesTheOldCodeForWallClockAndTimeOfDay() {
		final long wallClock = Instant.parse("2026-12-01T09:08:20Z").toEpochMilli();
		final long midnight = wallClock - Math.floorMod(wallClock, DAY);

		for (final long departure : new long[] {0, 1, DAY / 2, DAY - 1}) {
			assertEquals(Utilities.circularDifference(wallClock, departure, DAY), CircularTime.difference(wallClock, departure, DAY));
			assertEquals(Utilities.circularDifference(departure, wallClock, DAY), CircularTime.difference(departure, wallClock, DAY));
			assertEquals(Utilities.circularDifference(wallClock, midnight + departure, DAY), CircularTime.difference(wallClock, midnight + departure, DAY));
		}
	}

	@Test
	void matchesTheOldCodeForVehicleDeviationWithDifferentPeriods() {
		final long elapsedSinceDeparture = Instant.parse("2026-12-01T09:08:20Z").toEpochMilli() - 7 * 3_600_000L;
		final long expectedTravelTime = 12 * 60_000L;

		for (final long period : new long[] {DAY, 1_200_000L, 4_571_723L}) {
			assertEquals(Utilities.circularDifference(elapsedSinceDeparture, expectedTravelTime, period), CircularTime.difference(elapsedSinceDeparture, expectedTravelTime, period));
		}
	}
}
