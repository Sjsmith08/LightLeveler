package com.burnttoast.lightleveler.mixin;

import com.burnttoast.lightleveler.Config;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.util.CubicSampler;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(ClientLevel.class)
public class ClientLevelMixin {

    @Inject(method = "getSkyColor", at = @At("HEAD"), cancellable = true)
    public void modifiedSkyColor(Vec3 pos, float partialTick, CallbackInfoReturnable<Vec3> cir) {
        ClientLevel level = (ClientLevel)(Object)this;
        float f = level.getTimeOfDay(partialTick);
        Vec3 vec3 = pos.subtract((double)2.0F, (double)2.0F, (double)2.0F).scale((double)0.25F);
        BiomeManager biomemanager = level.getBiomeManager();
        Vec3 vec31 = CubicSampler.gaussianSampleVec3(vec3, (p_194161_, p_194162_, p_194163_) -> Vec3.fromRGB24(((Biome)biomemanager.getNoiseBiomeAtQuart(p_194161_, p_194162_, p_194163_).value()).getSkyColor()));
        float f1 = Mth.cos(f * ((float)Math.PI * 2F)) * 2.0F + 0.5F;
        f1 = Mth.clamp(f1, 0.0F, 1.0F);
        float f2 = (float)vec31.x * f1;
        float f3 = (float)vec31.y * f1;
        float f4 = (float)vec31.z * f1;
        float f5 = level.getRainLevel(partialTick);
        if (f5 > 0.0F) {
            float f6 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.6F;
            float f7 = 1.0F - f5 * 0.75F;
            f2 = f2 * f7 + f6 * (1.0F - f7);
            f3 = f3 * f7 + f6 * (1.0F - f7);
            f4 = f4 * f7 + f6 * (1.0F - f7);
        }

        float f9 = level.getThunderLevel(partialTick);
        if (f9 > 0.0F) {
            float f10 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.2F;
            float f8 = 1.0F - f9 * 0.75F;
            f2 = f2 * f8 + f10 * (1.0F - f8);
            f3 = f3 * f8 + f10 * (1.0F - f8);
            f4 = f4 * f8 + f10 * (1.0F - f8);
        }

        int i = level.getSkyFlashTime();
        if (i > 0) {
            float f11 = (float)i - partialTick;
            if (f11 > 1.0F) {
                f11 = 1.0F;
            }

            f11 *= 0.45F;
            f2 = f2 * (1.0F - f11) + 0.8F * f11;
            f3 = f3 * (1.0F - f11) + 0.8F * f11;
            f4 = f4 * (1.0F - f11) + 1.0F * f11;
        }
        cir.setReturnValue(new Vec3((double)f2, (double)f3, (double)f4).scale(Config.SKY_LIGHT_MODIFIER.getAsDouble()));
    }


    @Inject(method = "getSkyDarken", at = @At("HEAD"), cancellable = true)
    public void modifiedSkyDarken(float partialTick, CallbackInfoReturnable<Float> cir)
    {
        ClientLevel level = (ClientLevel)(Object)this;
        float f = level.getTimeOfDay(partialTick);
        float f1 = 1.0F - (Mth.cos(f * (float) (Math.PI * 2)) * 2.0F + 0.2F);
        f1 = Mth.clamp(f1, 0.0F, 1.0F);
        f1 = 1.0F - f1;
        f1 *= 1.0F - level.getRainLevel(partialTick) * 5.0F / 16.0F;
        f1 *= 1.0F - level.getThunderLevel(partialTick) * 5.0F / 16.0F;
       cir.setReturnValue(Math.clamp((float) (f1 * 0.8F + 0.2F + (Config.BLOCK_LIGHT_MODIFIER.get()/100.0)),0,100));
    }
}
