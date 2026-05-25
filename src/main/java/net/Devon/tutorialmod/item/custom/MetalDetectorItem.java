package net.Devon.tutorialmod.item.custom;

import net.Devon.tutorialmod.util.ModTags;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MetalDetectorItem extends Item { //Tutorial item.
    public MetalDetectorItem(Properties pProperties) {
        super(pProperties);
    }

    @Override //Defines what happens when right-clicked.
    public InteractionResult useOn(UseOnContext pContext) {
        if (!pContext.getLevel().isClientSide()){
            BlockPos positionClicked = pContext.getClickedPos(); //Gets coords of block that was clicked on by item
            Player player = pContext.getPlayer(); //Gets player info of the player who used item
            boolean foundBlock = false;

            for(int i = 0; i <= positionClicked.getY() + 64; i++){ //Runs down blocks until it hits a "valuable block", as defined below by a tag,
                BlockState state = pContext.getLevel().getBlockState(positionClicked.below(i)); //or until the end of its search, in which case it
                                                                                                //returns the failed message

                if (isValuableBlock(state)) {
                    outputValuableCoordinates(positionClicked.below(i), player, state.getBlock());
                    foundBlock = true;

                    break;
                }
            }
            if (!foundBlock) {
                player.sendSystemMessage(Component.literal("No valuables found!"));
            }
        }

        pContext.getItemInHand().hurtAndBreak(1, pContext.getPlayer(), //Takes durability of item when used, so it has limited uses.
                player -> player.broadcastBreakEvent(player.getUsedItemHand()));

        return InteractionResult.SUCCESS;
    }

    @Override //Adds tooltip using a translatable. The code then looks up the pKey in the language file, and uses the correct translation.
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.translatable("tooltip.tutorialmod.metaldetector.tooltip"));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }

    private void outputValuableCoordinates(BlockPos blockPos, Player player, Block block) { //If successful, displays what was found, and were it is located.
        player.sendSystemMessage(Component.literal("Found" + I18n.get(block.getDescriptionId()) + " at "
            + "(" + blockPos.getY() + ", " + blockPos.getX() + ", " + blockPos.getZ() + ")"));
    }

    private boolean isValuableBlock(BlockState state) {
        return state.is(ModTags.Blocks.METAL_DETECTOR_VALUABLES);
    }
}
