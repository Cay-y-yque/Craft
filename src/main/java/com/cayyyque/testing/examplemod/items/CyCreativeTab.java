package com.cayyyque.testing.examplemod.items;

import com.cayyyque.testing.examplemod.ExampleMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CyCreativeTab {
    //Criar o registrador da creativeModeTab
    //Criar a tab propriamente dita
    //Registrar o eventbus
    public static DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB_REGISTER =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ExampleMod.MOD_ID);

    public static RegistryObject<CreativeModeTab> ITEMS_TAB =
            CREATIVE_MODE_TAB_REGISTER.register(
                    "items_tab",
                    () ->
                        CreativeModeTab.builder()
                                .icon(() -> new ItemStack(CyItems.DESTROYER_SWORD.get()))
                                .title(Component.translatable("creativetab.cayyyquetestingmod.items_tab"))
                                .displayItems((pParameters, pOutput) -> {
                                    pOutput.accept(CyItems.DESTROYER_SWORD.get());
                                    pOutput.accept(CyItems.DESTROYER_HAMMER.get());
                                })
                                .build()
            );

    public static void registerEventBus(IEventBus event){
        CREATIVE_MODE_TAB_REGISTER.register(event);
    }
}
