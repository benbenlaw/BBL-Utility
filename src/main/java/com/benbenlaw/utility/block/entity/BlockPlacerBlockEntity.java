package com.benbenlaw.utility.block.entity;

import net.minecraft.world.phys.Vec3;
import net.minecraft.network.RegistryFriendlyByteBuf;
import com.benbenlaw.core.block.entity.SyncableBlockEntity;
import com.benbenlaw.core.block.entity.handler.item.SyncableItemHandler;
import com.benbenlaw.core.util.FakePlayerUtil;
import com.benbenlaw.utility.block.UtilityBlockEntities;
import com.benbenlaw.utility.block.custom.BlockPlacerBlock;
import com.benbenlaw.utility.screen.placer.BlockPlacerMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

public class BlockPlacerBlockEntity extends SyncableBlockEntity implements MenuProvider {

    private final ContainerData data;
    private int maxProgress = 20;
    private int progress = 0;
    private FakePlayer fakePlayer;
    private final SyncableItemHandler inventory = new SyncableItemHandler(this, 1,
            (_, _) -> true, _ -> false);

    public static final int INPUT_SLOT = 0;

    public BlockPlacerBlockEntity(BlockPos pos, BlockState state) {
        super(UtilityBlockEntities.BLOCK_PLACER_BLOCK_ENTITY.get(), pos, state);
        this.data = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> BlockPlacerBlockEntity.this.progress;
                    case 1 -> BlockPlacerBlockEntity.this.maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> BlockPlacerBlockEntity.this.progress = value;
                    case 1 -> BlockPlacerBlockEntity.this.maxProgress = value;
                }
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    public void tick() {
        assert level != null;
        if (!level.isClientSide()) {

            if (!level.getBlockState(worldPosition).getValue(BlockPlacerBlock.RUNNING)) return;

            if (inventory.getResource(INPUT_SLOT).toStack().getItem() instanceof BlockItem blockItem) {

                // cache, so it's not creating one every tick
                if (fakePlayer == null) {
                    fakePlayer = FakePlayerUtil.createFakePlayer((ServerLevel) level, "fakeBlockPlacer");
                }

                Direction facing = getBlockState().getValue(BlockPlacerBlock.FACING);
                fakePlayer.snapTo(Vec3.atCenterOf(worldPosition), facing.toYRot(), facing.getStepY() * -90f);

                BlockHitResult rayTrace = new BlockHitResult(Vec3.atCenterOf(worldPosition), facing, worldPosition, false);
                BlockPlaceContext blockPlaceContext = new BlockPlaceContext(level, fakePlayer, InteractionHand.MAIN_HAND, inventory.getResource(INPUT_SLOT).toStack(), rayTrace);

                if (blockPlaceContext.canPlace()) {
                    progress++;
                    if (progress >= maxProgress) {
                        if (blockItem.place(blockPlaceContext).consumesAction()) {
                            inventory.runInternal(() -> {
                                try (Transaction tx = Transaction.openRoot()) {
                                    inventory.extract(INPUT_SLOT, inventory.getResource(INPUT_SLOT), 1, tx);
                                    tx.commit();
                                }
                            });
                        }
                        progress = 0;
                        sync();
                    }
                }
            } else {
                progress = 0;
                sync();
            }
        }
    }

    public ItemStacksResourceHandler getItemHandler() {
        return inventory;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int container, @NonNull Inventory inventory, @NonNull Player player) {
        return new BlockPlacerMenu(container, inventory, this.worldPosition, data);
    }

    @Override
    public @NotNull Component getDisplayName() {
        return Component.translatable("block.utility.block_placer");
    }

    @Override
    protected void saveAdditional(@NotNull ValueOutput output) {

        inventory.serialize(output.child("inventory"));
        output.putInt("maxProgress", maxProgress);
        output.putInt("progress", progress);

        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(@NotNull ValueInput input) {

        inventory.deserialize(input.childOrEmpty("inventory"));
        maxProgress = input.getIntOr("maxProgress", 20);
        progress = input.getIntOr("progress", 0);

        super.loadAdditional(input);
    }

    @Override
    public void preRemoveSideEffects(@NotNull BlockPos pos, @NotNull BlockState state) {
        dropInventoryContents(inventory);
    }

    @Override
    public void writeClientSideData(@NotNull AbstractContainerMenu menu, @NotNull RegistryFriendlyByteBuf buffer) {
        buffer.writeBlockPos(worldPosition);
    }
}
