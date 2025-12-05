package andymods.testingEvents.mixin;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.mob.SlimeEntity;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.entity.mob.SlimeEntity$SlimeMoveControl")
public abstract class SlimeMoveControlMixin extends MoveControl {
    @Shadow
    private boolean jumpOften;
    @Shadow
    private int ticksUntilJump;

    public SlimeMoveControlMixin(MobEntity entity) {
        super(entity);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTickInject(CallbackInfo ci) {
        if (this.state == State.MOVE_TO) {
            if (this.entity.isOnGround()) {
                if (this.jumpOften) {
                    this.ticksUntilJump = 0;
                }
            }
        }
    }
}
