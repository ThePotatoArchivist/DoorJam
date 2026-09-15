package archives.tater.doorjam.mixin;

import archives.tater.doorjam.DoorJam;

import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;

import org.jspecify.annotations.Nullable;

@Mixin(TrapDoorBlock.class)
public abstract class TrapDoorBlockMixin {

	@ModifyArg(
			method = "toggle",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/TrapDoorBlock;playSound(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Z)V"),
			index = 0
	)
	private @Nullable Player playSoundToClient(@Nullable Player entity, @Local(argsOnly = true) BlockState blockState) {
		return DoorJam.mayJam(blockState) ? null : entity;
	}
}
