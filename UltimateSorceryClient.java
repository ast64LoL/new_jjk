package com.ultimatesorcery.jjk.client;

import com.ultimatesorcery.jjk.UltimateSorcery;
import com.ultimatesorcery.jjk.network.AbilityNetworking;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class UltimateSorceryClient implements ClientModInitializer {
    public static KeyBinding OPEN_WHEEL;
    @Override public void onInitializeClient() {
        OPEN_WHEEL = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.ultimate_sorcery.wheel", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_V, "category.ultimate_sorcery"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_WHEEL.wasPressed()) { if(client.player!=null) client.setScreen(new TechniqueWheelScreen()); }
        });
    }
    public static void cast(int id) {
        if(MinecraftClient.getInstance().getNetworkHandler()!=null) { var b=PacketByteBufs.create(); b.writeVarInt(id); ClientPlayNetworking.send(AbilityNetworking.CAST,b); }
    }
}
