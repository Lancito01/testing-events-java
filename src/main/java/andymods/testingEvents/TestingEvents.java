package andymods.testingEvents;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.text.Text;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static net.minecraft.server.command.CommandManager.literal;

public class TestingEvents implements ModInitializer {
    public static MinecraftServer server;
    private static final Logger logger = LogManager.getLogger();

    public void printToChatAsServer(String message) {
        server.getPlayerManager().broadcast(Text.of(message), false);
    }

    @Override
    public void onInitialize() {
        logger.info("Mod initializing...");

        ServerLifecycleEvents.SERVER_STARTED.register((s) -> server = s);

        // * Modify mob equipment and attributes on spawn
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {

            if (entity instanceof ZombieEntity zombie) {
                // * Random status effect when damaging the player
                // * Logic done in MobEntityMixin.class

                if (zombie.isBaby()) {
                    zombie.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, Integer.MAX_VALUE, 5, false, false));
                }
                return;
            }

            if (entity instanceof AbstractSkeletonEntity skeleton) {
                // * Punch 10 bow
                ItemStack bow = new ItemStack(Items.BOW);
                RegistryEntry<Enchantment> punchEnchantmentEntry = world.getRegistryManager().getEntryOrThrow(Enchantments.PUNCH);
                bow.addEnchantment(punchEnchantmentEntry, 10);
                skeleton.equipStack(EquipmentSlot.MAINHAND, bow);
                return;
            }

            if (entity instanceof SpiderEntity spider) {
                // * Speed 5
                spider.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, Integer.MAX_VALUE, 5, false, false));
                return;
            }

            if (entity instanceof CreeperEntity creeper) {
                // * Invisibility
                creeper.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, Integer.MAX_VALUE, 1, false, false));
                return;
            }

            if (entity instanceof EndermanEntity enderman) {
                enderman.setPathfindingPenalty(PathNodeType.WATER, 0.0F);
                enderman.addStatusEffect(new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, Integer.MAX_VALUE, 200, false, false));
            }
        });

        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) -> dispatcher.register(literal("horseonfire")
                        .requires(src -> src.hasPermissionLevel(4))
                        .executes(ctx -> {
                                    String nbt = "{Tame:1b, Fire: 32600, CustomName: \"Horse On Fire\", Invulnerable:1b, Variant: 258}";
                                    String cmd = "summon minecraft:horse ~ ~ ~ " + nbt;

                                    var src = ctx.getSource();

                                    server.getCommandManager().parseAndExecute(src, cmd);

                                    return 1;
                                }
                        )
                )
        );
    }
}
