package com.euphony.always_eat.mixin;

import com.euphony.always_eat.AlwaysEatRules;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Consumable.class)
public class ConsumableMixin {
    @Inject(method = "canConsume", at = @At("RETURN"), cancellable = true)
    private void always_eat$allowFullHungerConsume(
        LivingEntity user,
        ItemStack stack,
        CallbackInfoReturnable<Boolean> cir
    ) {
        if (!cir.getReturnValue() && user instanceof Player player && AlwaysEatRules.canAlwaysEat(stack)) {
            cir.setReturnValue(player.canEat(true));
        }
    }
}
