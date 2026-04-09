package com.orca.diamondapple;

import net.fabricmc.api.ModInitializer;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiamondAppleMod implements ModInitializer {
    public static final String MOD_ID = "diamond-apple-test";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final FoodComponent DIAMOND_APPLE_FOOD = new FoodComponent.Builder()
            .nutrition(6)
            .saturationModifier(1.2f)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 200, 1), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 3000, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 2400, 1), 1.0f)
            .alwaysEdible()
            .build();

    public static final Item DIAMOND_APPLE = new Item(new Item.Settings()
            .food(DIAMOND_APPLE_FOOD)
    );

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "diamond_apple"), DIAMOND_APPLE);
        LOGGER.info("Diamond Apple Test mod initialized! Diamond Apple registered.");
    }
}
