package me.counds.counds_anchor_optimizer.Util;

import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.ServerList;

public final class XenorServerAdder {
    private static boolean checked;

    public static void addOnce() {
        if (checked) {
            return;
        }

        checked = true;

        try {
            Path marker = FabricLoader.getInstance().getConfigDir().resolve("counds_anchor_optimizer").resolve("xenor-server-added.marker");
            if (Files.exists(marker)) {
                return;
            }

            ServerList servers = new ServerList(MinecraftClient.getInstance());
            servers.loadFile();
            if (!containsXenor(servers)) {
                servers.add(new ServerInfo(FeaturedServerStyle.XENOR_STATIC_NAME, FeaturedServerStyle.XENOR_ADDRESS, ServerInfo.ServerType.OTHER), false);
                servers.saveFile();
            }

            Files.createDirectories(marker.getParent());
            Files.writeString(marker, FeaturedServerStyle.XENOR_ADDRESS);
        } catch (Exception e) {
            // just empty
        }
    }

    private static boolean containsXenor(ServerList servers) {
        for (int i = 0; i < servers.size(); i++) {
            if (FeaturedServerStyle.isXenor(servers.get(i).address)) {
                return true;
            }
        }
        return false;
    }

    private XenorServerAdder() {
    }
}