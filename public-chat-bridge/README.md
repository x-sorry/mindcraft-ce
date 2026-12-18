# Kimi Public Chat Bridge

A small server-side Fabric mod for offline-mode Minecraft servers. Mineflayer sends unsigned player-chat packets because it does not possess a Mojang chat-signing key. Some offline-mode server configurations log those packets without broadcasting them to connected clients.

This bridge listens to Fabric's `ServerMessageEvents.CHAT_MESSAGE`, uses `PlayerChatMessage.hasSignature()` (rather than testing whether the signature object is null, because unsigned protocol messages can carry an empty signature object), ignores signed messages, and relays unsigned messages to every other connected player as a normal-looking `<Player> message` system-chat line. It does not use `/me`, `/tell`, or whispers. Signed vanilla player chat is unchanged.

The tested server deployment is Minecraft 26.2, Fabric Loader 0.19.3, Fabric API 0.160. The packaged `kimi-public-chat-bridge-1.0.0.jar` is deployed in the test server's `mods/` directory.

The original working bridge was recovered from the deployed class file; this source mirrors its bytecode and behaviour.
