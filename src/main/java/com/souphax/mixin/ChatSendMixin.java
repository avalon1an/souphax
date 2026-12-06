package com.souphax.mixin;

import com.souphax.SoupHax;
import com.souphax.SoupSuffix;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ClientPlayNetworkHandler.class)
public class ChatSendMixin {

    @ModifyVariable(method = "sendChatMessage", at = @At("HEAD"), argsOnly = true)
    private String souphax$appendQuote(String content) {
        System.out.println("[souphax] mixin saw: " + content);

        if (SoupHax.QUOTES == null) return content;
        if (content == null || content.isEmpty()) return content;

        SoupSuffix module = Modules.get().get(SoupSuffix.class);
        if (module == null || !module.isActive()) return content;
        if (module.skipCommands.get() && content.startsWith("/")) return content;

        String quote = SoupHax.QUOTES.next();
        if (quote == null) return content;

        String combined = content + module.separator.get() + quote;
        if (combined.length() > 256) combined = combined.substring(0, 256);

        System.out.println("[souphax] rewrote to: " + combined);
        return combined;
    }
}
