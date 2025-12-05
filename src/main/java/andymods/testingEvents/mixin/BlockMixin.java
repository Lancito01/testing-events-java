package andymods.testingEvents.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.mob.EndermiteEntity;
import net.minecraft.entity.mob.SilverfishEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;

@Mixin(Block.class)
public class BlockMixin {
    @Inject(method = "onBreak", at = @At("TAIL"))
    private void onBreakInject(World world, BlockPos pos, BlockState state, PlayerEntity player, CallbackInfoReturnable<BlockState> cir) {
        int randomNum = (int) (Math.random() * 1000);
        if (randomNum == 23) {
            SilverfishEntity silverfish = new SilverfishEntity(EntityType.SILVERFISH, world);
            silverfish.refreshPositionAndAngles(pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, 0.0F, 0.0F);

            EndermiteEntity endermite = new EndermiteEntity(EntityType.ENDERMITE, world);
            endermite.refreshPositionAndAngles(pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, 0.0F, 0.0F);

            world.spawnEntity(silverfish);
            world.spawnEntity(endermite);
        }

        int randomNum2 = (int) (Math.random() * 10000);
        if (randomNum2 == 1488) {
            WitherEntity wither = new WitherEntity(EntityType.WITHER, world);
            Objects.requireNonNull(wither.getAttributeInstance(EntityAttributes.FLYING_SPEED)).setBaseValue(3.0);

            wither.refreshPositionAndAngles(pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F, 0.0F, 0.0F);
            world.spawnEntity(wither);
        }
    }
}
