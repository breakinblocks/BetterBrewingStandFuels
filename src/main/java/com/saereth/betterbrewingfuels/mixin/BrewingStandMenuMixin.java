package com.saereth.betterbrewingfuels.mixin;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Targets the FuelSlot inner class of BrewingStandMenu.
 * The static method mayPlaceItem controls what the UI accepts as valid brewing fuel.
 */
@Mixin(targets = "net.minecraft.world.inventory.BrewingStandMenu$FuelSlot")
public abstract class BrewingStandMenuMixin {

    private static final TagKey<Item> BREWING_FUEL_TAG =
            TagKey.create(Registries.ITEM, new ResourceLocation("minecraft", "brewing_stand_fuel"));

    /**
     * Allow tagged items to be recognized as valid brewing fuel in the menu/UI.
     * m_39112_ = mayPlaceItem (static fuel validation in FuelSlot)
     */
    @Inject(method = "m_39112_", at = @At("HEAD"), cancellable = true)
    private static void betterbrewingfuels$mayPlaceItem(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.is(BREWING_FUEL_TAG)) {
            cir.setReturnValue(true);
        }
    }
}
