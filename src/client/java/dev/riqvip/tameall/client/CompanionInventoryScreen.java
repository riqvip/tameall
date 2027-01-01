package dev.riqvip.tameall.client;

import dev.riqvip.tameall.menu.CompanionMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;

/** Taller vanilla inventory view for a bonded companion. */
public final class CompanionInventoryScreen extends AbstractContainerScreen<CompanionMenu> {
    public CompanionInventoryScreen(CompanionMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 232);
        this.titleLabelX = 28;
        this.titleLabelY = 9;
        this.inventoryLabelX = 8;
        this.inventoryLabelY = 143;
    }

    @Override protected void init() {
        // Added before the slots: each slot group takes clicks across its whole bounding box, and the
        // equipment group's box covers this button. leftPos/topPos are only set by super.init().
        addRenderableWidget(new DarkButton(font, (width - imageWidth) / 2 + imageWidth - 24,
                (height - imageHeight) / 2 + 6, 18, 18, Component.literal("×"), ignored -> onClose()));
        super.init();
    }

    @Override public void extractBackground(GuiGraphicsExtractor g) {
        g.fillGradient(0, 0, width, height, 0xC0101010, 0xD0101010);
        CompanionUiStyle.panel(g, leftPos, topPos, imageWidth, imageHeight);
        g.fill(leftPos + 28, topPos + 18, leftPos + 96, topPos + 78, 0xFF171717);
        for (int index = 0; index < menu.slots.size(); index++) {
            if (index >= CompanionMenu.TOTAL_SIZE) break;
            var slot = menu.getSlot(index);
            int x = leftPos + slot.x - 1;
            int y = topPos + slot.y - 1;
            drawSlot(g, x, y, slot.isActive());
        }
    }

    private void drawSlot(GuiGraphicsExtractor g, int x, int y, boolean active) {
        g.fill(x, y, x + 18, y + 18, active ? 0xFF111111 : 0xFF0B0B0B);
        g.fill(x + 1, y + 1, x + 17, y + 17, active ? 0xFF696969 : 0xFF383838);
        g.fill(x + 2, y + 2, x + 16, y + 16, active ? 0xFF303030 : 0xFF1D1D1D);
    }

    @Override public void extractContents(GuiGraphicsExtractor g) {
        super.extractContents(g);
        Entity entity = Minecraft.getInstance().level == null ? null
                : Minecraft.getInstance().level.getEntity(menu.entityId());
        if (entity instanceof LivingEntity living) {
            int scale = Math.max(18, Math.min(38, (int) (32.0F / Math.max(0.55F, living.getBbHeight()))));
            // Vanilla takes absolute corners, not width/height. Reversed corners
            // become negative GPU texture dimensions and crash on the first frame.
            // The float arguments are scale, then vertical offset.
            EntityPortraitWidget.extractEntityInInventoryFollowsMouse(g, leftPos + 28, topPos + 18,
                    leftPos + 96, topPos + 78, scale, 0.0F, living);
        }
    }

    @Override protected void extractLabels(GuiGraphicsExtractor g) {
        // AbstractContainerScreen has already translated the pose to the panel.
        g.text(font, font.plainSubstrByWidth(title.getString(), 120), titleLabelX, titleLabelY,
                CompanionUiStyle.TEXT, false);
        g.text(font, Component.literal("Companion cargo"), 8, 80, CompanionUiStyle.MUTED_TEXT, false);
        g.text(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY,
                CompanionUiStyle.TEXT, false);
    }
}
