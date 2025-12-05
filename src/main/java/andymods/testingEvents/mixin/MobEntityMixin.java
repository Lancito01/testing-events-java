package andymods.testingEvents.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Mixin(MobEntity.class)
public class MobEntityMixin {
    @Inject(method = "tryAttack", at = @At("TAIL"))
    private void onTryAttack(ServerWorld world, Entity target, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof DrownedEntity) {
            if (!(target instanceof ServerPlayerEntity player)) return;

            player.setAir(0);
        }

        if ((Object) this instanceof ZombieEntity) {
            if (!(target instanceof ServerPlayerEntity player)) return;

            List<RegistryEntry<StatusEffect>> allEntries = new ArrayList<>(); // empty list
            Registries.STATUS_EFFECT.streamEntries().forEach(allEntries::add); // method reference to add each entry to the list

            RegistryEntry<StatusEffect> randomEffectEntry = allEntries.get(new Random().nextInt(allEntries.size()));

            player.addStatusEffect(new StatusEffectInstance(randomEffectEntry, 20 * 30, 0, false, false));
        }
    }
}
