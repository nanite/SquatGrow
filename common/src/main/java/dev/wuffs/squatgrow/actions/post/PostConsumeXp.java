package dev.wuffs.squatgrow.actions.post;

import dev.wuffs.squatgrow.config.SquatGrowConfig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class PostConsumeXp implements PostAction {
    @Override
    public boolean isDisabled() {
        return SquatGrowConfig.xpCost.get() <= 0;
    }

    // This won't be called if the xpCost is 0 so we don't need to check for that here
    @Override
    public boolean growthAllowed(Level level, Player player) {
        // Xp cost is measured in points, not levels
        var xpCost = SquatGrowConfig.xpCost.get();
        return player.experienceLevel > 0 || player.totalExperience >= xpCost;
    }

    @Override
    public void onGrowth(Context context) {
        var player = context.player();
        var xpCost = SquatGrowConfig.xpCost.get();

        // Take XP from the player
        player.giveExperiencePoints(-xpCost);
    }
}
