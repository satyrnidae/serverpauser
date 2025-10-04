package net.smileycorp.serverpauser.mixin;

import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.progress.ChunkProgressListener;
import net.minecraft.world.level.CustomSpawner;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.ServerLevelData;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Contract;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.concurrent.Executor;

@OnlyIn(Dist.DEDICATED_SERVER)
@Mixin(ServerLevel.class)
public abstract class MixinWorldServer extends Level {

	@Contract("_,_,_,_,_,_,_,_,_,_,_ -> fail")
	protected MixinWorldServer(MinecraftServer minecraftServer, Executor executor, LevelStorageSource.LevelStorageAccess arg, ServerLevelData arg2, ResourceKey<Level> arg3, LevelStem arg4, ChunkProgressListener arg5, boolean bl, long l, List<CustomSpawner> list, boolean bl2) {
		super(arg2, arg3, arg4.typeHolder(), minecraftServer::getProfiler, false, bl, l, minecraftServer.getMaxChainedNeighborUpdates());
		throw new AssertionError("Cannot instantiate mixin classes.");
	}

	@Inject(at=@At("HEAD"), method = "tick(Ljava/util/function/BooleanSupplier;)V", cancellable = true)
	public void tick(CallbackInfo callback) {
		if (this.players().isEmpty()) callback.cancel();
	}

}
