package fr.alasdiablo.mods.pressure.plates.item;

import net.minecraft.block.Block;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class HoverTextBlockItem extends BlockItem {
    private final String hoverTextKey;
    public HoverTextBlockItem(Block block, Settings settings, String hoverTextKey) {
        super(block, settings);
        this.hoverTextKey = hoverTextKey;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, TooltipDisplayComponent displayComponent, @NotNull Consumer<Text> textConsumer, TooltipType type) {
        textConsumer.accept(Text.translatable(this.hoverTextKey));
    }
}
