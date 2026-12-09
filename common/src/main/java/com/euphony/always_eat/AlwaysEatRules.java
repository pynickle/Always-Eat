package com.euphony.always_eat;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;

public final class AlwaysEatRules {
    private AlwaysEatRules() {
    }

    public static boolean canAlwaysEat(ItemStack stack) {
        return shouldAllowAlwaysEat(
            !stack.isEmpty() && stack.has(DataComponents.FOOD),
            stack.is(AlwaysEat.BLACKLIST)
        );
    }

    public static boolean shouldAllowAlwaysEat(boolean hasFoodComponent, boolean isBlacklisted) {
        return hasFoodComponent && !isBlacklisted;
    }
}
