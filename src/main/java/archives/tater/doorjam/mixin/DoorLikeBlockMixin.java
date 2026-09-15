package archives.tater.doorjam.mixin;

import archives.tater.doorjam.DoorJam;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.phys.BlockHitResult;

@Mixin({
		DoorBlock.class,
		TrapDoorBlock.class,
})
public abstract class DoorLikeBlockMixin {

	@Shadow(remap = false) @Final private BlockSetType type;

	@WrapMethod(method = "useWithoutItem")
	private InteractionResult doorOverride(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult, Operation<InteractionResult> original){
		var result = DoorJam.tryOpenDoor(level, player, pos, state, this.type);
		if (result != null) return result;

		var originalResult = original.call(state, level, pos, player, hitResult);
		return originalResult == InteractionResult.SUCCESS && DoorJam.mayJam(state) ? InteractionResult.SUCCESS_SERVER : originalResult;
	}
}
