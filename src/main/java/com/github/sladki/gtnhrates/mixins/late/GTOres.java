package com.github.sladki.gtnhrates.mixins.late;

import java.util.ArrayList;
import java.util.Random;

import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.github.sladki.gtnhrates.ModConfig;
import com.github.sladki.gtnhrates.Utils;

import gregtech.api.enums.Materials;
import gregtech.common.ores.BWOreAdapter;
import gregtech.common.ores.GTOreAdapter;
import gregtech.common.ores.OreInfo;

// gt 2.9 replaced BlockOresAbstract drops with the IOreAdapter system, and both player
// mining and the miners now funnel through getOreDrops. hooking the adapters keeps the
// old behaviour and picks up machines for free. silktouch is a parameter here, so the
// old TileEntityOresAccessor shouldSilkTouch sniffing is gone.
@Mixin(value = GTOreAdapter.class, remap = false)
public abstract class GTOres {

    @Inject(method = "getOreDrops", at = @At("RETURN"), cancellable = true)
    private void gtnhrates$multiplyOreDrops(Random random, OreInfo<?> info, boolean silktouch, int fortune,
        CallbackInfoReturnable<ArrayList<ItemStack>> cir) {
        if (silktouch) {
            return;
        }

        float mult = info.material == Materials.Coal ? ModConfig.Rates.gtCoalOreDrops : ModConfig.Rates.gtOresDrops;
        cir.setReturnValue(Utils.multiplyItemStacksSize(cir.getReturnValue(), mult));
    }

    @Mixin(value = BWOreAdapter.class, remap = false)
    public abstract static class Bartworks {

        @Inject(method = "getOreDrops", at = @At("RETURN"), cancellable = true)
        private void gtnhrates$multiplyOreDrops(Random random, OreInfo<?> info, boolean silktouch, int fortune,
            CallbackInfoReturnable<ArrayList<ItemStack>> cir) {
            if (silktouch) {
                return;
            }

            cir.setReturnValue(Utils.multiplyItemStacksSize(cir.getReturnValue(), ModConfig.Rates.gtOresDrops));
        }
    }
}
