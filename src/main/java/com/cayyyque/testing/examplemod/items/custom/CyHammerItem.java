package com.cayyyque.testing.examplemod.items.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Map;

public class CyHammerItem extends Item {
    private static Map<Block, Block> changeableBlocks = Map.of(
            Blocks.COBBLESTONE, Blocks.GRAVEL,
            Blocks.GRAVEL, Blocks.SAND,
            Blocks.SAND, Blocks.DIRT
    );
    //Quando clicar com o botão direito vai alterar o tipo do bloco clicado
    //Quando clicado com o botao esquerdo vai quebrar uma area 3x3x1

    //Precisa desse construtor para herdar a classe item corretamente
    public CyHammerItem(Properties pProperties){
        super(pProperties);
    }

    //useOn é um metodo que permite especificar uma ação a ser realizada com o botão direito
    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        //Pegando o mundo do minecraft
        Level level = pContext.getLevel();
        //Pegando o bloco desse mundo em que foi clicado com o botao direito
        Block clickedBlock = level.getBlockState(pContext.getClickedPos()).getBlock();

        if (!level.isClientSide()){
            if (changeableBlocks.containsKey(clickedBlock)){
                level.setBlockAndUpdate(pContext.getClickedPos(), changeableBlocks.get(clickedBlock).defaultBlockState());

                pContext.getItemInHand().hurtAndBreak(
                        1,
                        ((ServerLevel) level),
                        ((ServerPlayer) pContext.getPlayer()),
                        item -> pContext.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND)
                );
            }
        }

        //roda animação
        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean mineBlock(ItemStack pStack, Level pLevel, BlockState pState, BlockPos pPos, LivingEntity pMiningEntity) {
        if (!pLevel.isClientSide() && pMiningEntity instanceof Player){
            pStack.hurtAndBreak(1, ((ServerLevel) pLevel), ((ServerPlayer) pMiningEntity), item -> pMiningEntity.onEquippedItemBroken(item, EquipmentSlot.MAINHAND));

        }

        return super.mineBlock(pStack, pLevel, pState, pPos, pMiningEntity);
    }
}
