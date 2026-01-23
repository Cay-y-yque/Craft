package com.cayyyque.testing.examplemod.blocks;

import com.cayyyque.testing.examplemod.ExampleMod;
import com.cayyyque.testing.examplemod.items.CyItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class CyBlocks {
    //O basico necessário:
    //Criar um registrador de blocos do forge
    //Registrar o bloco como um item
    //Registrar o bloco
    //Registrar o eventBus
    //Adicionar textura posteriormente
    public static DeferredRegister<Block> BLOCKS_REGISTER =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ExampleMod.MOD_ID);
    public static RegistryObject<Block> DESTROYER_BLOCK
            = registerBlock("destroyer_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .jumpFactor(50)
                    .strength(1)
                    .sound(SoundType.ANVIL)));

    //Nesse caso eu vou retornar o registryObject
    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block){
        RegistryObject<T> blockToReturn = BLOCKS_REGISTER.register(name, block);
        registerBlockItem(name, blockToReturn);
        return blockToReturn;
    }

    //Vai registrar o item do bloco.
    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block){
        CyItems.ITEMS_REGISTER.register(name, () ->  new BlockItem(block.get(), new Item.Properties()));
    }

    //Vou registrar o eventBus
    public static void registerEventBus(IEventBus eventBus){
        BLOCKS_REGISTER.register(eventBus);
    }
}
