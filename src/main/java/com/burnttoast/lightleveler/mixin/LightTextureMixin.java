package com.burnttoast.lightleveler.mixin;

import com.burnttoast.lightleveler.Config;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.dimension.DimensionType;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(net.minecraft.client.renderer.LightTexture.class)
public abstract class LightTextureMixin {

    @Redirect(method = "updateLightTexture", at = @At(value = "NEW", target = "(FFF)Lorg/joml/Vector3f;"))
    private Vector3f replaceVector(float x, float y, float z) {
        if (x == 0.75F && y == 0.75F && z == 0.75F) {
            return new Vector3f(0.0F, 0.0F, 0.0F);
        }
        return new Vector3f(x, y, z);
    }

}
