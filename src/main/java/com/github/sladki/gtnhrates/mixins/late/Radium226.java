package com.github.sladki.gtnhrates.mixins.late;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

import com.github.sladki.gtnhrates.ModConfig;
import com.github.sladki.gtnhrates.Utils;

import gtPlusPlus.core.item.ModItems;

@Mixin(value = ModItems.class, remap = false)
public class Radium226 {

    // gt++ got folded into the gregtech jar and the radium decay constant moved out of
    // ModItems.init() into its own generator method. targeting init() now finds nothing
    // and takes the whole preInit down, so we point at the method that actually holds 90000.
    @ModifyConstant(method = "runCustomDustGenerator", constant = @Constant(intValue = 90000), remap = false)
    private static int modifyRadium226DecayTime(int original) {
        return Utils.applyRate(original, ModConfig.Rates.gtPlusPlusRadium226DecayRate);
    }
}
