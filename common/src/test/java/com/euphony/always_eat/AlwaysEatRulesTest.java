package com.euphony.always_eat;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AlwaysEatRulesTest {
    @Test
    void allowsRegularFoodNotBlacklisted() {
        assertTrue(AlwaysEatRules.shouldAllowAlwaysEat(true, false));
    }

    @Test
    void deniesBlacklistedFood() {
        assertFalse(AlwaysEatRules.shouldAllowAlwaysEat(true, true));
    }

    @Test
    void deniesNonFoodItem() {
        assertFalse(AlwaysEatRules.shouldAllowAlwaysEat(false, false));
        assertFalse(AlwaysEatRules.shouldAllowAlwaysEat(false, true));
    }
}
