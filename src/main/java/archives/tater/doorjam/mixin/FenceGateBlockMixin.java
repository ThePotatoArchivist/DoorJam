package archives.tater.doorjam.mixin;

import archives.tater.doorjam.DoorJam;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.BlockHitResult;

import org.jspecify.annotations.Nullable;

@Mixin(FenceGateBlock.class)
public class FenceGateBlockMixin {

    @Shadow
    @Final
    private WoodType type;

    @WrapMethod(method = "useWithoutItem")
    private InteractionResult doorOverride(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult, Operation<InteractionResult> original){
        var result = DoorJam.tryOpenDoor(level, player, pos, state, this.type.setType());
        if (result != null) return result;

        var originalResult = original.call(state, level, pos, player, hitResult);
        return originalResult == InteractionResult.SUCCESS && DoorJam.mayJam(state) ? InteractionResult.SUCCESS_SERVER : originalResult;
    }

    @ModifyArg(
            method = "useWithoutItem",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"),
            index = 0
    )
    private @Nullable Entity playSoundToClient(@Nullable Entity source, @Local(argsOnly = true, name = "state") BlockState state) {
        return DoorJam.mayJam(state) ? null : source;
    }
}
