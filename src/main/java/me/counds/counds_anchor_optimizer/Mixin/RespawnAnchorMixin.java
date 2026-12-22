package me.counds.counds_anchor_optimizer.Mixin;

import me.counds.counds_anchor_optimizer.Prediction.AnchorPredictionManager;

import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class RespawnAnchorMixin {

    @Inject(method = "interactBlock", at = @At("RETURN"))
    private void predict(ClientPlayerEntity player, Hand hand, BlockHitResult hitResult, CallbackInfoReturnable<ActionResult> cir) {
        if (!cir.getReturnValue().isAccepted()) {
            return;
        }

        var world = player.getEntityWorld();
        var pos = hitResult.getBlockPos();
        var state = world.getBlockState(pos);

        if (!state.isOf(Blocks.RESPAWN_ANCHOR)) {
            return;
        }

        int charges = state.get(RespawnAnchorBlock.CHARGES);
        boolean holdingGlowstone = player.getStackInHand(hand).isOf(Items.GLOWSTONE);
        boolean nether = world.getRegistryKey() == World.NETHER;

        if (holdingGlowstone && charges < 4) {
            AnchorPredictionManager.predict(pos, state.with(RespawnAnchorBlock.CHARGES, charges + 1));
            return;
        }

        if (!nether && charges > 0) {
            AnchorPredictionManager.predict(pos, Blocks.AIR.getDefaultState());
        }
    }
}