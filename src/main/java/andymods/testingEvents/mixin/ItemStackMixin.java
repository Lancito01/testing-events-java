package andymods.testingEvents.mixin;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraft.item.consume.TeleportRandomlyConsumeEffect;

@Mixin(ItemStack.class)
public class ItemStackMixin {
    @Inject(method = "finishUsing", at = @At("HEAD"))
    private void onFinishUsing(World world, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        if (world.isClient()) return;
        if (!(user instanceof PlayerEntity player)) return;

        // ? Current ItemStack
        // ?    Casting is necessary because the current class is ItemStackMixin, and we need a ItemStack instance.
        // ?    The Object class is the common ancestor of all classes in Java, so it's always safe to cast to it first.
        // ?    Basically, we're using Object as a middle-man to ensure the cast works correctly because ItemStackMixin and ItemStack aren't related.
        ItemStack stack = (ItemStack) (Object) this;

        if (stack.contains(DataComponentTypes.FOOD)) {
            player.setHealth(1.0F);

            TeleportRandomlyConsumeEffect effect = new TeleportRandomlyConsumeEffect();
            effect.onConsume(world, null, player);
        }
    }
}
