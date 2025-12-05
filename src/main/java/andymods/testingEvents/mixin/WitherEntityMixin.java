package andymods.testingEvents.mixin;

import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WitherEntity.class)
public class WitherEntityMixin {
    @Shadow
    @Final
    private int[] skullCooldowns;

    @Inject(method = "mobTick", at = @At("TAIL"))
    private void afterMobTick(ServerWorld world, CallbackInfo ci) {
        this.skullCooldowns[0] = 0;
        this.skullCooldowns[1] = 0;
    }
}
