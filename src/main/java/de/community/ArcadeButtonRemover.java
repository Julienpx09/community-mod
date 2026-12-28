package de.community;

import java.util.Locale;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

public class ArcadeButtonRemover implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientReceiveMessageEvents.MODIFY_GAME.register((message, overlay) -> {
            ServerData server = Minecraft.getInstance().getCurrentServer();
            if (server == null || !server.ip.toLowerCase(Locale.ROOT).contains("hugosmp")) {
                return message;
            }
            return clean(message);
        });
    }

    // Baut die Nachricht neu auf und entfernt den Klick auf "arcade accept"
    private static MutableComponent clean(Component part) {
        Style style = part.getStyle();
        ClickEvent click = style.getClickEvent();
        String command = null;
        if (click instanceof ClickEvent.RunCommand run) {
            command = run.command();
        } else if (click instanceof ClickEvent.SuggestCommand suggest) {
            command = suggest.command();
        }
        if (command != null && command.toLowerCase(Locale.ROOT).replaceFirst("^/", "").startsWith("arcade accept")) {
            style = style.withClickEvent((ClickEvent) null).withStrikethrough(true);
        }

        MutableComponent copy = MutableComponent.create(part.getContents()).setStyle(style);
        for (Component child : part.getSiblings()) {
            copy.append(clean(child));
        }
        return copy;
    }
}
