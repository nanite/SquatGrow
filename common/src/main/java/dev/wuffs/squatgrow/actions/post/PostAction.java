package dev.wuffs.squatgrow.actions.post;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public interface PostAction {
    boolean isDisabled();

    /// Runs before the growth action is performed allowing for pre-checks to be made to ensure
    /// the player is allowed to grow the plant and that the post action can be performed.
    ///
    /// @return true if the growth action is allowed to proceed, false otherwise.
    default boolean growthAllowed(Level level, Player player) {
        return true;
    }

    void onGrowth(Context context);

    record Context(
            Level level,
            Player player,
            ItemStack triggeredGrowthItem
    ) {}
}
