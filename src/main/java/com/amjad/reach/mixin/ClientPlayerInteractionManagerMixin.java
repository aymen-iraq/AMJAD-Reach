package com.amjad.reach.mixin;

import com.amjad.reach.AmjadReachClient;
import com.amjad.reach.ReachConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
    @Inject(method = "getReachDistance", at = @At("RETURN"), cancellable = true, require = 0)
    private void amjadReach$singleplayerDistance(CallbackInfoReturnable<Float> cir) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (AmjadReachClient.isAllowed(client)) cir.setReturnValue(ReachConfig.getReach());
    }
}
