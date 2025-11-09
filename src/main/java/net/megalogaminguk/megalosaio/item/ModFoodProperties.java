package net.megalogaminguk.megalosaio.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoodProperties {

    //Crop

    public static final FoodProperties BHUTJOLOKIACHILLI_CHILLI = new FoodProperties.Builder().nutrition(2)
            .saturationModifier(0.15f).build();
    //Bush
    public static final FoodProperties GOOSEBERRY_BERRY = new FoodProperties.Builder().nutrition(2)
            .saturationModifier(0.15f).build();

    //Effects
}
