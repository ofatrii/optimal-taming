package me.oftr.mixin;

import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.animal.parrot.Parrot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Random;

@Mixin(Parrot.class)
public class ParrotInstantTame {
	@Redirect(method = "mobInteract", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"))
    private int ForceTame(RandomSource random, int bound) {
        return 0;
    }
}
