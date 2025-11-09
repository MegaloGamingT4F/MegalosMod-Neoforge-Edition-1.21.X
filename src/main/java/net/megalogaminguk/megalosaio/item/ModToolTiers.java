package net.megalogaminguk.megalosaio.item;

import net.megalogaminguk.megalosaio.util.ModTags;
import net.minecraft.world.item.ToolMaterial;

public class ModToolTiers {
    public static final ToolMaterial ALUMINIUM = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_ALUMINIUM_TOOL,
            180,5f,2f,15, ModTags.Items.ALUMINIUM_REPAIRABLE);
    public static final ToolMaterial SILVER = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_SILVER_TOOL,
            700,10f,1f,21, ModTags.Items.SILVER_REPAIRABLE);
    public static final ToolMaterial TECHNETIUM = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_TECHNETIUM_TOOL,
            800,9f,1f,17, ModTags.Items.TECHNETIUM_REPAIRABLE);
    public static final ToolMaterial TITANIUM = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_TITANIUM_TOOL,
            1200,8f,3f,13, ModTags.Items.TITANIUM_REPAIRABLE);
}
