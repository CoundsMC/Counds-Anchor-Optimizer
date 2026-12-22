package me.counds.counds_anchor_optimizer;

import me.counds.counds_anchor_optimizer.Util.XenorServerAdder;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class AnchorOptimizer implements ModInitializer {
	public static final String MOD_ID = "counds_anchor_optimizer";

	@Override
	public void onInitialize() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			XenorServerAdder.addOnce();
		});
	}
}