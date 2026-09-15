package archives.tater.doorjam.mixin;

import archives.tater.doorjam.DoorJam;

import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;

import org.jspecify.annotations.Nullable;

@Mixin(DoorBlock.class)
public class DoorBlockMixin {
    @ModifyArg(
            method = "useWithoutItem",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/DoorBlock;playSound(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Z)V"),
            index = 0
    )
    private @Nullable Entity playSoundToClient(@Nullable Entity entity, @Local(argsOnly = true, name = "state") BlockState state) {
        return DoorJam.mayJam(state) ? null : entity;
    }
}
