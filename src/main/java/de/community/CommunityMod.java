package de.community;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class CommunityMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientSendMessageEvents.ALLOW_COMMAND.register(command -> {
            // "command" kommt ohne den Schrägstrich an
            if (!command.trim().equalsIgnoreCase("community")) {
                return true; // alle anderen Befehle normal senden
            }

            Minecraft client = Minecraft.getInstance();
            client.gui.hud.setTimes(10, 60, 10); // Einblenden, Anzeigen, Ausblenden (Ticks)
            client.gui.hud.setTitle(Component.literal("Du bist ein Wichser")
                    .withStyle(style -> style.withBold(true)));

            return false; // nichts wird an den Server geschickt
        });
    }
}
