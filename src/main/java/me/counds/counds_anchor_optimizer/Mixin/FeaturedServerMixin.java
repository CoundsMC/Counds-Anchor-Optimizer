package me.counds.counds_anchor_optimizer.Mixin;

import me.counds.counds_anchor_optimizer.Util.FeaturedServerStyle;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget;
import net.minecraft.client.network.ServerInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MultiplayerServerListWidget.ServerEntry.class)
public abstract class FeaturedServerMixin {
    @Shadow
    @Final
    private ServerInfo server;

    @Redirect(method = "render(Lnet/minecraft/client/gui/DrawContext;IIZF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Ljava/lang/String;III)V"))
    private void drawXenorName(DrawContext context, TextRenderer renderer, String text, int x, int y, int color) {
        if (text.equals(this.server.name) && FeaturedServerStyle.isXenor(this.server.address)) {
            FeaturedServerStyle.drawXenorName(context, renderer, x, y);
        } else {
            context.drawTextWithShadow(renderer, text, x, y, color);
        }
    }
}