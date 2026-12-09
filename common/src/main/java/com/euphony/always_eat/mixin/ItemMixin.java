package com.euphony.always_eat.mixin;

import com.euphony.always_eat.AlwaysEatRules;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemMixin {
    @Inject(method = "use", at = @At("RETURN"), cancellable = true)
    private void always_eat$allowFullHungerUse(
        Level level,
        Player player,
        InteractionHand hand,
        CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir
    ) {
        InteractionResultHolder<ItemStack> result = cir.getReturnValue();
        if (result.getResult() == InteractionResult.FAIL) {
            ItemStack stack = player.getItemInHand(hand);
            if (AlwaysEatRules.canAlwaysEat(stack) && player.canEat(true)) {
                player.startUsingItem(hand);
                cir.setReturnValue(InteractionResultHolder.consume(stack));
            }
        }
    }
}
