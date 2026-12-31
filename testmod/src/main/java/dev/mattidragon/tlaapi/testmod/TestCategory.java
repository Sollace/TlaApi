package dev.mattidragon.tlaapi.testmod;

import dev.mattidragon.tlaapi.api.gui.TextureConfig;
import dev.mattidragon.tlaapi.api.recipe.CategoryIcon;
import dev.mattidragon.tlaapi.api.recipe.TlaCategory;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class TestCategory implements TlaCategory {
    @Override
    public Identifier id() {
        return Identifier.of("testmod", "test_recipe");
    }

    @Override
    public Text name() {
        return Text.literal("Test Category");
    }

    @Override
    public int displayHeight() {
        return 40;
    }

    @Override
    public int displayWidth() {
        return 72;
    }

    @Override
    public CategoryIcon icon() {
        return CategoryIcon.item(Items.ACACIA_LOG);
    }

    @Override
    public CategoryIcon simpleIcon() {
        return CategoryIcon.texture(TextureConfig.builder().texture(Identifier.ofVanilla("textures/block/stone.png")).fullSize(16, 16).build());
    }
}
