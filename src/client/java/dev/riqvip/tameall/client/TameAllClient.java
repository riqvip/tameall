package dev.riqvip.tameall.client;

import dev.riqvip.tameall.TameAll;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

/** Client entrypoint for packet receivers and client-only rendering hooks. */
public final class TameAllClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // The Fabric menu API sends the extended opening payload and invokes the screen itself.
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
                TameAll.COMPANION_MENU, CompanionInventoryScreen::new);
        CompanionClientNetworking.register();
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            CompanionClientRoster.clear();
            CompanionClientState.clear();
        });
    }
}
