package com.cayyyque.testing.examplemod.items;

import com.cayyyque.testing.examplemod.ExampleMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class CyItems {
    // Nosso registrador de items, uma lista que vai conter os itens registrados.
    public static final DeferredRegister<Item> ITEMS_REGISTER =
            DeferredRegister.create(ForgeRegistries.ITEMS, ExampleMod.MOD_ID);

    //Agora vasmo registrar os nossos itens no nosso registrador de itens
    public static final RegistryObject<Item> DESTROYER_SWORD =
            ITEMS_REGISTER.register("destroyer_sword", () -> new Item(new Item.Properties()));


    //Encaminhar os registradores de itens para o eventBus do nosso mod
    public static void registerDefferedRegisters(IEventBus eventBus){
        ITEMS_REGISTER.register(eventBus);
    }
}
