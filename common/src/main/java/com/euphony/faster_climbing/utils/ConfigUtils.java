package com.euphony.faster_climbing.utils;

import com.euphony.faster_climbing.FasterClimbing;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ConfigUtils {
    public static <T> Option.Builder<T> getGenericOption(String name) {
        return Option.<T>createBuilder()
                .name(getOptionName(name))
                .description(OptionDescription.createBuilder()
                        .text(getDesc(name))
                        .build()
                );
    }

    public static Component getCategoryName(String category) {
        return Component.translatable(String.format("yacl3.config.%s:config.category.%s", FasterClimbing.MOD_ID, category));
    }

    private static Component getOptionName(String option) {
        return Component.translatable(String.format("yacl3.config.%s:config.%s", FasterClimbing.MOD_ID, option));
    }

    private static Component getDesc(String option) {
        return Component.translatable(String.format("yacl3.config.%s:config.%s.desc", FasterClimbing.MOD_ID, option));
    }

    public static Option<Boolean> buildBooleanOption(
            String name, boolean defaultValue, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        return getBooleanOption(name)
                .binding(defaultValue, getter, setter)
                .controller(TickBoxControllerBuilder::create)
                .build();
    }

    public static Option.Builder<Boolean> getBooleanOption(String name) {
        return Option.<Boolean>createBuilder()
                .name(getOptionName(name))
                .description(OptionDescription.createBuilder()
                        .text(getDesc(name))
                        .build());
    }
}
