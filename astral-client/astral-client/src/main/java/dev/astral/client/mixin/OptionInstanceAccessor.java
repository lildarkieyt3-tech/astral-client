package dev.astral.client.mixin;

import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Writes an option value without the slider range validation, so gamma and
 * FOV can go outside their normal ranges (fullbright and zoom).
 */
@Mixin(OptionInstance.class)
public interface OptionInstanceAccessor<T> {
    @Mutable
    @Accessor("value")
    void astral$setRawValue(T value);
}
