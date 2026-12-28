package com.exemplo.historia.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class GuiaInicialItem extends Item {
    public GuiaInicialItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            player.sendSystemMessage(Component.translatable("guide.historia.title"));
            player.sendSystemMessage(Component.translatable("guide.historia.welcome"));
            player.sendSystemMessage(Component.translatable("guide.historia.journal"));
            player.sendSystemMessage(Component.translatable("guide.historia.fragment"));
            player.sendSystemMessage(Component.translatable("guide.historia.memory"));
            player.sendSystemMessage(Component.translatable("guide.historia.ruins"));
            player.sendSystemMessage(Component.translatable("guide.historia.help"));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
