package com.dragonsouls.entity;

import com.dragonsouls.registry.DSItems;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class GoldenDragonSpiritEntity extends PathfinderMob {
    public GoldenDragonSpiritEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setNoAi(true);
        this.setNoGravity(true);
        this.setInvulnerable(true);
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 1.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    protected void registerGoals() {
        // The spirit is stationary and cannot attack.
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            this.setDeltaMovement(0.0D, Math.sin(this.tickCount * 0.08D) * 0.012D, 0.0D);
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!held.is(DSItems.SOUL_EXTRACTOR.get())) {
            return InteractionResult.PASS;
        }

        if (!this.level().isClientSide) {
            ItemStack soul = new ItemStack(DSItems.GOLDEN_DRAGON_SOUL.get());
            if (!player.getInventory().add(soul)) {
                player.drop(soul, false);
            }
            this.discard();
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }
}
