package andymods.testingEvents.mixin;

import net.minecraft.entity.mob.EndermanEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(EndermanEntity.class)
public class EndermanEntityMixin {
    /**
     * @author andy
     * @reason Make endermen immune to water damage
     */
    @Overwrite
    public boolean hurtByWater() {
        return false;
    }
}
