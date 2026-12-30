package pingtags;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;

public class PingTags implements ClientModInitializer {
    private String region = "not set";

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.getConnection() == null) return;
            PlayerInfo info = client.getConnection().getPlayerInfo(client.player.getUUID());
            int ping = info == null ? 0 : info.getLatency();
            client.player.sendOverlayMessage(Component.literal(
                "FPS " + client.getFps() + " | " + ping + "ms | Region " + region));
        });

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) -> dispatcher.register(
            ClientCommands.literal("region")
                .then(ClientCommands.argument("name", StringArgumentType.word())
                    .executes(c -> {
                        region = StringArgumentType.getString(c, "name");
                        return 1;
                    }))));
    }
}
