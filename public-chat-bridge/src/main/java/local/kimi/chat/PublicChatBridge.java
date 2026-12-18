package local.kimi.chat;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.PlayerChatMessage;
import net.minecraft.server.level.ServerPlayer;

/**
 * Relays unsigned player chat from offline-mode protocol clients (such as
 * Mineflayer) to all other connected players using the normal <name> message
 * presentation. Signed vanilla player chat is left entirely untouched.
 */
public final class PublicChatBridge implements ModInitializer {
    @Override
    public void onInitialize() {
        ServerMessageEvents.CHAT_MESSAGE.register((PlayerChatMessage message, ServerPlayer sender, net.minecraft.network.chat.ChatType.Bound type) -> {
            if (message.signature() != null) return;

            Component line = Component.literal("<")
                .append(sender.getName())
                .append(Component.literal("> "))
                .append(message.decoratedContent());

            for (ServerPlayer recipient : sender.level().getServer().getPlayerList().getPlayers()) {
                if (recipient != sender) {
                    recipient.sendSystemMessage(line);
                }
            }
        });
        System.out.println("[KimiPublicChatBridge] Ready: unsigned player chat is relayed to all players.");
    }
}
