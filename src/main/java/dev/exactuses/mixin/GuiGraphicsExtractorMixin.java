package dev.exactuses.mixin;

import dev.exactuses.DurabilityLabels;
import dev.exactuses.ExactUses;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphicsExtractor.class)
public abstract class GuiGraphicsExtractorMixin {
    // HEAD, not after the bar: vanilla only draws the bar on worn items, and showUndamaged numbers new ones too.
    @Inject(method = "itemBar", at = @At("HEAD"), cancellable = true)
    private void exactuses$drawNumber(ItemStack stack, int x, int y, CallbackInfo ci) {
        DurabilityLabels labels = ExactUses.get().labels();
        if (!labels.wants(stack)) {
            return;
        }

        GuiGraphicsExtractor graphics = (GuiGraphicsExtractor) (Object) this;
        Font font = Minecraft.getInstance().font;
        String text = labels.text(stack);
        float scale = labels.scale();
        graphics.pose().pushMatrix();
        graphics.pose().translate(labels.textX(x, font.width(text)), labels.textY(y));
        graphics.pose().scale(scale, scale);
        graphics.text(font, text, 0, 0, labels.color(stack), labels.shadow());
        graphics.pose().popMatrix();

        if (labels.hidesBar()) {
            ci.cancel();
        }
    }
}
