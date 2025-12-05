package andymods.testingEvents.mixin;

import net.minecraft.entity.mob.CreeperEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(CreeperEntity.class)
public class CreeperEntityMixin {
    /**
     * @author andy
     * @reason Prevent creepers from spawning an effect cloud when they explode
     */
    @Overwrite
    public void spawnEffectsCloud() {
    }
}
