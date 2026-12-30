package pingtags.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerMixin {
    @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
    private void addPing(CallbackInfoReturnable<Component> cir) {
        Player player = (Player) (Object) this;
        Minecraft client = Minecraft.getInstance();
        if (!player.level().isClientSide() || client.getConnection() == null) return;
        PlayerInfo info = client.getConnection().getPlayerInfo(player.getUUID());
        if (info == null) return;
        cir.setReturnValue(cir.getReturnValue().copy().append(" " + info.getLatency() + "ms"));
    }
}
