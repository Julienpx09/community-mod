package de.community.mixin;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Faengt das Paket ab, also getippte UND angeklickte Befehle
@Mixin(ClientCommonPacketListenerImpl.class)
public class ArcadeBlockMixin {
    @Inject(method = "send", at = @At("HEAD"), cancellable = true)
    private void community$blockArcadeAccept(Packet<?> packet, CallbackInfo ci) {
        String command;
        if (packet instanceof ServerboundChatCommandPacket p) {
            command = p.command();
        } else if (packet instanceof ServerboundChatCommandSignedPacket p) {
            command = p.command();
        } else {
            return;
        }

        Minecraft client = Minecraft.getInstance();
        ServerData server = client.getCurrentServer();
        if (server == null || !server.ip.toLowerCase(Locale.ROOT).contains("hugosmp")) {
            return;
        }

        String[] parts = command.trim().toLowerCase(Locale.ROOT).split("\\s+");
        if (parts.length >= 2 && parts[0].equals("arcade") && parts[1].equals("accept")) {
            ci.cancel();
            client.gui.hud.setTimes(10, 40, 10);
            client.gui.hud.setTitle(Component.literal("Einladung blockiert")
                    .withStyle(style -> style.withBold(true)));
        }
    }
}
