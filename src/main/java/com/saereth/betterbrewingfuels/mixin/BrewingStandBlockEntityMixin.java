package com.saereth.betterbrewingfuels.mixin;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BrewingStandBlockEntity.class)
public abstract class BrewingStandBlockEntityMixin {

    private static final TagKey<Item> BREWING_FUEL_TAG =
            TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("minecraft", "brewing_stand_fuel"));

    /**
     * Allow items tagged with minecraft:brewing_stand_fuel to be placed in the fuel slot (slot 4).
     */
    @Inject(method = "canPlaceItem", at = @At("HEAD"), cancellable = true)
    private void betterbrewingfuels$canPlaceItem(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (slot == 4 && stack.is(BREWING_FUEL_TAG)) {
            cir.setReturnValue(true);
        }
    }

    /**
     * Redirect the blaze powder check in serverTick to also accept tagged items as fuel.
     */
    @Redirect(
            method = "serverTick",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z")
    )
    private static boolean betterbrewingfuels$isValidFuel(ItemStack stack, Item item) {
        return stack.is(item) || stack.is(BREWING_FUEL_TAG);
    }
}
