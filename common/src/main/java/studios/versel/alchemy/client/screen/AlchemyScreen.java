package studios.versel.alchemy.client.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.architectury.fluid.FluidStack;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.material.Fluid;
import studios.versel.alchemy.block.entity.AlchemyTableEntity;
import studios.versel.alchemy.client.FluidSpriteHelper;
import studios.versel.alchemy.menu.AlchemyMenu;

public class AlchemyScreen extends AbstractContainerScreen<AlchemyMenu> {
   private static final ResourceLocation BACKGROUND_TEXTURE = ResourceLocation.fromNamespaceAndPath("alchemy", "textures/gui/menu.png");
   private static final int TANK_WIDTH = 32;
   private static final int TANK_HEIGHT = 128;
   private static final long MILLI_BUCKET = FluidStack.bucketAmount() / 1000L;

   public AlchemyScreen(AlchemyMenu menu, Inventory playerInventory, Component title) {
      super(menu, playerInventory, title);
      this.imageWidth = 256;
      this.imageHeight = 256;
   }

   protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
      graphics.blit(BACKGROUND_TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
      this.renderTank(graphics, 1, this.tankX(1), this.topPos + 64);
      this.renderTank(graphics, 0, this.tankX(0), this.topPos + 64);
      this.renderTank(graphics, 2, this.leftPos + 112, this.topPos + 64);
      this.renderOutputItem(graphics, this.leftPos + 120, this.topPos + 48);
      this.renderProgress(graphics, this.leftPos + 64, this.topPos + 36, 128);
   }

   protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
   }

   private void renderOutputItem(GuiGraphics graphics, int x, int y) {
      if (Minecraft.getInstance().level.getBlockEntity(((AlchemyMenu)this.menu).getTablePosition()) instanceof AlchemyTableEntity table) {
         ItemStack stack = table.getItem(0);
         if (!stack.isEmpty()) {
            graphics.fill(x - 1, y - 1, x + 17, y + 17, 0xFF202020);
            graphics.renderOutline(x - 1, y - 1, 18, 18, 0xFF000000);
            graphics.renderItem(stack, x, y);
            graphics.renderItemDecorations(this.font, stack, x, y);
         }
      }
   }

   private void renderProgress(GuiGraphics graphics, int x, int y, int width) {
      int height = 12;
      graphics.fill(x, y, x + width, y + height, 0xFF303030);
      float progress = ((AlchemyMenu)this.menu).getProgress();
      if (((AlchemyMenu)this.menu).isProcessing()) {
         int fillWidth = Math.round((width - 2) * progress);
         if (fillWidth > 0) {
            graphics.fill(x + 1, y + 1, x + 1 + fillWidth, y + height - 1, 0xFF55FF55);
         }
      }

      graphics.renderOutline(x, y, width, height, 0xFF000000);
      String text = ((AlchemyMenu)this.menu).isProcessing() ? (int)(progress * 100.0F) + "%" : "Idle";
      graphics.drawCenteredString(this.font, text, x + width / 2, y + (height - 8) / 2 + 1, 16777215);
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      super.render(graphics, mouseX, mouseY, partialTick);
      this.renderTankTooltip(graphics, mouseX, mouseY);
   }

   private void renderTankTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
      int tankY = this.topPos + 64;

      for (int port = 0; port < 3; port++) {
         int x = this.tankX(port);
         if (mouseX >= x && mouseX < x + 32 && mouseY >= tankY && mouseY < tankY + 128) {
            graphics.renderComponentTooltip(this.font, this.tankTooltip(port), mouseX, mouseY);
            return;
         }
      }
   }

   private int tankX(int port) {
      return this.leftPos + switch (port) {
         case 0 -> 220;
         case 1 -> 4;
         default -> 112;
      };
   }

   private Component tankLabel(int port) {
      return switch (port) {
         case 0 -> Component.literal("Right Input").withStyle(ChatFormatting.BLUE);
         case 1 -> Component.literal("Left Input").withStyle(ChatFormatting.BLUE);
         default -> Component.literal("Fuel").withStyle(ChatFormatting.BLUE);
      };
   }

   private List<Component> tankTooltip(int port) {
      List<Component> lines = new ArrayList<>();
      lines.add(this.tankLabel(port));
      long amount = ((AlchemyMenu)this.menu).getFluidAmount(port);
      long capacity = ((AlchemyMenu)this.menu).getCapacity(port);
      if (capacity > 0L && amount > 0L) {
         Fluid fluid = ((AlchemyMenu)this.menu).getFluid(port);
         ResourceLocation fluidId = BuiltInRegistries.FLUID.getKey(fluid);
         lines.add(FluidStack.create(((AlchemyMenu)this.menu).getFluid(port), 1L).getName());
         lines.add(Component.literal(amount / MILLI_BUCKET + " / " + capacity / MILLI_BUCKET + " mB").withStyle(ChatFormatting.GRAY));
         return lines;
      } else {
         lines.add(Component.literal("Empty").withStyle(ChatFormatting.GRAY));
         lines.add(Component.literal("0 / " + capacity / MILLI_BUCKET + " mB").withStyle(ChatFormatting.GRAY));
         return lines;
      }
   }

   private void renderTank(GuiGraphics graphics, int port, int x, int y) {
      long amount = ((AlchemyMenu)this.menu).getFluidAmount(port);
      long capacity = ((AlchemyMenu)this.menu).getCapacity(port);
      graphics.fill(x, y, x + 32, y + 128, 0xFF303030);
      if (amount > 0L && capacity > 0L) {
         float percentage = Math.min(1.0F, (float)amount / (float)capacity);
         int fillHeight = Math.round(128.0F * percentage);
         if (fillHeight > 0) {
            TextureAtlasSprite sprite = FluidSpriteHelper.getStillSprite(((AlchemyMenu)this.menu).getFluid(port));
            if (sprite != null) {
               BlockPos portPos = switch (port) {
                  case 0 -> AlchemyMenu.getLeftPortPos(
                     ((AlchemyMenu)this.menu).getTablePosition(),
                     (Direction)Minecraft.getInstance()
                        .level
                        .getBlockState(((AlchemyMenu)this.menu).getTablePosition())
                        .getValue(HorizontalDirectionalBlock.FACING)
                  );
                  case 1 -> AlchemyMenu.getRightPortPos(
                     ((AlchemyMenu)this.menu).getTablePosition(),
                     (Direction)Minecraft.getInstance()
                        .level
                        .getBlockState(((AlchemyMenu)this.menu).getTablePosition())
                        .getValue(HorizontalDirectionalBlock.FACING)
                  );
                  default -> AlchemyMenu.getFuelPortPos(
                     ((AlchemyMenu)this.menu).getTablePosition(),
                     (Direction)Minecraft.getInstance()
                        .level
                        .getBlockState(((AlchemyMenu)this.menu).getTablePosition())
                        .getValue(HorizontalDirectionalBlock.FACING)
                  );
               };
               int tint = FluidSpriteHelper.getTintColor(((AlchemyMenu)this.menu).getFluid(port), Minecraft.getInstance().level, portPos);
               float red = (tint >> 16 & 0xFF) / 255.0F;
               float green = (tint >> 8 & 0xFF) / 255.0F;
               float blue = (tint & 0xFF) / 255.0F;
               float alpha = FluidSpriteHelper.getTintAlpha(tint);
               graphics.setColor(red, green, blue, alpha);
               this.renderTiledFluid(graphics, sprite, x, y + 128 - fillHeight, 32, fillHeight);
               graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      }

      graphics.renderOutline(x, y, 32, 128, 0xFF000000);
   }

   private void renderTiledFluid(GuiGraphics graphics, TextureAtlasSprite sprite, int x, int y, int width, int height) {
      if (sprite != null && width > 0 && height > 0) {
         graphics.enableScissor(x, y, x + width, y + height);
         RenderSystem.enableBlend();
         RenderSystem.defaultBlendFunc();

         for (int tileY = 0; tileY < height; tileY += 16) {
            for (int tileX = 0; tileX < width; tileX += 16) {
               graphics.blit(x + tileX, y + tileY, 0, 16, 16, sprite);
            }
         }

         RenderSystem.disableBlend();
         graphics.disableScissor();
      }
   }
}
