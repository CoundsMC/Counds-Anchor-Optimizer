package me.counds.counds_anchor_optimizer.Mixin;

import me.counds.counds_anchor_optimizer.Prediction.AnchorPredictionManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class AnchorUpdateMixin {

    @Inject(method = "onBlockUpdate", at = @At("TAIL"))
    private void reconcile(BlockUpdateS2CPacket packet, CallbackInfo ci) {
        var pos = packet.getPos();
        var predicted = AnchorPredictionManager.remove(pos);
        if (predicted == null) {
            return;
        }

        var client = MinecraftClient.getInstance();
        if (client.world == null) {
            return;
        }

        var actualState = packet.getState();
        client.world.scheduleBlockRerenderIfNeeded(pos, predicted, actualState);
    }
}