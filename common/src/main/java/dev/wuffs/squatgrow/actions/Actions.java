package dev.wuffs.squatgrow.actions;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dev.wuffs.squatgrow.actions.integrations.AE2Action;
import dev.wuffs.squatgrow.actions.integrations.MysticalAction;
import dev.wuffs.squatgrow.actions.post.PostAction;
import dev.wuffs.squatgrow.actions.post.PostConsumeXp;
import dev.wuffs.squatgrow.actions.post.PostDamageItem;
import dev.wuffs.squatgrow.actions.special.DirtToGrassAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.function.Supplier;

public enum Actions {
    INSTANCE;

    private static final Logger LOGGER = LoggerFactory.getLogger(Actions.class);

    private final Set<Action> actions = Collections.synchronizedSet(new HashSet<>());
    private final List<PostAction> postActions = Collections.synchronizedList(new ArrayList<>());

    Actions() {
    }

    public static void init() {
        Actions actions = Actions.get();

        actions.register(RandomTickableAction::new);
        actions.register(BoneMealAction::new);

        // Special actions
        actions.register(DirtToGrassAction::new);

        // Register integrations
        actions.register(MysticalAction::new);
        actions.register(AE2Action::new);

        actions.registerPostAction(PostConsumeXp::new);
        actions.registerPostAction(PostDamageItem::new);
    }

    public void register(Action action) {
        this.actions.add(action);
        LOGGER.debug("Registered action: {}", action.getClass().getSimpleName());
    }

    public void registerPostAction(PostAction postAction) {
        this.postActions.add(postAction);
        LOGGER.debug("Registered post action: {}", postAction.getClass().getSimpleName());
    }

    public void register(Supplier<Action> action) {
        this.register(action.get());
    }

    public void registerPostAction(Supplier<PostAction> postAction) {
        this.registerPostAction(postAction.get());
    }

    public static Actions get() {
        return INSTANCE;
    }

    public ImmutableSet<Action> getActions() {
        return ImmutableSet.copyOf(this.actions);
    }

    public ImmutableList<PostAction> getPostActions() {
        return ImmutableList.copyOf(this.postActions);
    }
}
