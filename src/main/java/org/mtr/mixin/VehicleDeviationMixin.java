package org.mtr.mixin;

import org.mtr.core.data.Vehicle;
import org.mtr.tool.CircularTime;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = Vehicle.class, remap = false)
abstract class VehicleDeviationMixin {

	@Redirect(
			method = "updateDeviation()V",
			at = @At(value = "INVOKE", target = "Lorg/mtr/core/tool/Utilities;circularDifference(JJJ)J"),
			require = 1
	)
	private static long rabbitworld$circularDeviation(long elapsedSinceDeparture, long expectedTravelTime, long period) {
		return CircularTime.difference(elapsedSinceDeparture, expectedTravelTime, period);
	}
}
