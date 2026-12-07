package org.mtr.mixin;

import org.mtr.core.simulation.Simulator;
import org.mtr.tool.CircularTime;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = Simulator.class, remap = false)
abstract class SimulatorTimetableMixin {

	@Redirect(
			method = "matchMillis(J)I",
			at = @At(value = "INVOKE", target = "Lorg/mtr/core/tool/Utilities;circularDifference(JJJ)J"),
			require = 2
	)
	private static long rabbitworld$circularTimetableDifference(long first, long second, long period) {
		return CircularTime.difference(first, second, period);
	}
}
