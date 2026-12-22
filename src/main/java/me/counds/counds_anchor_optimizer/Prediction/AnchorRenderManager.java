package me.counds.counds_anchor_optimizer.Prediction;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public final class AnchorRenderManager {
    private AnchorRenderManager() {}

    public static BlockState getRenderState(BlockPos pos, BlockState actualState) {
        return AnchorPredictionManager.getPredictedState(pos, actualState);
    }
}