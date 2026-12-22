package me.counds.counds_anchor_optimizer.Prediction;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class AnchorPredictionManager {
    private static final Map<BlockPos, BlockState> predictions = new ConcurrentHashMap<>();

    private AnchorPredictionManager() {}

    public static void predict(BlockPos pos, BlockState state) {
        predictions.put(pos.toImmutable(), state);
    }

    public static BlockState getPredictedState(BlockPos pos, BlockState actualState) {
        return predictions.getOrDefault(pos, actualState);
    }

    public static BlockState remove(BlockPos pos) {
        return predictions.remove(pos);
    }
}