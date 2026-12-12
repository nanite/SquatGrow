package dev.wuffs.squatgrow.actions.post;

import dev.wuffs.squatgrow.config.SquatGrowConfig;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;

public class PostDamageItem implements PostAction {
    @Override
    public boolean isDisabled() {
        return SquatGrowConfig.durabilityCost.get() <= 0;
    }

    @Override
    public void onGrowth(Context context) {
        var level = context.level();
        var itemToDamage = context.triggeredGrowthItem();
        var player  = context.player();

        if (itemToDamage == null) {
            return;
        }

        var chance = SquatGrowConfig.durabilityChance.get();
        var random = level.getRandom();
        if (chance < random.nextDouble()) {
            return;
        }

        itemToDamage.hurtAndBreak(SquatGrowConfig.durabilityCost.get(), player, player.getUsedItemHand() == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
    }
}
