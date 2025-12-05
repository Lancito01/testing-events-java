package andymods.testingEvents.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(SlimeEntity.class)
public class SlimeEntityMixin {
    @Inject(method = "jump", at = @At("TAIL"))
    private void afterJump(CallbackInfo ci) {
        var slime = (SlimeEntity) (Object) this;
        LivingEntity targetEntity = slime.getTarget();

        var slimeEntity = slime.getEntity();
        assert slimeEntity != null;

        if (targetEntity == null) {
            slime.setSize(slime.getSize(), false);
        }

        if (!(targetEntity instanceof ServerPlayerEntity)) return;

        var slimeVelocity = slime.getVelocity();
        slime.setVelocity(slimeVelocity.x, 0.4, slimeVelocity.z);

        Objects.requireNonNull(slimeEntity.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED)).setBaseValue(2);
    }
}
