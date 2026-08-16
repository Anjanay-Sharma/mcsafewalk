package me.example.safewalk;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public class SafeWalkMod implements ClientModInitializer {

    private static boolean enabled = false;
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {

        toggleKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.safewalk.toggle",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_V,
                        "category.safewalk"
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (toggleKey.wasPressed()) {
                enabled = !enabled;

                if (client.player != null) {
                    client.player.sendMessage(
                            Text.literal("SafeWalk: " + (enabled ? "ON" : "OFF")),
                            true
                    );
                }
            }

            if (!enabled) return;

            PlayerEntity player = client.player;

            if (player == null) return;
            if (player.isSneaking()) return;

            double motionX = player.getVelocity().x;
            double motionZ = player.getVelocity().z;

            if (motionX == 0 && motionZ == 0) return;

            double futureX = player.getX() + motionX * 0.3;
            double futureZ = player.getZ() + motionZ * 0.3;

            BlockPos belowPos = BlockPos.ofFloored(
                    futureX,
                    player.getY() - 1.0,
                    futureZ
            );

            if (client.world != null) {
                int chunkX = belowPos.getX() >> 4;
                int chunkZ = belowPos.getZ() >> 4;
                
                if (client.world.isChunkLoaded(chunkX, chunkZ) &&
                        client.world.getBlockState(belowPos).isAir()) {
                    player.setVelocity(0, player.getVelocity().y, 0);
                }
            }
        });
    }
}
