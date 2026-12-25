# TeamSpeak's own functions and raw events

Only needed for what api.md does not offer.

## AvatarUpdatedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.AvatarUpdatedEvent`

TeamSpeak callback void onAvatarUpdated(uint64 serverConnectionHandlerID, anyID clientID, const char* avatarPath).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `String avatarPath()`

## BanListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.BanListEvent`

TeamSpeak callback void onBanListEvent(uint64 serverConnectionHandlerID, uint64 banid, const char* ip, const char* name, const char* uid, const char* mytsid, uint64 creationTime, uint64 durationTime, const char* invokerName, uint64 invokercldbid, const char* invokeruid, const char* reason, int numberOfEnforcements, const char* lastNickName).
 serverConnectionHandlerID is connectionId().

- `long banid()`
- `String ip()`
- `String name()`
- `String uid()`
- `String mytsid()`
- `long creationTime()`
- `long durationTime()`
- `String invokerName()`
- `long invokercldbid()`
- `String invokeruid()`
- `String reason()`
- `int numberOfEnforcements()`
- `String lastNickName()`

## ChannelClientPermListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelClientPermListEvent`

TeamSpeak callback void onChannelClientPermListEvent(uint64 serverConnectionHandlerID, uint64 channelID, uint64 clientDatabaseID, unsigned int permissionID, int permissionValue, int permissionNegated, int permissionSkip).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `long clientDatabaseID()`
- `int permissionID()`
- `int permissionValue()`
- `int permissionNegated()`
- `int permissionSkip()`

## ChannelClientPermListFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelClientPermListFinishedEvent`

TeamSpeak callback void onChannelClientPermListFinishedEvent(uint64 serverConnectionHandlerID, uint64 channelID, uint64 clientDatabaseID).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `long clientDatabaseID()`

## ChannelDescriptionUpdateEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelDescriptionUpdateEvent`

TeamSpeak callback void onChannelDescriptionUpdateEvent(uint64 serverConnectionHandlerID, uint64 channelID).
 serverConnectionHandlerID is connectionId().

- `long channelID()`

## ChannelGroupListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelGroupListEvent`

TeamSpeak callback void onChannelGroupListEvent(uint64 serverConnectionHandlerID, uint64 channelGroupID, const char* name, int type, int iconID, int saveDB).
 serverConnectionHandlerID is connectionId().

- `long channelGroupID()`
- `String name()`
- `int type()`
- `int iconID()`
- `int saveDB()`

## ChannelGroupListFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelGroupListFinishedEvent`

TeamSpeak callback void onChannelGroupListFinishedEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## ChannelGroupPermListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelGroupPermListEvent`

TeamSpeak callback void onChannelGroupPermListEvent(uint64 serverConnectionHandlerID, uint64 channelGroupID, unsigned int permissionID, int permissionValue, int permissionNegated, int permissionSkip).
 serverConnectionHandlerID is connectionId().

- `long channelGroupID()`
- `int permissionID()`
- `int permissionValue()`
- `int permissionNegated()`
- `int permissionSkip()`

## ChannelGroupPermListFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelGroupPermListFinishedEvent`

TeamSpeak callback void onChannelGroupPermListFinishedEvent(uint64 serverConnectionHandlerID, uint64 channelGroupID).
 serverConnectionHandlerID is connectionId().

- `long channelGroupID()`

## ChannelMoveEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelMoveEvent`

TeamSpeak callback void onChannelMoveEvent(uint64 serverConnectionHandlerID, uint64 channelID, uint64 newChannelParentID, anyID invokerID, const char* invokerName, const char* invokerUniqueIdentifier).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `long newChannelParentID()`
- `int invokerID()`
- `String invokerName()`
- `String invokerUniqueIdentifier()`

## ChannelPasswordChangedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelPasswordChangedEvent`

TeamSpeak callback void onChannelPasswordChangedEvent(uint64 serverConnectionHandlerID, uint64 channelID).
 serverConnectionHandlerID is connectionId().

- `long channelID()`

## ChannelPermListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelPermListEvent`

TeamSpeak callback void onChannelPermListEvent(uint64 serverConnectionHandlerID, uint64 channelID, unsigned int permissionID, int permissionValue, int permissionNegated, int permissionSkip).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `int permissionID()`
- `int permissionValue()`
- `int permissionNegated()`
- `int permissionSkip()`

## ChannelPermListFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelPermListFinishedEvent`

TeamSpeak callback void onChannelPermListFinishedEvent(uint64 serverConnectionHandlerID, uint64 channelID).
 serverConnectionHandlerID is connectionId().

- `long channelID()`

## ChannelSubscribeEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelSubscribeEvent`

TeamSpeak callback void onChannelSubscribeEvent(uint64 serverConnectionHandlerID, uint64 channelID).
 serverConnectionHandlerID is connectionId().

- `long channelID()`

## ChannelSubscribeFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelSubscribeFinishedEvent`

TeamSpeak callback void onChannelSubscribeFinishedEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## ChannelUnsubscribeEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelUnsubscribeEvent`

TeamSpeak callback void onChannelUnsubscribeEvent(uint64 serverConnectionHandlerID, uint64 channelID).
 serverConnectionHandlerID is connectionId().

- `long channelID()`

## ChannelUnsubscribeFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ChannelUnsubscribeFinishedEvent`

TeamSpeak callback void onChannelUnsubscribeFinishedEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## ClientBanFromServerEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientBanFromServerEvent`

TeamSpeak callback void onClientBanFromServerEvent(uint64 serverConnectionHandlerID, anyID clientID, uint64 oldChannelID, uint64 newChannelID, int visibility, anyID kickerID, const char* kickerName, const char* kickerUniqueIdentifier, uint64 time, const char* kickMessage).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `long oldChannelID()`
- `long newChannelID()`
- `Visibility visibility()`: visibility as enum, or null for a value this SDK version does not know.
- `int visibilityValue()`: Raw native value of visibility.
- `int kickerID()`
- `String kickerName()`
- `String kickerUniqueIdentifier()`
- `long time()`
- `String kickMessage()`

## ClientChannelGroupChangedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientChannelGroupChangedEvent`

TeamSpeak callback void onClientChannelGroupChangedEvent(uint64 serverConnectionHandlerID, uint64 channelGroupID, uint64 channelID, anyID clientID, anyID invokerClientID, const char* invokerName, const char* invokerUniqueIdentity).
 serverConnectionHandlerID is connectionId().

- `long channelGroupID()`
- `long channelID()`
- `int clientID()`
- `int invokerClientID()`
- `String invokerName()`
- `String invokerUniqueIdentity()`

## ClientChatClosedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientChatClosedEvent`

TeamSpeak callback void onClientChatClosedEvent(uint64 serverConnectionHandlerID, anyID clientID, const char* clientUniqueIdentity).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `String clientUniqueIdentity()`

## ClientChatComposingEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientChatComposingEvent`

TeamSpeak callback void onClientChatComposingEvent(uint64 serverConnectionHandlerID, anyID clientID, const char* clientUniqueIdentity).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `String clientUniqueIdentity()`

## ClientDBIDfromUIDEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientDBIDfromUIDEvent`

TeamSpeak callback void onClientDBIDfromUIDEvent(uint64 serverConnectionHandlerID, const char* uniqueClientIdentifier, uint64 clientDatabaseID).
 serverConnectionHandlerID is connectionId().

- `String uniqueClientIdentifier()`
- `long clientDatabaseID()`

## ClientDisplayNameChangedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientDisplayNameChangedEvent`

TeamSpeak callback void onClientDisplayNameChanged(uint64 serverConnectionHandlerID, anyID clientID, const char* displayName, const char* uniqueClientIdentifier).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `String displayName()`
- `String uniqueClientIdentifier()`

## ClientIDsEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientIDsEvent`

TeamSpeak callback void onClientIDsEvent(uint64 serverConnectionHandlerID, const char* uniqueClientIdentifier, anyID clientID, const char* clientName).
 serverConnectionHandlerID is connectionId().

- `String uniqueClientIdentifier()`
- `int clientID()`
- `String clientName()`

## ClientIDsFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientIDsFinishedEvent`

TeamSpeak callback void onClientIDsFinishedEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## ClientKickFromChannelEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientKickFromChannelEvent`

TeamSpeak callback void onClientKickFromChannelEvent(uint64 serverConnectionHandlerID, anyID clientID, uint64 oldChannelID, uint64 newChannelID, int visibility, anyID kickerID, const char* kickerName, const char* kickerUniqueIdentifier, const char* kickMessage).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `long oldChannelID()`
- `long newChannelID()`
- `Visibility visibility()`: visibility as enum, or null for a value this SDK version does not know.
- `int visibilityValue()`: Raw native value of visibility.
- `int kickerID()`
- `String kickerName()`
- `String kickerUniqueIdentifier()`
- `String kickMessage()`

## ClientKickFromServerEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientKickFromServerEvent`

TeamSpeak callback void onClientKickFromServerEvent(uint64 serverConnectionHandlerID, anyID clientID, uint64 oldChannelID, uint64 newChannelID, int visibility, anyID kickerID, const char* kickerName, const char* kickerUniqueIdentifier, const char* kickMessage).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `long oldChannelID()`
- `long newChannelID()`
- `Visibility visibility()`: visibility as enum, or null for a value this SDK version does not know.
- `int visibilityValue()`: Raw native value of visibility.
- `int kickerID()`
- `String kickerName()`
- `String kickerUniqueIdentifier()`
- `String kickMessage()`

## ClientMoveEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientMoveEvent`

TeamSpeak callback void onClientMoveEvent(uint64 serverConnectionHandlerID, anyID clientID, uint64 oldChannelID, uint64 newChannelID, int visibility, const char* moveMessage).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `long oldChannelID()`
- `long newChannelID()`
- `Visibility visibility()`: visibility as enum, or null for a value this SDK version does not know.
- `int visibilityValue()`: Raw native value of visibility.
- `String moveMessage()`

## ClientMoveMovedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientMoveMovedEvent`

TeamSpeak callback void onClientMoveMovedEvent(uint64 serverConnectionHandlerID, anyID clientID, uint64 oldChannelID, uint64 newChannelID, int visibility, anyID moverID, const char* moverName, const char* moverUniqueIdentifier, const char* moveMessage).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `long oldChannelID()`
- `long newChannelID()`
- `Visibility visibility()`: visibility as enum, or null for a value this SDK version does not know.
- `int visibilityValue()`: Raw native value of visibility.
- `int moverID()`
- `String moverName()`
- `String moverUniqueIdentifier()`
- `String moveMessage()`

## ClientMoveSubscriptionEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientMoveSubscriptionEvent`

TeamSpeak callback void onClientMoveSubscriptionEvent(uint64 serverConnectionHandlerID, anyID clientID, uint64 oldChannelID, uint64 newChannelID, int visibility).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `long oldChannelID()`
- `long newChannelID()`
- `Visibility visibility()`: visibility as enum, or null for a value this SDK version does not know.
- `int visibilityValue()`: Raw native value of visibility.

## ClientMoveTimeoutEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientMoveTimeoutEvent`

TeamSpeak callback void onClientMoveTimeoutEvent(uint64 serverConnectionHandlerID, anyID clientID, uint64 oldChannelID, uint64 newChannelID, int visibility, const char* timeoutMessage).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `long oldChannelID()`
- `long newChannelID()`
- `Visibility visibility()`: visibility as enum, or null for a value this SDK version does not know.
- `int visibilityValue()`: Raw native value of visibility.
- `String timeoutMessage()`

## ClientNamefromDBIDEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientNamefromDBIDEvent`

TeamSpeak callback void onClientNamefromDBIDEvent(uint64 serverConnectionHandlerID, const char* uniqueClientIdentifier, uint64 clientDatabaseID, const char* clientNickName).
 serverConnectionHandlerID is connectionId().

- `String uniqueClientIdentifier()`
- `long clientDatabaseID()`
- `String clientNickName()`

## ClientNamefromUIDEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientNamefromUIDEvent`

TeamSpeak callback void onClientNamefromUIDEvent(uint64 serverConnectionHandlerID, const char* uniqueClientIdentifier, uint64 clientDatabaseID, const char* clientNickName).
 serverConnectionHandlerID is connectionId().

- `String uniqueClientIdentifier()`
- `long clientDatabaseID()`
- `String clientNickName()`

## ClientNeededPermissionsEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientNeededPermissionsEvent`

TeamSpeak callback void onClientNeededPermissionsEvent(uint64 serverConnectionHandlerID, unsigned int permissionID, int permissionValue).
 serverConnectionHandlerID is connectionId().

- `int permissionID()`
- `int permissionValue()`

## ClientNeededPermissionsFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientNeededPermissionsFinishedEvent`

TeamSpeak callback void onClientNeededPermissionsFinishedEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## ClientPermListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientPermListEvent`

TeamSpeak callback void onClientPermListEvent(uint64 serverConnectionHandlerID, uint64 clientDatabaseID, unsigned int permissionID, int permissionValue, int permissionNegated, int permissionSkip).
 serverConnectionHandlerID is connectionId().

- `long clientDatabaseID()`
- `int permissionID()`
- `int permissionValue()`
- `int permissionNegated()`
- `int permissionSkip()`

## ClientPermListFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientPermListFinishedEvent`

TeamSpeak callback void onClientPermListFinishedEvent(uint64 serverConnectionHandlerID, uint64 clientDatabaseID).
 serverConnectionHandlerID is connectionId().

- `long clientDatabaseID()`

## ClientPokeEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientPokeEvent`

TeamSpeak callback int onClientPokeEvent(uint64 serverConnectionHandlerID, anyID fromClientID, const char* pokerName, const char* pokerUniqueIdentity, const char* message, int ffIgnored).
 Cancel to suppress the poke dialog in the client.
 serverConnectionHandlerID is connectionId().

- `int fromClientID()`
- `String pokerName()`
- `String pokerUniqueIdentity()`
- `String message()`
- `int ffIgnored()`

## ClientSelfVariableUpdateEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientSelfVariableUpdateEvent`

TeamSpeak callback void onClientSelfVariableUpdateEvent(uint64 serverConnectionHandlerID, int flag, const char* oldValue, const char* newValue).
 serverConnectionHandlerID is connectionId().

- `int flag()`
- `String oldValue()`
- `String newValue()`

## ClientServerQueryLoginPasswordEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ClientServerQueryLoginPasswordEvent`

TeamSpeak callback void onClientServerQueryLoginPasswordEvent(uint64 serverConnectionHandlerID, const char* loginPassword).
 serverConnectionHandlerID is connectionId().

- `String loginPassword()`

## ComplainListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ComplainListEvent`

TeamSpeak callback void onComplainListEvent(uint64 serverConnectionHandlerID, uint64 targetClientDatabaseID, const char* targetClientNickName, uint64 fromClientDatabaseID, const char* fromClientNickName, const char* complainReason, uint64 timestamp).
 serverConnectionHandlerID is connectionId().

- `long targetClientDatabaseID()`
- `String targetClientNickName()`
- `long fromClientDatabaseID()`
- `String fromClientNickName()`
- `String complainReason()`
- `long timestamp()`

## ConnectStatusChangeEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ConnectStatusChangeEvent`

TeamSpeak callback void onConnectStatusChangeEvent(uint64 serverConnectionHandlerID, int newStatus, unsigned int errorNumber).
 serverConnectionHandlerID is connectionId().

- `ConnectStatus newStatus()`: newStatus as enum, or null for a value this SDK version does not know.
- `int newStatusValue()`: Raw native value of newStatus.
- `int errorNumber()`

## ConnectionInfoEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ConnectionInfoEvent`

TeamSpeak callback void onConnectionInfoEvent(uint64 serverConnectionHandlerID, anyID clientID).
 serverConnectionHandlerID is connectionId().

- `int clientID()`

## CurrentServerConnectionChangedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.CurrentServerConnectionChangedEvent`

TeamSpeak callback void currentServerConnectionChanged(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## Custom3dRolloffCalculationClientEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.Custom3dRolloffCalculationClientEvent`

TeamSpeak callback void onCustom3dRolloffCalculationClientEvent(uint64 serverConnectionHandlerID, anyID clientID, float distance, float* volume).
 Opt-in event: only delivered to handlers subscribed to this exact type, and only fired while such a handler exists. Handlers run on TeamSpeak's audio or logging thread: keep them fast.
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `float distance()`
- `float volume()`
- `void setVolume(float volume)`: Changes *volume as seen by TeamSpeak after all handlers ran.

## Custom3dRolloffCalculationWaveEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.Custom3dRolloffCalculationWaveEvent`

TeamSpeak callback void onCustom3dRolloffCalculationWaveEvent(uint64 serverConnectionHandlerID, uint64 waveHandle, float distance, float* volume).
 Opt-in event: only delivered to handlers subscribed to this exact type, and only fired while such a handler exists. Handlers run on TeamSpeak's audio or logging thread: keep them fast.
 serverConnectionHandlerID is connectionId().

- `long waveHandle()`
- `float distance()`
- `float volume()`
- `void setVolume(float volume)`: Changes *volume as seen by TeamSpeak after all handlers ran.

## DelChannelEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.DelChannelEvent`

TeamSpeak callback void onDelChannelEvent(uint64 serverConnectionHandlerID, uint64 channelID, anyID invokerID, const char* invokerName, const char* invokerUniqueIdentifier).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `int invokerID()`
- `String invokerName()`
- `String invokerUniqueIdentifier()`

## EditCapturedVoiceDataEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.EditCapturedVoiceDataEvent`

TeamSpeak callback void onEditCapturedVoiceDataEvent(uint64 serverConnectionHandlerID, short* samples, int sampleCount, int channels, int* edited).
 Opt-in event: only delivered to handlers subscribed to this exact type, and only fired while such a handler exists. Handlers run on TeamSpeak's audio or logging thread: keep them fast.
 serverConnectionHandlerID is connectionId().

- `short[] samples()`: Interleaved 16-bit samples (sampleCount * channels values). Modify the array in place to change the audio; changes are copied back to TeamSpeak after all handlers ran.
- `int sampleCount()`
- `int channels()`
- `int edited()`
- `void setEdited(int edited)`: Changes *edited as seen by TeamSpeak after all handlers ran.

## EditMixedPlaybackVoiceDataEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.EditMixedPlaybackVoiceDataEvent`

TeamSpeak callback void onEditMixedPlaybackVoiceDataEvent(uint64 serverConnectionHandlerID, short* samples, int sampleCount, int channels, const unsigned int* channelSpeakerArray, unsigned int* channelFillMask).
 Opt-in event: only delivered to handlers subscribed to this exact type, and only fired while such a handler exists. Handlers run on TeamSpeak's audio or logging thread: keep them fast.
 serverConnectionHandlerID is connectionId().

- `short[] samples()`: Interleaved 16-bit samples (sampleCount * channels values). Modify the array in place to change the audio; changes are copied back to TeamSpeak after all handlers ran.
- `int sampleCount()`
- `int channels()`
- `int[] channelSpeakerArray()`
- `int channelFillMask()`
- `void setChannelFillMask(int channelFillMask)`: Changes *channelFillMask as seen by TeamSpeak after all handlers ran.

## EditPlaybackVoiceDataEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.EditPlaybackVoiceDataEvent`

TeamSpeak callback void onEditPlaybackVoiceDataEvent(uint64 serverConnectionHandlerID, anyID clientID, short* samples, int sampleCount, int channels).
 Opt-in event: only delivered to handlers subscribed to this exact type, and only fired while such a handler exists. Handlers run on TeamSpeak's audio or logging thread: keep them fast.
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `short[] samples()`: Interleaved 16-bit samples (sampleCount * channels values). Modify the array in place to change the audio; changes are copied back to TeamSpeak after all handlers ran.
- `int sampleCount()`
- `int channels()`

## EditPostProcessVoiceDataEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.EditPostProcessVoiceDataEvent`

TeamSpeak callback void onEditPostProcessVoiceDataEvent(uint64 serverConnectionHandlerID, anyID clientID, short* samples, int sampleCount, int channels, const unsigned int* channelSpeakerArray, unsigned int* channelFillMask).
 Opt-in event: only delivered to handlers subscribed to this exact type, and only fired while such a handler exists. Handlers run on TeamSpeak's audio or logging thread: keep them fast.
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `short[] samples()`: Interleaved 16-bit samples (sampleCount * channels values). Modify the array in place to change the audio; changes are copied back to TeamSpeak after all handlers ran.
- `int sampleCount()`
- `int channels()`
- `int[] channelSpeakerArray()`
- `int channelFillMask()`
- `void setChannelFillMask(int channelFillMask)`: Changes *channelFillMask as seen by TeamSpeak after all handlers ran.

## FileInfoEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.FileInfoEvent`

TeamSpeak callback void onFileInfoEvent(uint64 serverConnectionHandlerID, uint64 channelID, const char* name, uint64 size, uint64 datetime).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `String name()`
- `long size()`
- `long datetime()`

## FileListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.FileListEvent`

TeamSpeak callback void onFileListEvent(uint64 serverConnectionHandlerID, uint64 channelID, const char* path, const char* name, uint64 size, uint64 datetime, int type, uint64 incompletesize, const char* returnCode).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `String path()`
- `String name()`
- `long size()`
- `long datetime()`
- `int type()`
- `long incompletesize()`
- `String returnCode()`

## FileListFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.FileListFinishedEvent`

TeamSpeak callback void onFileListFinishedEvent(uint64 serverConnectionHandlerID, uint64 channelID, const char* path).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `String path()`

## FileTransferStatusEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.FileTransferStatusEvent`

TeamSpeak callback void onFileTransferStatusEvent(anyID transferID, unsigned int status, const char* statusMessage, uint64 remotefileSize, uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

- `int transferID()`
- `int status()`
- `String statusMessage()`
- `long remotefileSize()`

## HotkeyEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.HotkeyEvent`

TeamSpeak callback void onHotkeyEvent(const char* keyword).

- `String keyword()`

## HotkeyRecordedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.HotkeyRecordedEvent`

TeamSpeak callback void onHotkeyRecordedEvent(const char* keyword, const char* key).

- `String keyword()`
- `String key()`

## IncomingClientQueryEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.IncomingClientQueryEvent`

TeamSpeak callback void onIncomingClientQueryEvent(uint64 serverConnectionHandlerID, const char* commandText).
 serverConnectionHandlerID is connectionId().

- `String commandText()`

## MenuItemEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.MenuItemEvent`

TeamSpeak callback void onMenuItemEvent(uint64 serverConnectionHandlerID, enum PluginMenuType type, int menuItemID, uint64 selectedItemID).
 serverConnectionHandlerID is connectionId().

- `PluginMenuType type()`: type as enum, or null for a value this SDK version does not know.
- `int typeValue()`: Raw native value of type.
- `int menuItemID()`
- `long selectedItemID()`

## MessageGetEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.MessageGetEvent`

TeamSpeak callback void onMessageGetEvent(uint64 serverConnectionHandlerID, uint64 messageID, const char* fromClientUniqueIdentity, const char* subject, const char* message, uint64 timestamp).
 serverConnectionHandlerID is connectionId().

- `long messageID()`
- `String fromClientUniqueIdentity()`
- `String subject()`
- `String message()`
- `long timestamp()`

## MessageListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.MessageListEvent`

TeamSpeak callback void onMessageListEvent(uint64 serverConnectionHandlerID, uint64 messageID, const char* fromClientUniqueIdentity, const char* subject, uint64 timestamp, int flagRead).
 serverConnectionHandlerID is connectionId().

- `long messageID()`
- `String fromClientUniqueIdentity()`
- `String subject()`
- `long timestamp()`
- `int flagRead()`

## NewChannelCreatedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.NewChannelCreatedEvent`

TeamSpeak callback void onNewChannelCreatedEvent(uint64 serverConnectionHandlerID, uint64 channelID, uint64 channelParentID, anyID invokerID, const char* invokerName, const char* invokerUniqueIdentifier).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `long channelParentID()`
- `int invokerID()`
- `String invokerName()`
- `String invokerUniqueIdentifier()`

## NewChannelEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.NewChannelEvent`

TeamSpeak callback void onNewChannelEvent(uint64 serverConnectionHandlerID, uint64 channelID, uint64 channelParentID).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `long channelParentID()`

## PermissionListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.PermissionListEvent`

TeamSpeak callback void onPermissionListEvent(uint64 serverConnectionHandlerID, unsigned int permissionID, const char* permissionName, const char* permissionDescription).
 serverConnectionHandlerID is connectionId().

- `int permissionID()`
- `String permissionName()`
- `String permissionDescription()`

## PermissionListFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.PermissionListFinishedEvent`

TeamSpeak callback void onPermissionListFinishedEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## PermissionListGroupEndIDEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.PermissionListGroupEndIDEvent`

TeamSpeak callback void onPermissionListGroupEndIDEvent(uint64 serverConnectionHandlerID, unsigned int groupEndID).
 serverConnectionHandlerID is connectionId().

- `int groupEndID()`

## PermissionOverviewEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.PermissionOverviewEvent`

TeamSpeak callback void onPermissionOverviewEvent(uint64 serverConnectionHandlerID, uint64 clientDatabaseID, uint64 channelID, int overviewType, uint64 overviewID1, uint64 overviewID2, unsigned int permissionID, int permissionValue, int permissionNegated, int permissionSkip).
 serverConnectionHandlerID is connectionId().

- `long clientDatabaseID()`
- `long channelID()`
- `int overviewType()`
- `long overviewID1()`
- `long overviewID2()`
- `int permissionID()`
- `int permissionValue()`
- `int permissionNegated()`
- `int permissionSkip()`

## PermissionOverviewFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.PermissionOverviewFinishedEvent`

TeamSpeak callback void onPermissionOverviewFinishedEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## PlaybackShutdownCompleteEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.PlaybackShutdownCompleteEvent`

TeamSpeak callback void onPlaybackShutdownCompleteEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## PluginCommandEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.PluginCommandEvent`

TeamSpeak callback void onPluginCommandEvent(uint64 serverConnectionHandlerID, const char* pluginName, const char* pluginCommand, anyID invokerClientID, const char* invokerName, const char* invokerUniqueIdentity).
 serverConnectionHandlerID is connectionId().

- `String pluginName()`
- `String pluginCommand()`
- `int invokerClientID()`
- `String invokerName()`
- `String invokerUniqueIdentity()`

## ServerConnectionInfoEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerConnectionInfoEvent`

TeamSpeak callback void onServerConnectionInfoEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## ServerEditedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerEditedEvent`

TeamSpeak callback void onServerEditedEvent(uint64 serverConnectionHandlerID, anyID editerID, const char* editerName, const char* editerUniqueIdentifier).
 serverConnectionHandlerID is connectionId().

- `int editerID()`
- `String editerName()`
- `String editerUniqueIdentifier()`

## ServerErrorEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerErrorEvent`

TeamSpeak callback int onServerErrorEvent(uint64 serverConnectionHandlerID, const char* errorMessage, unsigned int error, const char* returnCode, const char* extraMessage).
 Cancel to stop the client from showing the error (e.g. for errors of your own requests).
 serverConnectionHandlerID is connectionId().

- `String errorMessage()`
- `int error()`
- `String returnCode()`
- `String extraMessage()`

## ServerGroupByClientIDEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerGroupByClientIDEvent`

TeamSpeak callback void onServerGroupByClientIDEvent(uint64 serverConnectionHandlerID, const char* name, uint64 serverGroupList, uint64 clientDatabaseID).
 serverConnectionHandlerID is connectionId().

- `String name()`
- `long serverGroupList()`
- `long clientDatabaseID()`

## ServerGroupClientAddedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerGroupClientAddedEvent`

TeamSpeak callback void onServerGroupClientAddedEvent(uint64 serverConnectionHandlerID, anyID clientID, const char* clientName, const char* clientUniqueIdentity, uint64 serverGroupID, anyID invokerClientID, const char* invokerName, const char* invokerUniqueIdentity).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `String clientName()`
- `String clientUniqueIdentity()`
- `long serverGroupID()`
- `int invokerClientID()`
- `String invokerName()`
- `String invokerUniqueIdentity()`

## ServerGroupClientDeletedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerGroupClientDeletedEvent`

TeamSpeak callback void onServerGroupClientDeletedEvent(uint64 serverConnectionHandlerID, anyID clientID, const char* clientName, const char* clientUniqueIdentity, uint64 serverGroupID, anyID invokerClientID, const char* invokerName, const char* invokerUniqueIdentity).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `String clientName()`
- `String clientUniqueIdentity()`
- `long serverGroupID()`
- `int invokerClientID()`
- `String invokerName()`
- `String invokerUniqueIdentity()`

## ServerGroupClientListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerGroupClientListEvent`

TeamSpeak callback void onServerGroupClientListEvent(uint64 serverConnectionHandlerID, uint64 serverGroupID, uint64 clientDatabaseID, const char* clientNameIdentifier, const char* clientUniqueID).
 serverConnectionHandlerID is connectionId().

- `long serverGroupID()`
- `long clientDatabaseID()`
- `String clientNameIdentifier()`
- `String clientUniqueID()`

## ServerGroupListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerGroupListEvent`

TeamSpeak callback void onServerGroupListEvent(uint64 serverConnectionHandlerID, uint64 serverGroupID, const char* name, int type, int iconID, int saveDB).
 serverConnectionHandlerID is connectionId().

- `long serverGroupID()`
- `String name()`
- `int type()`
- `int iconID()`
- `int saveDB()`

## ServerGroupListFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerGroupListFinishedEvent`

TeamSpeak callback void onServerGroupListFinishedEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## ServerGroupPermListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerGroupPermListEvent`

TeamSpeak callback void onServerGroupPermListEvent(uint64 serverConnectionHandlerID, uint64 serverGroupID, unsigned int permissionID, int permissionValue, int permissionNegated, int permissionSkip).
 serverConnectionHandlerID is connectionId().

- `long serverGroupID()`
- `int permissionID()`
- `int permissionValue()`
- `int permissionNegated()`
- `int permissionSkip()`

## ServerGroupPermListFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerGroupPermListFinishedEvent`

TeamSpeak callback void onServerGroupPermListFinishedEvent(uint64 serverConnectionHandlerID, uint64 serverGroupID).
 serverConnectionHandlerID is connectionId().

- `long serverGroupID()`

## ServerLogEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerLogEvent`

TeamSpeak callback void onServerLogEvent(uint64 serverConnectionHandlerID, const char* logMsg).
 serverConnectionHandlerID is connectionId().

- `String logMsg()`

## ServerLogFinishedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerLogFinishedEvent`

TeamSpeak callback void onServerLogFinishedEvent(uint64 serverConnectionHandlerID, uint64 lastPos, uint64 fileSize).
 serverConnectionHandlerID is connectionId().

- `long lastPos()`
- `long fileSize()`

## ServerPermissionErrorEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerPermissionErrorEvent`

TeamSpeak callback int onServerPermissionErrorEvent(uint64 serverConnectionHandlerID, const char* errorMessage, unsigned int error, const char* returnCode, unsigned int failedPermissionID).
 Cancel to stop the client from showing the permission error.
 serverConnectionHandlerID is connectionId().

- `String errorMessage()`
- `int error()`
- `String returnCode()`
- `int failedPermissionID()`

## ServerStopEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerStopEvent`

TeamSpeak callback void onServerStopEvent(uint64 serverConnectionHandlerID, const char* shutdownMessage).
 serverConnectionHandlerID is connectionId().

- `String shutdownMessage()`

## ServerTemporaryPasswordListEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerTemporaryPasswordListEvent`

TeamSpeak callback void onServerTemporaryPasswordListEvent(uint64 serverConnectionHandlerID, const char* clientNickname, const char* uniqueClientIdentifier, const char* description, const char* password, uint64 timestampStart, uint64 timestampEnd, uint64 targetChannelID, const char* targetChannelPW).
 serverConnectionHandlerID is connectionId().

- `String clientNickname()`
- `String uniqueClientIdentifier()`
- `String description()`
- `String password()`
- `long timestampStart()`
- `long timestampEnd()`
- `long targetChannelID()`
- `String targetChannelPW()`

## ServerUpdatedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.ServerUpdatedEvent`

TeamSpeak callback void onServerUpdatedEvent(uint64 serverConnectionHandlerID).
 serverConnectionHandlerID is connectionId().

## SoundDeviceListChangedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.SoundDeviceListChangedEvent`

TeamSpeak callback void onSoundDeviceListChangedEvent(const char* modeID, int playOrCap).

- `String modeID()`
- `int playOrCap()`

## TalkStatusChangeEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.TalkStatusChangeEvent`

TeamSpeak callback void onTalkStatusChangeEvent(uint64 serverConnectionHandlerID, int status, int isReceivedWhisper, anyID clientID).
 serverConnectionHandlerID is connectionId().

- `TalkStatus status()`: status as enum, or null for a value this SDK version does not know.
- `int statusValue()`: Raw native value of status.
- `int isReceivedWhisper()`
- `int clientID()`

## TextMessageEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.TextMessageEvent`

TeamSpeak callback int onTextMessageEvent(uint64 serverConnectionHandlerID, anyID targetMode, anyID toID, anyID fromID, const char* fromName, const char* fromUniqueIdentifier, const char* message, int ffIgnored).
 Cancel to hide the message in the client.
 serverConnectionHandlerID is connectionId().

- `TextMessageTargetMode targetMode()`: targetMode as enum, or null for a value this SDK version does not know.
- `int targetModeValue()`: Raw native value of targetMode.
- `int toID()`
- `int fromID()`
- `String fromName()`
- `String fromUniqueIdentifier()`
- `String message()`
- `int ffIgnored()`

## UpdateChannelEditedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.UpdateChannelEditedEvent`

TeamSpeak callback void onUpdateChannelEditedEvent(uint64 serverConnectionHandlerID, uint64 channelID, anyID invokerID, const char* invokerName, const char* invokerUniqueIdentifier).
 serverConnectionHandlerID is connectionId().

- `long channelID()`
- `int invokerID()`
- `String invokerName()`
- `String invokerUniqueIdentifier()`

## UpdateChannelEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.UpdateChannelEvent`

TeamSpeak callback void onUpdateChannelEvent(uint64 serverConnectionHandlerID, uint64 channelID).
 serverConnectionHandlerID is connectionId().

- `long channelID()`

## UpdateClientEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.UpdateClientEvent`

TeamSpeak callback void onUpdateClientEvent(uint64 serverConnectionHandlerID, anyID clientID, anyID invokerID, const char* invokerName, const char* invokerUniqueIdentifier).
 serverConnectionHandlerID is connectionId().

- `int clientID()`
- `int invokerID()`
- `String invokerName()`
- `String invokerUniqueIdentifier()`

## UserLoggingMessageEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.sdk.UserLoggingMessageEvent`

TeamSpeak callback void onUserLoggingMessageEvent(const char* logMessage, int logLevel, const char* logChannel, uint64 logID, const char* logTime, const char* completeLogString).
 Opt-in event: only delivered to handlers subscribed to this exact type, and only fired while such a handler exists. Handlers run on TeamSpeak's audio or logging thread: keep them fast.

- `String logMessage()`
- `LogLevel logLevel()`: logLevel as enum, or null for a value this SDK version does not know.
- `int logLevelValue()`: Raw native value of logLevel.
- `String logChannel()`
- `long logID()`
- `String logTime()`
- `String completeLogString()`

## ACLType

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ACLType`

enum ACLType from teamspeak/public_definitions.h.

- `NONE`: ACL_NONE = 0
- `WHITE_LIST`: ACL_WHITE_LIST = 1
- `BLACK_LIST`: ACL_BLACK_LIST = 2
- `static ACLType fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## AwayStatus

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.AwayStatus`

enum AwayStatus from teamspeak/public_rare_definitions.h.

- `NONE`: AWAY_NONE = 0
- `ZZZ`: AWAY_ZZZ = 1
- `static AwayStatus fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## BBCodeTags

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.BBCodeTags`

enum BBCodeTags from teamspeak/public_rare_definitions.h.

- `B`: BBCodeTag_B = 1
- `I`: BBCodeTag_I = 2
- `U`: BBCodeTag_U = 4
- `S`: BBCodeTag_S = 8
- `SUP`: BBCodeTag_SUP = 16
- `SUB`: BBCodeTag_SUB = 32
- `COLOR`: BBCodeTag_COLOR = 64
- `SIZE`: BBCodeTag_SIZE = 128
- `group_text`: BBCodeTag_group_text = 255
- `LEFT`: BBCodeTag_LEFT = 4096
- `RIGHT`: BBCodeTag_RIGHT = 8192
- `CENTER`: BBCodeTag_CENTER = 16384
- `group_align`: BBCodeTag_group_align = 28672
- `URL`: BBCodeTag_URL = 65536
- `IMAGE`: BBCodeTag_IMAGE = 131072
- `HR`: BBCodeTag_HR = 262144
- `LIST`: BBCodeTag_LIST = 1048576
- `LISTITEM`: BBCodeTag_LISTITEM = 2097152
- `group_list`: BBCodeTag_group_list = 3145728
- `TABLE`: BBCodeTag_TABLE = 4194304
- `TR`: BBCodeTag_TR = 8388608
- `TH`: BBCodeTag_TH = 16777216
- `TD`: BBCodeTag_TD = 33554432
- `group_table`: BBCodeTag_group_table = 62914560
- `def_simple`: BBCodeTag_def_simple = 65663
- `def_simple_Img`: BBCodeTag_def_simple_Img = 196735
- `def_extended`: BBCodeTag_def_extended = 66547967
- `static BBCodeTags fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ChannelProperties

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ChannelProperties`

enum ChannelProperties from teamspeak/public_definitions.h.

- `NAME`: CHANNEL_NAME = 0
- `TOPIC`: CHANNEL_TOPIC = 1
- `DESCRIPTION`: CHANNEL_DESCRIPTION = 2
- `PASSWORD`: CHANNEL_PASSWORD = 3
- `CODEC`: CHANNEL_CODEC = 4
- `CODEC_QUALITY`: CHANNEL_CODEC_QUALITY = 5
- `MAXCLIENTS`: CHANNEL_MAXCLIENTS = 6
- `MAXFAMILYCLIENTS`: CHANNEL_MAXFAMILYCLIENTS = 7
- `ORDER`: CHANNEL_ORDER = 8
- `FLAG_PERMANENT`: CHANNEL_FLAG_PERMANENT = 9
- `FLAG_SEMI_PERMANENT`: CHANNEL_FLAG_SEMI_PERMANENT = 10
- `FLAG_DEFAULT`: CHANNEL_FLAG_DEFAULT = 11
- `FLAG_PASSWORD`: CHANNEL_FLAG_PASSWORD = 12
- `CODEC_LATENCY_FACTOR`: CHANNEL_CODEC_LATENCY_FACTOR = 13
- `CODEC_IS_UNENCRYPTED`: CHANNEL_CODEC_IS_UNENCRYPTED = 14
- `SECURITY_SALT`: CHANNEL_SECURITY_SALT = 15
- `DELETE_DELAY`: CHANNEL_DELETE_DELAY = 16
- `UNIQUE_IDENTIFIER`: CHANNEL_UNIQUE_IDENTIFIER = 17
- `ENDMARKER`: CHANNEL_ENDMARKER = 18
- `static ChannelProperties fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ChannelPropertiesRare

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ChannelPropertiesRare`

enum ChannelPropertiesRare from teamspeak/public_rare_definitions.h.

- `DUMMY_3`: CHANNEL_DUMMY_3 = 18
- `DUMMY_4`: CHANNEL_DUMMY_4 = 19
- `DUMMY_5`: CHANNEL_DUMMY_5 = 20
- `DUMMY_6`: CHANNEL_DUMMY_6 = 21
- `DUMMY_7`: CHANNEL_DUMMY_7 = 22
- `FLAG_MAXCLIENTS_UNLIMITED`: CHANNEL_FLAG_MAXCLIENTS_UNLIMITED = 23
- `FLAG_MAXFAMILYCLIENTS_UNLIMITED`: CHANNEL_FLAG_MAXFAMILYCLIENTS_UNLIMITED = 24
- `FLAG_MAXFAMILYCLIENTS_INHERITED`: CHANNEL_FLAG_MAXFAMILYCLIENTS_INHERITED = 25
- `FLAG_ARE_SUBSCRIBED`: CHANNEL_FLAG_ARE_SUBSCRIBED = 26
- `FILEPATH`: CHANNEL_FILEPATH = 27
- `NEEDED_TALK_POWER`: CHANNEL_NEEDED_TALK_POWER = 28
- `FORCED_SILENCE`: CHANNEL_FORCED_SILENCE = 29
- `NAME_PHONETIC`: CHANNEL_NAME_PHONETIC = 30
- `ICON_ID`: CHANNEL_ICON_ID = 31
- `BANNER_GFX_URL`: CHANNEL_BANNER_GFX_URL = 32
- `BANNER_MODE`: CHANNEL_BANNER_MODE = 33
- `PERMISSION_HINTS`: CHANNEL_PERMISSION_HINTS = 34
- `STORAGE_QUOTA`: CHANNEL_STORAGE_QUOTA = 35
- `ENDMARKER_RARE`: CHANNEL_ENDMARKER_RARE = 36
- `DELETE_DELAY_DEADLINE`: CHANNEL_DELETE_DELAY_DEADLINE = 127
- `static ChannelPropertiesRare fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ClientCommand

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ClientCommand`

enum ClientCommand from teamspeak/public_definitions.h.

- `requestConnectionInfo`: CLIENT_COMMAND_requestConnectionInfo = 0
- `requestClientMove`: CLIENT_COMMAND_requestClientMove = 1
- `requestXXMuteClients`: CLIENT_COMMAND_requestXXMuteClients = 2
- `requestClientKickFromXXX`: CLIENT_COMMAND_requestClientKickFromXXX = 3
- `flushChannelCreation`: CLIENT_COMMAND_flushChannelCreation = 4
- `flushChannelUpdates`: CLIENT_COMMAND_flushChannelUpdates = 5
- `requestChannelMove`: CLIENT_COMMAND_requestChannelMove = 6
- `requestChannelDelete`: CLIENT_COMMAND_requestChannelDelete = 7
- `requestChannelDescription`: CLIENT_COMMAND_requestChannelDescription = 8
- `requestChannelXXSubscribeXXX`: CLIENT_COMMAND_requestChannelXXSubscribeXXX = 9
- `requestServerConnectionInfo`: CLIENT_COMMAND_requestServerConnectionInfo = 10
- `requestSendXXXTextMsg`: CLIENT_COMMAND_requestSendXXXTextMsg = 11
- `filetransfers`: CLIENT_COMMAND_filetransfers = 12
- `ENDMARKER`: CLIENT_COMMAND_ENDMARKER = 13
- `static ClientCommand fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ClientProperties

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ClientProperties`

enum ClientProperties from teamspeak/public_definitions.h.

- `UNIQUE_IDENTIFIER`: CLIENT_UNIQUE_IDENTIFIER = 0
- `NICKNAME`: CLIENT_NICKNAME = 1
- `VERSION`: CLIENT_VERSION = 2
- `PLATFORM`: CLIENT_PLATFORM = 3
- `FLAG_TALKING`: CLIENT_FLAG_TALKING = 4
- `INPUT_MUTED`: CLIENT_INPUT_MUTED = 5
- `OUTPUT_MUTED`: CLIENT_OUTPUT_MUTED = 6
- `OUTPUTONLY_MUTED`: CLIENT_OUTPUTONLY_MUTED = 7
- `INPUT_HARDWARE`: CLIENT_INPUT_HARDWARE = 8
- `OUTPUT_HARDWARE`: CLIENT_OUTPUT_HARDWARE = 9
- `INPUT_DEACTIVATED`: CLIENT_INPUT_DEACTIVATED = 10
- `IDLE_TIME`: CLIENT_IDLE_TIME = 11
- `DEFAULT_CHANNEL`: CLIENT_DEFAULT_CHANNEL = 12
- `DEFAULT_CHANNEL_PASSWORD`: CLIENT_DEFAULT_CHANNEL_PASSWORD = 13
- `SERVER_PASSWORD`: CLIENT_SERVER_PASSWORD = 14
- `META_DATA`: CLIENT_META_DATA = 15
- `IS_MUTED`: CLIENT_IS_MUTED = 16
- `IS_RECORDING`: CLIENT_IS_RECORDING = 17
- `VOLUME_MODIFICATOR`: CLIENT_VOLUME_MODIFICATOR = 18
- `VERSION_SIGN`: CLIENT_VERSION_SIGN = 19
- `SECURITY_HASH`: CLIENT_SECURITY_HASH = 20
- `ENCRYPTION_CIPHERS`: CLIENT_ENCRYPTION_CIPHERS = 21
- `ENDMARKER`: CLIENT_ENDMARKER = 22
- `static ClientProperties fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ClientPropertiesRare

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ClientPropertiesRare`

enum ClientPropertiesRare from teamspeak/public_rare_definitions.h.

- `DUMMY_4`: CLIENT_DUMMY_4 = 22
- `DUMMY_5`: CLIENT_DUMMY_5 = 23
- `DUMMY_6`: CLIENT_DUMMY_6 = 24
- `DUMMY_7`: CLIENT_DUMMY_7 = 25
- `DUMMY_8`: CLIENT_DUMMY_8 = 26
- `DUMMY_9`: CLIENT_DUMMY_9 = 27
- `KEY_OFFSET`: CLIENT_KEY_OFFSET = 28
- `LAST_VAR_REQUEST`: CLIENT_LAST_VAR_REQUEST = 29
- `LOGIN_NAME`: CLIENT_LOGIN_NAME = 30
- `LOGIN_PASSWORD`: CLIENT_LOGIN_PASSWORD = 31
- `DATABASE_ID`: CLIENT_DATABASE_ID = 32
- `CHANNEL_GROUP_ID`: CLIENT_CHANNEL_GROUP_ID = 33
- `SERVERGROUPS`: CLIENT_SERVERGROUPS = 34
- `CREATED`: CLIENT_CREATED = 35
- `LASTCONNECTED`: CLIENT_LASTCONNECTED = 36
- `TOTALCONNECTIONS`: CLIENT_TOTALCONNECTIONS = 37
- `AWAY`: CLIENT_AWAY = 38
- `AWAY_MESSAGE`: CLIENT_AWAY_MESSAGE = 39
- `TYPE`: CLIENT_TYPE = 40
- `FLAG_AVATAR`: CLIENT_FLAG_AVATAR = 41
- `TALK_POWER`: CLIENT_TALK_POWER = 42
- `TALK_REQUEST`: CLIENT_TALK_REQUEST = 43
- `TALK_REQUEST_MSG`: CLIENT_TALK_REQUEST_MSG = 44
- `DESCRIPTION`: CLIENT_DESCRIPTION = 45
- `IS_TALKER`: CLIENT_IS_TALKER = 46
- `MONTH_BYTES_UPLOADED`: CLIENT_MONTH_BYTES_UPLOADED = 47
- `MONTH_BYTES_DOWNLOADED`: CLIENT_MONTH_BYTES_DOWNLOADED = 48
- `TOTAL_BYTES_UPLOADED`: CLIENT_TOTAL_BYTES_UPLOADED = 49
- `TOTAL_BYTES_DOWNLOADED`: CLIENT_TOTAL_BYTES_DOWNLOADED = 50
- `IS_PRIORITY_SPEAKER`: CLIENT_IS_PRIORITY_SPEAKER = 51
- `UNREAD_MESSAGES`: CLIENT_UNREAD_MESSAGES = 52
- `NICKNAME_PHONETIC`: CLIENT_NICKNAME_PHONETIC = 53
- `NEEDED_SERVERQUERY_VIEW_POWER`: CLIENT_NEEDED_SERVERQUERY_VIEW_POWER = 54
- `DEFAULT_TOKEN`: CLIENT_DEFAULT_TOKEN = 55
- `ICON_ID`: CLIENT_ICON_ID = 56
- `IS_CHANNEL_COMMANDER`: CLIENT_IS_CHANNEL_COMMANDER = 57
- `COUNTRY`: CLIENT_COUNTRY = 58
- `CHANNEL_GROUP_INHERITED_CHANNEL_ID`: CLIENT_CHANNEL_GROUP_INHERITED_CHANNEL_ID = 59
- `BADGES`: CLIENT_BADGES = 60
- `MYTEAMSPEAK_ID`: CLIENT_MYTEAMSPEAK_ID = 61
- `INTEGRATIONS`: CLIENT_INTEGRATIONS = 62
- `ACTIVE_INTEGRATIONS_INFO`: CLIENT_ACTIVE_INTEGRATIONS_INFO = 63
- `MYTS_AVATAR`: CLIENT_MYTS_AVATAR = 64
- `SIGNED_BADGES`: CLIENT_SIGNED_BADGES = 65
- `PERMISSION_HINTS`: CLIENT_PERMISSION_HINTS = 66
- `USER_TAG`: CLIENT_USER_TAG = 67
- `ENDMARKER_RARE`: CLIENT_ENDMARKER_RARE = 68
- `HW_ID`: CLIENT_HW_ID = 127
- `static ClientPropertiesRare fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ClientType

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ClientType`

enum ClientType from teamspeak/public_rare_definitions.h.

- `NORMAL`: ClientType_NORMAL = 0
- `SERVERQUERY`: ClientType_SERVERQUERY = 1
- `static ClientType fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## CodecEncryptionMode

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.CodecEncryptionMode`

enum CodecEncryptionMode from teamspeak/public_definitions.h.

- `PER_CHANNEL`: CODEC_ENCRYPTION_PER_CHANNEL = 0
- `FORCED_OFF`: CODEC_ENCRYPTION_FORCED_OFF = 1
- `FORCED_ON`: CODEC_ENCRYPTION_FORCED_ON = 2
- `static CodecEncryptionMode fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## CodecType

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.CodecType`

enum CodecType from teamspeak/public_definitions.h.

- `SPEEX_NARROWBAND`: CODEC_SPEEX_NARROWBAND = 0
- `SPEEX_WIDEBAND`: CODEC_SPEEX_WIDEBAND = 1
- `SPEEX_ULTRAWIDEBAND`: CODEC_SPEEX_ULTRAWIDEBAND = 2
- `CELT_MONO`: CODEC_CELT_MONO = 3
- `OPUS_VOICE`: CODEC_OPUS_VOICE = 4
- `OPUS_MUSIC`: CODEC_OPUS_MUSIC = 5
- `static CodecType fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## CommandLinePropertiesRare

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.CommandLinePropertiesRare`

enum CommandLinePropertiesRare from teamspeak/public_rare_definitions.h.

- `CREATE_DEFAULT_VIRTUALSERVER`: COMMANDLINE_CREATE_DEFAULT_VIRTUALSERVER = 0
- `MACHINE_ID`: COMMANDLINE_MACHINE_ID = 1
- `DEFAULT_VOICE_PORT`: COMMANDLINE_DEFAULT_VOICE_PORT = 2
- `VOICE_IP`: COMMANDLINE_VOICE_IP = 3
- `THREADS_VOICE_UDP`: COMMANDLINE_THREADS_VOICE_UDP = 4
- `LICENSEPATH`: COMMANDLINE_LICENSEPATH = 5
- `YAMLFILE`: COMMANDLINE_YAMLFILE = 6
- `FILETRANSFER_PORT`: COMMANDLINE_FILETRANSFER_PORT = 7
- `FILETRANSFER_IP`: COMMANDLINE_FILETRANSFER_IP = 8
- `QUERY_PORT`: COMMANDLINE_QUERY_PORT = 9
- `QUERY_IP`: COMMANDLINE_QUERY_IP = 10
- `QUERY_IP_ALLOWLIST`: COMMANDLINE_QUERY_IP_ALLOWLIST = 11
- `QUERY_IP_DENYLIST`: COMMANDLINE_QUERY_IP_DENYLIST = 12
- `CLEAR_DATABASE`: COMMANDLINE_CLEAR_DATABASE = 13
- `SERVERADMIN_PASSWORD`: COMMANDLINE_SERVERADMIN_PASSWORD = 14
- `DBPLUGIN`: COMMANDLINE_DBPLUGIN = 15
- `DBPLUGINPARAMETER`: COMMANDLINE_DBPLUGINPARAMETER = 16
- `DBSQLPATH`: COMMANDLINE_DBSQLPATH = 17
- `DBSQLCREATEPATH`: COMMANDLINE_DBSQLCREATEPATH = 18
- `DBCONNECTIONS`: COMMANDLINE_DBCONNECTIONS = 19
- `LOGPATH`: COMMANDLINE_LOGPATH = 20
- `CREATEINIFILE`: COMMANDLINE_CREATEINIFILE = 21
- `INIFILE`: COMMANDLINE_INIFILE = 22
- `LOGQUERYCOMMANDS`: COMMANDLINE_LOGQUERYCOMMANDS = 23
- `DBCLIENTKEEPDAYS`: COMMANDLINE_DBCLIENTKEEPDAYS = 24
- `NO_PERMISSION_UPDATE`: COMMANDLINE_NO_PERMISSION_UPDATE = 25
- `OPEN_WIN_CONSOLE`: COMMANDLINE_OPEN_WIN_CONSOLE = 26
- `NO_PASSWORD_DIALOG`: COMMANDLINE_NO_PASSWORD_DIALOG = 27
- `LOGAPPEND`: COMMANDLINE_LOGAPPEND = 28
- `QUERY_SKIPBRUTEFORCECHECK`: COMMANDLINE_QUERY_SKIPBRUTEFORCECHECK = 29
- `QUERY_BUFFER_MB`: COMMANDLINE_QUERY_BUFFER_MB = 30
- `HTTP_PROXY`: COMMANDLINE_HTTP_PROXY = 31
- `LICENSE_ACCEPTED`: COMMANDLINE_LICENSE_ACCEPTED = 32
- `SERVERQUERYDOCS_PATH`: COMMANDLINE_SERVERQUERYDOCS_PATH = 33
- `QUERY_SSH_IP`: COMMANDLINE_QUERY_SSH_IP = 34
- `QUERY_SSH_PORT`: COMMANDLINE_QUERY_SSH_PORT = 35
- `QUERY_PROTOCOLS`: COMMANDLINE_QUERY_PROTOCOLS = 36
- `QUERY_SSH_RSA_HOST_KEY`: COMMANDLINE_QUERY_SSH_RSA_HOST_KEY = 37
- `QUERY_TIMEOUT`: COMMANDLINE_QUERY_TIMEOUT = 38
- `VERSION`: COMMANDLINE_VERSION = 39
- `CRASHDUMPSPATH`: COMMANDLINE_CRASHDUMPSPATH = 40
- `DAEMON`: COMMANDLINE_DAEMON = 41
- `PID_FILE`: COMMANDLINE_PID_FILE = 42
- `HINTS_ENABLED`: COMMANDLINE_HINTS_ENABLED = 43
- `QUERY_HTTP_IP`: COMMANDLINE_QUERY_HTTP_IP = 44
- `QUERY_HTTP_PORT`: COMMANDLINE_QUERY_HTTP_PORT = 45
- `QUERY_HTTPS_IP`: COMMANDLINE_QUERY_HTTPS_IP = 46
- `QUERY_HTTPS_PORT`: COMMANDLINE_QUERY_HTTPS_PORT = 47
- `QUERY_HTTPS_CERTIFICATE_FILE`: COMMANDLINE_QUERY_HTTPS_CERTIFICATE_FILE = 48
- `QUERY_HTTPS_PRIVATE_KEY_FILE`: COMMANDLINE_QUERY_HTTPS_PRIVATE_KEY_FILE = 49
- `QUERY_POOL_SIZE`: COMMANDLINE_QUERY_POOL_SIZE = 50
- `MMDBPATH`: COMMANDLINE_MMDBPATH = 51
- `LOGQUERYTIMINGINTERVAL`: COMMANDLINE_LOGQUERYTIMINGINTERVAL = 52
- `EVENT_TO_DB_LOGGING`: COMMANDLINE_EVENT_TO_DB_LOGGING = 53
- `ADMINISTRATIVE_DOMAIN`: COMMANDLINE_ADMINISTRATIVE_DOMAIN = 54
- `WEBRTC_SERVER_ENABLED`: COMMANDLINE_WEBRTC_SERVER_ENABLED = 55
- `NOTHING`: COMMANDLINE_NOTHING = 0
- `ENDMARKER_RARE`: COMMANDLINE_ENDMARKER_RARE = 1
- `static CommandLinePropertiesRare fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ConnectStatus

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ConnectStatus`

enum ConnectStatus from teamspeak/public_definitions.h.

- `DISCONNECTED`: STATUS_DISCONNECTED = 0
- `CONNECTING`: STATUS_CONNECTING = 1
- `CONNECTED`: STATUS_CONNECTED = 2
- `CONNECTION_ESTABLISHING`: STATUS_CONNECTION_ESTABLISHING = 3
- `CONNECTION_ESTABLISHED`: STATUS_CONNECTION_ESTABLISHED = 4
- `static ConnectStatus fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ConnectionProperties

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ConnectionProperties`

enum ConnectionProperties from teamspeak/public_definitions.h.

- `PING`: CONNECTION_PING = 0
- `PING_DEVIATION`: CONNECTION_PING_DEVIATION = 1
- `CONNECTED_TIME`: CONNECTION_CONNECTED_TIME = 2
- `IDLE_TIME`: CONNECTION_IDLE_TIME = 3
- `CLIENT_IP`: CONNECTION_CLIENT_IP = 4
- `CLIENT_PORT`: CONNECTION_CLIENT_PORT = 5
- `SERVER_IP`: CONNECTION_SERVER_IP = 6
- `SERVER_PORT`: CONNECTION_SERVER_PORT = 7
- `PACKETS_SENT_SPEECH`: CONNECTION_PACKETS_SENT_SPEECH = 8
- `PACKETS_SENT_KEEPALIVE`: CONNECTION_PACKETS_SENT_KEEPALIVE = 9
- `PACKETS_SENT_CONTROL`: CONNECTION_PACKETS_SENT_CONTROL = 10
- `PACKETS_SENT_TOTAL`: CONNECTION_PACKETS_SENT_TOTAL = 11
- `BYTES_SENT_SPEECH`: CONNECTION_BYTES_SENT_SPEECH = 12
- `BYTES_SENT_KEEPALIVE`: CONNECTION_BYTES_SENT_KEEPALIVE = 13
- `BYTES_SENT_CONTROL`: CONNECTION_BYTES_SENT_CONTROL = 14
- `BYTES_SENT_TOTAL`: CONNECTION_BYTES_SENT_TOTAL = 15
- `PACKETS_RECEIVED_SPEECH`: CONNECTION_PACKETS_RECEIVED_SPEECH = 16
- `PACKETS_RECEIVED_KEEPALIVE`: CONNECTION_PACKETS_RECEIVED_KEEPALIVE = 17
- `PACKETS_RECEIVED_CONTROL`: CONNECTION_PACKETS_RECEIVED_CONTROL = 18
- `PACKETS_RECEIVED_TOTAL`: CONNECTION_PACKETS_RECEIVED_TOTAL = 19
- `BYTES_RECEIVED_SPEECH`: CONNECTION_BYTES_RECEIVED_SPEECH = 20
- `BYTES_RECEIVED_KEEPALIVE`: CONNECTION_BYTES_RECEIVED_KEEPALIVE = 21
- `BYTES_RECEIVED_CONTROL`: CONNECTION_BYTES_RECEIVED_CONTROL = 22
- `BYTES_RECEIVED_TOTAL`: CONNECTION_BYTES_RECEIVED_TOTAL = 23
- `PACKETLOSS_SPEECH`: CONNECTION_PACKETLOSS_SPEECH = 24
- `PACKETLOSS_KEEPALIVE`: CONNECTION_PACKETLOSS_KEEPALIVE = 25
- `PACKETLOSS_CONTROL`: CONNECTION_PACKETLOSS_CONTROL = 26
- `PACKETLOSS_TOTAL`: CONNECTION_PACKETLOSS_TOTAL = 27
- `SERVER2CLIENT_PACKETLOSS_SPEECH`: CONNECTION_SERVER2CLIENT_PACKETLOSS_SPEECH = 28
- `SERVER2CLIENT_PACKETLOSS_KEEPALIVE`: CONNECTION_SERVER2CLIENT_PACKETLOSS_KEEPALIVE = 29
- `SERVER2CLIENT_PACKETLOSS_CONTROL`: CONNECTION_SERVER2CLIENT_PACKETLOSS_CONTROL = 30
- `SERVER2CLIENT_PACKETLOSS_TOTAL`: CONNECTION_SERVER2CLIENT_PACKETLOSS_TOTAL = 31
- `CLIENT2SERVER_PACKETLOSS_SPEECH`: CONNECTION_CLIENT2SERVER_PACKETLOSS_SPEECH = 32
- `CLIENT2SERVER_PACKETLOSS_KEEPALIVE`: CONNECTION_CLIENT2SERVER_PACKETLOSS_KEEPALIVE = 33
- `CLIENT2SERVER_PACKETLOSS_CONTROL`: CONNECTION_CLIENT2SERVER_PACKETLOSS_CONTROL = 34
- `CLIENT2SERVER_PACKETLOSS_TOTAL`: CONNECTION_CLIENT2SERVER_PACKETLOSS_TOTAL = 35
- `BANDWIDTH_SENT_LAST_SECOND_SPEECH`: CONNECTION_BANDWIDTH_SENT_LAST_SECOND_SPEECH = 36
- `BANDWIDTH_SENT_LAST_SECOND_KEEPALIVE`: CONNECTION_BANDWIDTH_SENT_LAST_SECOND_KEEPALIVE = 37
- `BANDWIDTH_SENT_LAST_SECOND_CONTROL`: CONNECTION_BANDWIDTH_SENT_LAST_SECOND_CONTROL = 38
- `BANDWIDTH_SENT_LAST_SECOND_TOTAL`: CONNECTION_BANDWIDTH_SENT_LAST_SECOND_TOTAL = 39
- `BANDWIDTH_SENT_LAST_MINUTE_SPEECH`: CONNECTION_BANDWIDTH_SENT_LAST_MINUTE_SPEECH = 40
- `BANDWIDTH_SENT_LAST_MINUTE_KEEPALIVE`: CONNECTION_BANDWIDTH_SENT_LAST_MINUTE_KEEPALIVE = 41
- `BANDWIDTH_SENT_LAST_MINUTE_CONTROL`: CONNECTION_BANDWIDTH_SENT_LAST_MINUTE_CONTROL = 42
- `BANDWIDTH_SENT_LAST_MINUTE_TOTAL`: CONNECTION_BANDWIDTH_SENT_LAST_MINUTE_TOTAL = 43
- `BANDWIDTH_RECEIVED_LAST_SECOND_SPEECH`: CONNECTION_BANDWIDTH_RECEIVED_LAST_SECOND_SPEECH = 44
- `BANDWIDTH_RECEIVED_LAST_SECOND_KEEPALIVE`: CONNECTION_BANDWIDTH_RECEIVED_LAST_SECOND_KEEPALIVE = 45
- `BANDWIDTH_RECEIVED_LAST_SECOND_CONTROL`: CONNECTION_BANDWIDTH_RECEIVED_LAST_SECOND_CONTROL = 46
- `BANDWIDTH_RECEIVED_LAST_SECOND_TOTAL`: CONNECTION_BANDWIDTH_RECEIVED_LAST_SECOND_TOTAL = 47
- `BANDWIDTH_RECEIVED_LAST_MINUTE_SPEECH`: CONNECTION_BANDWIDTH_RECEIVED_LAST_MINUTE_SPEECH = 48
- `BANDWIDTH_RECEIVED_LAST_MINUTE_KEEPALIVE`: CONNECTION_BANDWIDTH_RECEIVED_LAST_MINUTE_KEEPALIVE = 49
- `BANDWIDTH_RECEIVED_LAST_MINUTE_CONTROL`: CONNECTION_BANDWIDTH_RECEIVED_LAST_MINUTE_CONTROL = 50
- `BANDWIDTH_RECEIVED_LAST_MINUTE_TOTAL`: CONNECTION_BANDWIDTH_RECEIVED_LAST_MINUTE_TOTAL = 51
- `DUMMY_0`: CONNECTION_DUMMY_0 = 52
- `DUMMY_1`: CONNECTION_DUMMY_1 = 53
- `DUMMY_2`: CONNECTION_DUMMY_2 = 54
- `DUMMY_3`: CONNECTION_DUMMY_3 = 55
- `DUMMY_4`: CONNECTION_DUMMY_4 = 56
- `DUMMY_5`: CONNECTION_DUMMY_5 = 57
- `DUMMY_6`: CONNECTION_DUMMY_6 = 58
- `DUMMY_7`: CONNECTION_DUMMY_7 = 59
- `DUMMY_8`: CONNECTION_DUMMY_8 = 60
- `DUMMY_9`: CONNECTION_DUMMY_9 = 61
- `FILETRANSFER_BANDWIDTH_SENT`: CONNECTION_FILETRANSFER_BANDWIDTH_SENT = 62
- `FILETRANSFER_BANDWIDTH_RECEIVED`: CONNECTION_FILETRANSFER_BANDWIDTH_RECEIVED = 63
- `FILETRANSFER_BYTES_RECEIVED_TOTAL`: CONNECTION_FILETRANSFER_BYTES_RECEIVED_TOTAL = 64
- `FILETRANSFER_BYTES_SENT_TOTAL`: CONNECTION_FILETRANSFER_BYTES_SENT_TOTAL = 65
- `ENDMARKER`: CONNECTION_ENDMARKER = 66
- `static ConnectionProperties fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## FTAction

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.FTAction`

enum FTAction from teamspeak/public_definitions.h.

- `INIT_SERVER`: FT_INIT_SERVER = 0
- `INIT_CHANNEL`: FT_INIT_CHANNEL = 1
- `UPLOAD`: FT_UPLOAD = 2
- `DOWNLOAD`: FT_DOWNLOAD = 3
- `DELETE`: FT_DELETE = 4
- `CREATEDIR`: FT_CREATEDIR = 5
- `RENAME`: FT_RENAME = 6
- `FILELIST`: FT_FILELIST = 7
- `FILEINFO`: FT_FILEINFO = 8
- `static FTAction fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## FileTransferState

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.FileTransferState`

enum FileTransferState from teamspeak/public_definitions.h.

- `INITIALISING`: FILETRANSFER_INITIALISING = 0
- `ACTIVE`: FILETRANSFER_ACTIVE = 1
- `FINISHED`: FILETRANSFER_FINISHED = 2
- `static FileTransferState fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## FileTransferType

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.FileTransferType`

enum FileTransferType from teamspeak/public_definitions.h.

- `Directory`: FileListType_Directory = 0
- `File`: FileListType_File = 1
- `static FileTransferType fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## GroupShowNameTreeMode

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.GroupShowNameTreeMode`

enum GroupShowNameTreeMode from teamspeak/public_rare_definitions.h.

- `NONE`: GroupShowNameTreeMode_NONE = 0
- `BEFORE`: GroupShowNameTreeMode_BEFORE = 1
- `BEHIND`: GroupShowNameTreeMode_BEHIND = 2
- `static GroupShowNameTreeMode fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## GroupWhisperTargetMode

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.GroupWhisperTargetMode`

enum GroupWhisperTargetMode from teamspeak/public_definitions.h.

- `ALL`: GROUPWHISPERTARGETMODE_ALL = 0
- `CURRENTCHANNEL`: GROUPWHISPERTARGETMODE_CURRENTCHANNEL = 1
- `PARENTCHANNEL`: GROUPWHISPERTARGETMODE_PARENTCHANNEL = 2
- `ALLPARENTCHANNELS`: GROUPWHISPERTARGETMODE_ALLPARENTCHANNELS = 3
- `CHANNELFAMILY`: GROUPWHISPERTARGETMODE_CHANNELFAMILY = 4
- `ANCESTORCHANNELFAMILY`: GROUPWHISPERTARGETMODE_ANCESTORCHANNELFAMILY = 5
- `SUBCHANNELS`: GROUPWHISPERTARGETMODE_SUBCHANNELS = 6
- `ENDMARKER`: GROUPWHISPERTARGETMODE_ENDMARKER = 7
- `static GroupWhisperTargetMode fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## GroupWhisperType

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.GroupWhisperType`

enum GroupWhisperType from teamspeak/public_definitions.h.

- `SERVERGROUP`: GROUPWHISPERTYPE_SERVERGROUP = 0
- `CHANNELGROUP`: GROUPWHISPERTYPE_CHANNELGROUP = 1
- `CHANNELCOMMANDER`: GROUPWHISPERTYPE_CHANNELCOMMANDER = 2
- `ALLCLIENTS`: GROUPWHISPERTYPE_ALLCLIENTS = 3
- `ENDMARKER`: GROUPWHISPERTYPE_ENDMARKER = 4
- `static GroupWhisperType fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## HardwareInputStatus

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.HardwareInputStatus`

enum HardwareInputStatus from teamspeak/public_definitions.h.

- `DISABLED`: HARDWAREINPUT_DISABLED = 0
- `ENABLED`: HARDWAREINPUT_ENABLED = 1
- `static HardwareInputStatus fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## HardwareOutputStatus

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.HardwareOutputStatus`

enum HardwareOutputStatus from teamspeak/public_definitions.h.

- `DISABLED`: HARDWAREOUTPUT_DISABLED = 0
- `ENABLED`: HARDWAREOUTPUT_ENABLED = 1
- `static HardwareOutputStatus fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## HostBannerMode

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.HostBannerMode`

enum HostBannerMode from teamspeak/public_rare_definitions.h.

- `NO_ADJUST`: HostBannerMode_NO_ADJUST = 0
- `ADJUST_IGNORE_ASPECT`: HostBannerMode_ADJUST_IGNORE_ASPECT = 1
- `ADJUST_KEEP_ASPECT`: HostBannerMode_ADJUST_KEEP_ASPECT = 2
- `static HostBannerMode fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## HostMessageMode

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.HostMessageMode`

enum HostMessageMode from teamspeak/public_rare_definitions.h.

- `NONE`: HostMessageMode_NONE = 0
- `LOG`: HostMessageMode_LOG = 1
- `MODAL`: HostMessageMode_MODAL = 2
- `MODALQUIT`: HostMessageMode_MODALQUIT = 3
- `static HostMessageMode fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## InputDeactivationStatus

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.InputDeactivationStatus`

enum InputDeactivationStatus from teamspeak/public_definitions.h.

- `ACTIVE`: INPUT_ACTIVE = 0
- `DEACTIVATED`: INPUT_DEACTIVATED = 1
- `static InputDeactivationStatus fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## LicenseIssue

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.LicenseIssue`

enum LicenseIssue from teamspeak/public_rare_definitions.h.

- `Blacklisted`: Blacklisted = 0
- `Greylisted`: Greylisted = 1
- `static LicenseIssue fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## LocalTestMode

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.LocalTestMode`

enum LocalTestMode from teamspeak/public_definitions.h.

- `OFF`: TEST_MODE_OFF = 0
- `VOICE_LOCAL_ONLY`: TEST_MODE_VOICE_LOCAL_ONLY = 1
- `VOICE_LOCAL_AND_REMOTE`: TEST_MODE_VOICE_LOCAL_AND_REMOTE = 2
- `TALK_STATUS_CHANGES_ONLY`: TEST_MODE_TALK_STATUS_CHANGES_ONLY = 3
- `static LocalTestMode fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## LogLevel

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.LogLevel`

enum LogLevel from teamlog/logtypes.h.

- `CRITICAL`: LogLevel_CRITICAL = 0
- `ERROR`: LogLevel_ERROR = 1
- `WARNING`: LogLevel_WARNING = 2
- `DEBUG`: LogLevel_DEBUG = 3
- `INFO`: LogLevel_INFO = 4
- `DEVEL`: LogLevel_DEVEL = 5
- `static LogLevel fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## LogTypes

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.LogTypes`

enum LogTypes from teamlog/logtypes.h.

- `NONE`: LogType_NONE = 0
- `FILE`: LogType_FILE = 1
- `CONSOLE`: LogType_CONSOLE = 2
- `USERLOGGING`: LogType_USERLOGGING = 4
- `NO_NETLOGGING`: LogType_NO_NETLOGGING = 8
- `DATABASE`: LogType_DATABASE = 16
- `SYSLOG`: LogType_SYSLOG = 32
- `static LogTypes fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## MonoSoundDestination

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.MonoSoundDestination`

enum MonoSoundDestination from teamspeak/public_definitions.h.

- `ALL`: MONO_SOUND_DESTINATION_ALL = 0
- `FRONT_CENTER`: MONO_SOUND_DESTINATION_FRONT_CENTER = 1
- `FRONT_LEFT_AND_RIGHT`: MONO_SOUND_DESTINATION_FRONT_LEFT_AND_RIGHT = 2
- `static MonoSoundDestination fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## MuteInputStatus

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.MuteInputStatus`

enum MuteInputStatus from teamspeak/public_definitions.h.

- `NONE`: MUTEINPUT_NONE = 0
- `MUTED`: MUTEINPUT_MUTED = 1
- `static MuteInputStatus fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## MuteOutputStatus

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.MuteOutputStatus`

enum MuteOutputStatus from teamspeak/public_definitions.h.

- `NONE`: MUTEOUTPUT_NONE = 0
- `MUTED`: MUTEOUTPUT_MUTED = 1
- `static MuteOutputStatus fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## MytsDataUnsetFlags

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.MytsDataUnsetFlags`

enum MytsDataUnsetFlags from teamspeak/public_rare_definitions.h.

- `None`: MytsDataUnsetFlag_None = 0
- `Badges`: MytsDataUnsetFlag_Badges = 1
- `Avatar`: MytsDataUnsetFlag_Avatar = 2
- `All`: MytsDataUnsetFlag_All = 3
- `static MytsDataUnsetFlags fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## NativeEnum

`interface com.github.ozanaaslan.ts3jbridge.api.sdk.NativeEnum`

Implemented by every generated SDK enum.

- `int value()`: The numeric value in the C SDK.
- `String cName()`: The constant's name in the C SDK headers, e.g. STATUS_CONNECTED.

## PluginConfigureOffer

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.PluginConfigureOffer`

enum PluginConfigureOffer from plugin_definitions.h.

- `NO_CONFIGURE`: PLUGIN_OFFERS_NO_CONFIGURE = 0
- `CONFIGURE_NEW_THREAD`: PLUGIN_OFFERS_CONFIGURE_NEW_THREAD = 1
- `CONFIGURE_QT_THREAD`: PLUGIN_OFFERS_CONFIGURE_QT_THREAD = 2
- `static PluginConfigureOffer fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## PluginConnectTab

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.PluginConnectTab`

enum PluginConnectTab from plugin_definitions.h.

- `NEW`: PLUGIN_CONNECT_TAB_NEW = 0
- `CURRENT`: PLUGIN_CONNECT_TAB_CURRENT = 1
- `NEW_IF_CURRENT_CONNECTED`: PLUGIN_CONNECT_TAB_NEW_IF_CURRENT_CONNECTED = 2
- `static PluginConnectTab fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## PluginGuiProfile

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.PluginGuiProfile`

enum PluginGuiProfile from plugin_definitions.h.

- `SOUND_CAPTURE`: PLUGIN_GUI_SOUND_CAPTURE = 0
- `SOUND_PLAYBACK`: PLUGIN_GUI_SOUND_PLAYBACK = 1
- `HOTKEY`: PLUGIN_GUI_HOTKEY = 2
- `SOUNDPACK`: PLUGIN_GUI_SOUNDPACK = 3
- `IDENTITY`: PLUGIN_GUI_IDENTITY = 4
- `static PluginGuiProfile fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## PluginItemType

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.PluginItemType`

enum PluginItemType from plugin_definitions.h.

- `SERVER`: PLUGIN_SERVER = 0
- `CHANNEL`: PLUGIN_CHANNEL = 1
- `CLIENT`: PLUGIN_CLIENT = 2
- `static PluginItemType fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## PluginMenuType

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.PluginMenuType`

enum PluginMenuType from plugin_definitions.h.

- `GLOBAL`: PLUGIN_MENU_TYPE_GLOBAL = 0
- `CHANNEL`: PLUGIN_MENU_TYPE_CHANNEL = 1
- `CLIENT`: PLUGIN_MENU_TYPE_CLIENT = 2
- `static PluginMenuType fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## PluginMessageTarget

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.PluginMessageTarget`

enum PluginMessageTarget from plugin_definitions.h.

- `SERVER`: PLUGIN_MESSAGE_TARGET_SERVER = 0
- `CHANNEL`: PLUGIN_MESSAGE_TARGET_CHANNEL = 1
- `static PluginMessageTarget fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## PluginTargetMode

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.PluginTargetMode`

enum PluginTargetMode from teamspeak/public_rare_definitions.h.

- `CURRENT_CHANNEL`: PluginCommandTarget_CURRENT_CHANNEL = 0
- `SERVER`: PluginCommandTarget_SERVER = 1
- `CLIENT`: PluginCommandTarget_CLIENT = 2
- `CURRENT_CHANNEL_SUBSCRIBED_CLIENTS`: PluginCommandTarget_CURRENT_CHANNEL_SUBSCRIBED_CLIENTS = 3
- `MAX`: PluginCommandTarget_MAX = 4
- `static PluginTargetMode fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## Protocol_Encryption_Cipher

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.Protocol_Encryption_Cipher`

enum Protocol_Encryption_Cipher from teamspeak/public_definitions.h.

- `AES_128`: AES_128 = 0
- `AES_256`: AES_256 = 1
- `PROTOCOL_ENCRYPTION_CIPHER_END_MARKER`: PROTOCOL_ENCRYPTION_CIPHER_END_MARKER = 2
- `static Protocol_Encryption_Cipher fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ReasonIdentifier

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ReasonIdentifier`

enum ReasonIdentifier from teamspeak/public_definitions.h.

- `NONE`: REASON_NONE = 0
- `MOVED`: REASON_MOVED = 1
- `SUBSCRIPTION`: REASON_SUBSCRIPTION = 2
- `LOST_CONNECTION`: REASON_LOST_CONNECTION = 3
- `KICK_CHANNEL`: REASON_KICK_CHANNEL = 4
- `KICK_SERVER`: REASON_KICK_SERVER = 5
- `KICK_SERVER_BAN`: REASON_KICK_SERVER_BAN = 6
- `SERVERSTOP`: REASON_SERVERSTOP = 7
- `CLIENTDISCONNECT`: REASON_CLIENTDISCONNECT = 8
- `CHANNELUPDATE`: REASON_CHANNELUPDATE = 9
- `CHANNELEDIT`: REASON_CHANNELEDIT = 10
- `CLIENTDISCONNECT_SERVER_SHUTDOWN`: REASON_CLIENTDISCONNECT_SERVER_SHUTDOWN = 11
- `static ReasonIdentifier fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## SecuritySaltOptions

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.SecuritySaltOptions`

enum SecuritySaltOptions from teamspeak/public_definitions.h.

- `NICKNAME`: SECURITY_SALT_CHECK_NICKNAME = 1
- `META_DATA`: SECURITY_SALT_CHECK_META_DATA = 2
- `static SecuritySaltOptions fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## ServerInstancePropertiesRare

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.ServerInstancePropertiesRare`

enum ServerInstancePropertiesRare from teamspeak/public_rare_definitions.h.

- `DATABASE_VERSION`: SERVERINSTANCE_DATABASE_VERSION = 0
- `FILETRANSFER_PORT`: SERVERINSTANCE_FILETRANSFER_PORT = 1
- `SERVER_ENTROPY`: SERVERINSTANCE_SERVER_ENTROPY = 2
- `MONTHLY_TIMESTAMP`: SERVERINSTANCE_MONTHLY_TIMESTAMP = 3
- `MAX_DOWNLOAD_TOTAL_BANDWIDTH`: SERVERINSTANCE_MAX_DOWNLOAD_TOTAL_BANDWIDTH = 4
- `MAX_UPLOAD_TOTAL_BANDWIDTH`: SERVERINSTANCE_MAX_UPLOAD_TOTAL_BANDWIDTH = 5
- `GUEST_SERVERQUERY_GROUP`: SERVERINSTANCE_GUEST_SERVERQUERY_GROUP = 6
- `SERVERQUERY_FLOOD_COMMANDS`: SERVERINSTANCE_SERVERQUERY_FLOOD_COMMANDS = 7
- `SERVERQUERY_FLOOD_TIME`: SERVERINSTANCE_SERVERQUERY_FLOOD_TIME = 8
- `SERVERQUERY_BAN_TIME`: SERVERINSTANCE_SERVERQUERY_BAN_TIME = 9
- `TEMPLATE_SERVERADMIN_GROUP`: SERVERINSTANCE_TEMPLATE_SERVERADMIN_GROUP = 10
- `TEMPLATE_SERVERDEFAULT_GROUP`: SERVERINSTANCE_TEMPLATE_SERVERDEFAULT_GROUP = 11
- `TEMPLATE_CHANNELADMIN_GROUP`: SERVERINSTANCE_TEMPLATE_CHANNELADMIN_GROUP = 12
- `TEMPLATE_CHANNELDEFAULT_GROUP`: SERVERINSTANCE_TEMPLATE_CHANNELDEFAULT_GROUP = 13
- `PERMISSIONS_VERSION`: SERVERINSTANCE_PERMISSIONS_VERSION = 14
- `PENDING_CONNECTIONS_PER_IP`: SERVERINSTANCE_PENDING_CONNECTIONS_PER_IP = 15
- `SERVERQUERY_MAX_CONNECTIONS_PER_IP`: SERVERINSTANCE_SERVERQUERY_MAX_CONNECTIONS_PER_IP = 16
- `MAX_HOMEBASES`: SERVERINSTANCE_MAX_HOMEBASES = 17
- `ENDMARKER_RARE`: SERVERINSTANCE_ENDMARKER_RARE = 18
- `static ServerInstancePropertiesRare fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## TalkStatus

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.TalkStatus`

enum TalkStatus from teamspeak/public_definitions.h.

- `NOT_TALKING`: STATUS_NOT_TALKING = 0
- `TALKING`: STATUS_TALKING = 1
- `TALKING_WHILE_DISABLED`: STATUS_TALKING_WHILE_DISABLED = 2
- `static TalkStatus fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## TeamSpeakException

`class com.github.ozanaaslan.ts3jbridge.api.sdk.TeamSpeakException`

A TeamSpeak client function returned an error code.

- `int errorCode()`: One of the Ts3Errors constants.
- `String errorName()`
- `String function()`: The TS3Functions entry that failed.

## TextMessageTargetMode

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.TextMessageTargetMode`

enum TextMessageTargetMode from teamspeak/public_definitions.h.

- `CLIENT`: TextMessageTarget_CLIENT = 1
- `CHANNEL`: TextMessageTarget_CHANNEL = 2
- `SERVER`: TextMessageTarget_SERVER = 3
- `MAX`: TextMessageTarget_MAX = 4
- `static TextMessageTargetMode fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## Ts3Errors

`class com.github.ozanaaslan.ts3jbridge.api.sdk.Ts3Errors`

TeamSpeak error codes (public_errors.h and public_errors_rare.h).

- `int ERROR_ok`
- `int ERROR_undefined`
- `int ERROR_not_implemented`
- `int ERROR_ok_no_update`
- `int ERROR_dont_notify`
- `int ERROR_lib_time_limit_reached`
- `int ERROR_out_of_memory`
- `int ERROR_canceled`
- `int ERROR_command_not_found`
- `int ERROR_unable_to_bind_network_port`
- `int ERROR_no_network_port_available`
- `int ERROR_port_already_in_use`
- `int ERROR_client_invalid_id`
- `int ERROR_client_nickname_inuse`
- `int ERROR_client_protocol_limit_reached`
- `int ERROR_client_invalid_type`
- `int ERROR_client_already_subscribed`
- `int ERROR_client_not_logged_in`
- `int ERROR_client_could_not_validate_identity`
- `int ERROR_client_invalid_password`
- `int ERROR_client_version_outdated`
- `int ERROR_client_is_flooding`
- `int ERROR_client_hacked`
- `int ERROR_client_cannot_verify_now`
- `int ERROR_client_login_not_permitted`
- `int ERROR_client_not_subscribed`
- `int ERROR_channel_invalid_id`
- `int ERROR_channel_protocol_limit_reached`
- `int ERROR_channel_already_in`
- `int ERROR_channel_name_inuse`
- `int ERROR_channel_not_empty`
- `int ERROR_channel_can_not_delete_default`
- `int ERROR_channel_default_require_permanent`
- `int ERROR_channel_invalid_flags`
- `int ERROR_channel_parent_not_permanent`
- `int ERROR_channel_maxclients_reached`
- `int ERROR_channel_maxfamily_reached`
- `int ERROR_channel_invalid_order`
- `int ERROR_channel_no_filetransfer_supported`
- `int ERROR_channel_invalid_password`
- `int ERROR_channel_invalid_security_hash`
- `int ERROR_server_invalid_id`
- `int ERROR_server_running`
- `int ERROR_server_is_shutting_down`
- `int ERROR_server_maxclients_reached`
- `int ERROR_server_invalid_password`
- `int ERROR_server_is_virtual`
- `int ERROR_server_is_not_running`
- `int ERROR_server_is_booting`
- `int ERROR_server_status_invalid`
- `int ERROR_server_version_outdated`
- `int ERROR_server_duplicate_running`
- `int ERROR_parameter_quote`
- `int ERROR_parameter_invalid_count`
- `int ERROR_parameter_invalid`
- `int ERROR_parameter_not_found`
- `int ERROR_parameter_convert`
- `int ERROR_parameter_invalid_size`
- `int ERROR_parameter_missing`
- `int ERROR_parameter_checksum`
- `int ERROR_vs_critical`
- `int ERROR_connection_lost`
- `int ERROR_not_connected`
- `int ERROR_no_cached_connection_info`
- `int ERROR_currently_not_possible`
- `int ERROR_failed_connection_initialisation`
- `int ERROR_could_not_resolve_hostname`
- `int ERROR_invalid_server_connection_handler_id`
- `int ERROR_could_not_initialise_input_manager`
- `int ERROR_clientlibrary_not_initialised`
- `int ERROR_serverlibrary_not_initialised`
- `int ERROR_whisper_too_many_targets`
- `int ERROR_whisper_no_targets`
- `int ERROR_connection_ip_protocol_missing`
- `int ERROR_handshake_failed`
- `int ERROR_illegal_server_license`
- `int ERROR_file_invalid_name`
- `int ERROR_file_invalid_permissions`
- `int ERROR_file_already_exists`
- `int ERROR_file_not_found`
- `int ERROR_file_io_error`
- `int ERROR_file_invalid_transfer_id`
- `int ERROR_file_invalid_path`
- `int ERROR_file_no_files_available`
- `int ERROR_file_overwrite_excludes_resume`
- `int ERROR_file_invalid_size`
- `int ERROR_file_already_in_use`
- `int ERROR_file_could_not_open_connection`
- `int ERROR_file_no_space_left_on_device`
- `int ERROR_file_exceeds_file_system_maximum_size`
- `int ERROR_file_transfer_connection_timeout`
- `int ERROR_file_connection_lost`
- `int ERROR_file_exceeds_supplied_size`
- `int ERROR_file_transfer_complete`
- `int ERROR_file_transfer_canceled`
- `int ERROR_file_transfer_interrupted`
- `int ERROR_file_transfer_server_quota_exceeded`
- `int ERROR_file_transfer_client_quota_exceeded`
- `int ERROR_file_transfer_reset`
- `int ERROR_file_transfer_limit_reached`
- `int ERROR_file_invalid_storage_class`
- `int ERROR_file_invalid_dimension`
- `int ERROR_file_transfer_channel_quota_exceeded`
- `int ERROR_sound_preprocessor_disabled`
- `int ERROR_sound_internal_preprocessor`
- `int ERROR_sound_internal_encoder`
- `int ERROR_sound_internal_playback`
- `int ERROR_sound_no_capture_device_available`
- `int ERROR_sound_no_playback_device_available`
- `int ERROR_sound_could_not_open_capture_device`
- `int ERROR_sound_could_not_open_playback_device`
- `int ERROR_sound_handler_has_device`
- `int ERROR_sound_invalid_capture_device`
- `int ERROR_sound_invalid_playback_device`
- `int ERROR_sound_invalid_wave`
- `int ERROR_sound_unsupported_wave`
- `int ERROR_sound_open_wave`
- `int ERROR_sound_internal_capture`
- `int ERROR_sound_device_in_use`
- `int ERROR_sound_device_already_registerred`
- `int ERROR_sound_unknown_device`
- `int ERROR_sound_unsupported_frequency`
- `int ERROR_sound_invalid_channel_count`
- `int ERROR_sound_read_wave`
- `int ERROR_sound_need_more_data`
- `int ERROR_sound_device_busy`
- `int ERROR_sound_no_data`
- `int ERROR_sound_channel_mask_mismatch`
- `int ERROR_permissions_client_insufficient`
- `int ERROR_permissions`
- `int ERROR_accounting_virtualserver_limit_reached`
- `int ERROR_accounting_slot_limit_reached`
- `int ERROR_accounting_license_file_not_found`
- `int ERROR_accounting_license_date_not_ok`
- `int ERROR_accounting_unable_to_connect_to_server`
- `int ERROR_accounting_unknown_error`
- `int ERROR_accounting_server_error`
- `int ERROR_accounting_instance_limit_reached`
- `int ERROR_accounting_instance_check_error`
- `int ERROR_accounting_license_file_invalid`
- `int ERROR_accounting_running_elsewhere`
- `int ERROR_accounting_instance_duplicated`
- `int ERROR_accounting_already_started`
- `int ERROR_accounting_not_started`
- `int ERROR_accounting_to_many_starts`
- `int ERROR_provisioning_invalid_password`
- `int ERROR_provisioning_invalid_request`
- `int ERROR_provisioning_no_slots_available`
- `int ERROR_provisioning_pool_missing`
- `int ERROR_provisioning_pool_unknown`
- `int ERROR_provisioning_unknown_ip_location`
- `int ERROR_provisioning_internal_tries_exceeded`
- `int ERROR_provisioning_too_many_slots_requested`
- `int ERROR_provisioning_too_many_reserved`
- `int ERROR_provisioning_could_not_connect`
- `int ERROR_provisioning_auth_server_not_connected`
- `int ERROR_provisioning_auth_data_too_large`
- `int ERROR_provisioning_already_initialized`
- `int ERROR_provisioning_not_initialized`
- `int ERROR_provisioning_connecting`
- `int ERROR_provisioning_already_connected`
- `int ERROR_provisioning_not_connected`
- `int ERROR_provisioning_io_error`
- `int ERROR_provisioning_invalid_timeout`
- `int ERROR_provisioning_ts3server_not_found`
- `int ERROR_provisioning_no_permission`
- `int ERROR_client_too_many_clones_connected`
- `int ERROR_client_is_online`
- `int ERROR_channel_is_private_channel`
- `int ERROR_database`
- `int ERROR_database_empty_result`
- `int ERROR_database_duplicate_entry`
- `int ERROR_database_no_modifications`
- `int ERROR_database_constraint`
- `int ERROR_database_reinvoke`
- `int ERROR_permission_invalid_group_id`
- `int ERROR_permission_duplicate_entry`
- `int ERROR_permission_invalid_perm_id`
- `int ERROR_permission_empty_result`
- `int ERROR_permission_default_group_forbidden`
- `int ERROR_permission_invalid_size`
- `int ERROR_permission_invalid_value`
- `int ERROR_permissions_group_not_empty`
- `int ERROR_permissions_insufficient_group_power`
- `int ERROR_permissions_insufficient_permission_power`
- `int ERROR_permission_template_group_is_used`
- `int ERROR_permission_used_by_integration`
- `int ERROR_server_deployment_active`
- `int ERROR_server_unable_to_stop_own_server`
- `int ERROR_server_wrong_machineid`
- `int ERROR_server_modal_quit`
- `int ERROR_server_time_difference_too_large`
- `int ERROR_server_blacklisted`
- `int ERROR_server_shutdown`
- `int ERROR_message_invalid_id`
- `int ERROR_ban_invalid_id`
- `int ERROR_connect_failed_banned`
- `int ERROR_rename_failed_banned`
- `int ERROR_ban_flooding`
- `int ERROR_tts_unable_to_initialize`
- `int ERROR_privilege_key_invalid`
- `int ERROR_voip_pjsua`
- `int ERROR_voip_already_initialized`
- `int ERROR_voip_too_many_accounts`
- `int ERROR_voip_invalid_account`
- `int ERROR_voip_internal_error`
- `int ERROR_voip_invalid_connectionId`
- `int ERROR_voip_cannot_answer_initiated_call`
- `int ERROR_voip_not_initialized`
- `int ERROR_invalid_mytsid_data`
- `int ERROR_invalid_integration`
- `int ERROR_mytsid_needed`
- `int ERROR_ed25519_rng_fail`
- `int ERROR_ed25519_signature_invalid`
- `int ERROR_ed25519_invalid_key`
- `int ERROR_ed25519_unable_to_create_valid_key`
- `int ERROR_ed25519_out_of_memory`
- `int ERROR_ed25519_exists`
- `int ERROR_ed25519_read_beyond_eof`
- `int ERROR_ed25519_write_beyond_eof`
- `int ERROR_ed25519_version`
- `int ERROR_ed25519_invalid`
- `int ERROR_ed25519_invalid_date`
- `int ERROR_ed25519_unauthorized`
- `int ERROR_ed25519_invalid_type`
- `int ERROR_ed25519_address_nomatch`
- `int ERROR_ed25519_not_valid_yet`
- `int ERROR_ed25519_expired`
- `int ERROR_ed25519_index_out_of_range`
- `int ERROR_ed25519_invalid_size`
- `int ERROR_apikey_outofscope`
- `int ERROR_apikey_crypto_error`
- `int ERROR_apikey_invalid`
- `int ERROR_apikey_invalid_id`
- `int ERROR_apikey_missing`
- `int ERROR_homebase_no_slots_available`
- `static String name(int code)`: The SDK name of an error code, e.g. ERROR_client_invalid_id, or ERROR_0x.... if unknown.

## Ts3Functions

`interface com.github.ozanaaslan.ts3jbridge.api.sdk.Ts3Functions`

Every function the TeamSpeak 3 client offers to plugins (struct TS3Functions), 1:1.
 Conventions: Functions returning a TeamSpeak error code throw TeamSpeakException instead. C output pointers become the return value; several outputs become a ...Result record. uint64 values (connection, channel, database IDs) are Java longs; use Long.toUnsignedString(long) to print them. anyID values are ints. ID arrays are passed without the terminating 0; lengths and buffer sizes are filled in automatically. size_t flag parameters take the NativeEnum.value() of a property enum, e.g. ClientProperties.NICKNAME.value(). returnCode parameters may be null. Not available here: freeMemory, getBookmarkList, getHotkeyFromKeyword.

- `String getClientLibVersion()`: unsigned int getClientLibVersion(char** result)
- `long getClientLibVersionNumber()`: unsigned int getClientLibVersionNumber(uint64* result)
- `long spawnNewServerConnectionHandler(int port)`: unsigned int spawnNewServerConnectionHandler(int port, uint64* result)
- `void destroyServerConnectionHandler(long serverConnectionHandlerID)`: unsigned int destroyServerConnectionHandler(uint64 serverConnectionHandlerID)
- `String getErrorMessage(int errorCode)`: unsigned int getErrorMessage(unsigned int errorCode, char** error)
- `void logMessage(String logMessage, LogLevel severity, String channel, long logID)`: unsigned int logMessage(const char* logMessage, enum LogLevel severity, const char* channel, uint64 logID)
- `String[][] getPlaybackDeviceList(String modeID)`: unsigned int getPlaybackDeviceList(const char* modeID, char**** result)
- `String[] getPlaybackModeList()`: unsigned int getPlaybackModeList(char*** result)
- `String[][] getCaptureDeviceList(String modeID)`: unsigned int getCaptureDeviceList(const char* modeID, char**** result)
- `String[] getCaptureModeList()`: unsigned int getCaptureModeList(char*** result)
- `String[] getDefaultPlaybackDevice(String modeID)`: unsigned int getDefaultPlaybackDevice(const char* modeID, char*** result)
- `String getDefaultPlayBackMode()`: unsigned int getDefaultPlayBackMode(char** result)
- `String[] getDefaultCaptureDevice(String modeID)`: unsigned int getDefaultCaptureDevice(const char* modeID, char*** result)
- `String getDefaultCaptureMode()`: unsigned int getDefaultCaptureMode(char** result)
- `void openPlaybackDevice(long serverConnectionHandlerID, String modeID, String playbackDevice)`: unsigned int openPlaybackDevice(uint64 serverConnectionHandlerID, const char* modeID, const char* playbackDevice)
- `void openCaptureDevice(long serverConnectionHandlerID, String modeID, String captureDevice)`: unsigned int openCaptureDevice(uint64 serverConnectionHandlerID, const char* modeID, const char* captureDevice)
- `GetCurrentPlaybackDeviceNameResult getCurrentPlaybackDeviceName(long serverConnectionHandlerID)`: unsigned int getCurrentPlaybackDeviceName(uint64 serverConnectionHandlerID, char** result, int* isDefault)
- `String getCurrentPlayBackMode(long serverConnectionHandlerID)`: unsigned int getCurrentPlayBackMode(uint64 serverConnectionHandlerID, char** result)
- `GetCurrentCaptureDeviceNameResult getCurrentCaptureDeviceName(long serverConnectionHandlerID)`: unsigned int getCurrentCaptureDeviceName(uint64 serverConnectionHandlerID, char** result, int* isDefault)
- `String getCurrentCaptureMode(long serverConnectionHandlerID)`: unsigned int getCurrentCaptureMode(uint64 serverConnectionHandlerID, char** result)
- `void initiateGracefulPlaybackShutdown(long serverConnectionHandlerID)`: unsigned int initiateGracefulPlaybackShutdown(uint64 serverConnectionHandlerID)
- `void closePlaybackDevice(long serverConnectionHandlerID)`: unsigned int closePlaybackDevice(uint64 serverConnectionHandlerID)
- `void closeCaptureDevice(long serverConnectionHandlerID)`: unsigned int closeCaptureDevice(uint64 serverConnectionHandlerID)
- `void activateCaptureDevice(long serverConnectionHandlerID)`: unsigned int activateCaptureDevice(uint64 serverConnectionHandlerID)
- `long playWaveFileHandle(long serverConnectionHandlerID, String path, int loop)`: unsigned int playWaveFileHandle(uint64 serverConnectionHandlerID, const char* path, int loop, uint64* waveHandle)
- `void pauseWaveFileHandle(long serverConnectionHandlerID, long waveHandle, int pause)`: unsigned int pauseWaveFileHandle(uint64 serverConnectionHandlerID, uint64 waveHandle, int pause)
- `void closeWaveFileHandle(long serverConnectionHandlerID, long waveHandle)`: unsigned int closeWaveFileHandle(uint64 serverConnectionHandlerID, uint64 waveHandle)
- `void playWaveFile(long serverConnectionHandlerID, String path)`: unsigned int playWaveFile(uint64 serverConnectionHandlerID, const char* path)
- `void registerCustomDevice(String deviceID, String deviceDisplayName, int capFrequency, int capChannels, int playFrequency, int playChannels)`: unsigned int registerCustomDevice(const char* deviceID, const char* deviceDisplayName, int capFrequency, int capChannels, int playFrequency, int playChannels)
- `void unregisterCustomDevice(String deviceID)`: unsigned int unregisterCustomDevice(const char* deviceID)
- `void processCustomCaptureData(String deviceName, short[] buffer, int samples)`: unsigned int processCustomCaptureData(const char* deviceName, const short* buffer, int samples)
- `void acquireCustomPlaybackData(String deviceName, short[] buffer, int samples)`: unsigned int acquireCustomPlaybackData(const char* deviceName, short* buffer, int samples)
- `float getPreProcessorInfoValueFloat(long serverConnectionHandlerID, String ident)`: unsigned int getPreProcessorInfoValueFloat(uint64 serverConnectionHandlerID, const char* ident, float* result)
- `String getPreProcessorConfigValue(long serverConnectionHandlerID, String ident)`: unsigned int getPreProcessorConfigValue(uint64 serverConnectionHandlerID, const char* ident, char** result)
- `void setPreProcessorConfigValue(long serverConnectionHandlerID, String ident, String value)`: unsigned int setPreProcessorConfigValue(uint64 serverConnectionHandlerID, const char* ident, const char* value)
- `String getEncodeConfigValue(long serverConnectionHandlerID, String ident)`: unsigned int getEncodeConfigValue(uint64 serverConnectionHandlerID, const char* ident, char** result)
- `float getPlaybackConfigValueAsFloat(long serverConnectionHandlerID, String ident)`: unsigned int getPlaybackConfigValueAsFloat(uint64 serverConnectionHandlerID, const char* ident, float* result)
- `void setPlaybackConfigValue(long serverConnectionHandlerID, String ident, String value)`: unsigned int setPlaybackConfigValue(uint64 serverConnectionHandlerID, const char* ident, const char* value)
- `void setClientVolumeModifier(long serverConnectionHandlerID, int clientID, float value)`: unsigned int setClientVolumeModifier(uint64 serverConnectionHandlerID, anyID clientID, float value)
- `void startVoiceRecording(long serverConnectionHandlerID)`: unsigned int startVoiceRecording(uint64 serverConnectionHandlerID)
- `void stopVoiceRecording(long serverConnectionHandlerID)`: unsigned int stopVoiceRecording(uint64 serverConnectionHandlerID)
- `void systemset3DListenerAttributes(long serverConnectionHandlerID, Vector3 position, Vector3 forward, Vector3 up)`: unsigned int systemset3DListenerAttributes(uint64 serverConnectionHandlerID, const TS3_VECTOR* position, const TS3_VECTOR* forward, const TS3_VECTOR* up)
- `void set3DWaveAttributes(long serverConnectionHandlerID, long waveHandle, Vector3 position)`: unsigned int set3DWaveAttributes(uint64 serverConnectionHandlerID, uint64 waveHandle, const TS3_VECTOR* position)
- `void systemset3DSettings(long serverConnectionHandlerID, float distanceFactor, float rolloffScale)`: unsigned int systemset3DSettings(uint64 serverConnectionHandlerID, float distanceFactor, float rolloffScale)
- `void channelset3DAttributes(long serverConnectionHandlerID, int clientID, Vector3 position)`: unsigned int channelset3DAttributes(uint64 serverConnectionHandlerID, anyID clientID, const TS3_VECTOR* position)
- `void startConnection(long serverConnectionHandlerID, String identity, String ip, int port, String nickname, String[] defaultChannelArray, String defaultChannelPassword, String serverPassword)`: unsigned int startConnection(uint64 serverConnectionHandlerID, const char* identity, const char* ip, unsigned int port, const char* nickname, const char** defaultChannelArray, const char* defaultChannelPassword, const char* serverPassword)
- `void stopConnection(long serverConnectionHandlerID, String quitMessage)`: unsigned int stopConnection(uint64 serverConnectionHandlerID, const char* quitMessage)
- `void requestClientMove(long serverConnectionHandlerID, int clientID, long newChannelID, String password, String returnCode)`: unsigned int requestClientMove(uint64 serverConnectionHandlerID, anyID clientID, uint64 newChannelID, const char* password, const char* returnCode)
- `void requestClientVariables(long serverConnectionHandlerID, int clientID, String returnCode)`: unsigned int requestClientVariables(uint64 serverConnectionHandlerID, anyID clientID, const char* returnCode)
- `void requestClientKickFromChannel(long serverConnectionHandlerID, int clientID, String kickReason, String returnCode)`: unsigned int requestClientKickFromChannel(uint64 serverConnectionHandlerID, anyID clientID, const char* kickReason, const char* returnCode)
- `void requestClientKickFromServer(long serverConnectionHandlerID, int clientID, String kickReason, String returnCode)`: unsigned int requestClientKickFromServer(uint64 serverConnectionHandlerID, anyID clientID, const char* kickReason, const char* returnCode)
- `void requestChannelDelete(long serverConnectionHandlerID, long channelID, int force, String returnCode)`: unsigned int requestChannelDelete(uint64 serverConnectionHandlerID, uint64 channelID, int force, const char* returnCode)
- `void requestChannelMove(long serverConnectionHandlerID, long channelID, long newChannelParentID, long newChannelOrder, String returnCode)`: unsigned int requestChannelMove(uint64 serverConnectionHandlerID, uint64 channelID, uint64 newChannelParentID, uint64 newChannelOrder, const char* returnCode)
- `void requestSendPrivateTextMsg(long serverConnectionHandlerID, String message, int targetClientID, String returnCode)`: unsigned int requestSendPrivateTextMsg(uint64 serverConnectionHandlerID, const char* message, anyID targetClientID, const char* returnCode)
- `void requestSendChannelTextMsg(long serverConnectionHandlerID, String message, long targetChannelID, String returnCode)`: unsigned int requestSendChannelTextMsg(uint64 serverConnectionHandlerID, const char* message, uint64 targetChannelID, const char* returnCode)
- `void requestSendServerTextMsg(long serverConnectionHandlerID, String message, String returnCode)`: unsigned int requestSendServerTextMsg(uint64 serverConnectionHandlerID, const char* message, const char* returnCode)
- `void requestConnectionInfo(long serverConnectionHandlerID, int clientID, String returnCode)`: unsigned int requestConnectionInfo(uint64 serverConnectionHandlerID, anyID clientID, const char* returnCode)
- `void requestClientSetWhisperList(long serverConnectionHandlerID, int clientID, long[] targetChannelIDArray, int[] targetClientIDArray, String returnCode)`: unsigned int requestClientSetWhisperList(uint64 serverConnectionHandlerID, anyID clientID, const uint64* targetChannelIDArray, const anyID* targetClientIDArray, const char* returnCode)
- `void requestChannelSubscribe(long serverConnectionHandlerID, long[] channelIDArray, String returnCode)`: unsigned int requestChannelSubscribe(uint64 serverConnectionHandlerID, const uint64* channelIDArray, const char* returnCode)
- `void requestChannelSubscribeAll(long serverConnectionHandlerID, String returnCode)`: unsigned int requestChannelSubscribeAll(uint64 serverConnectionHandlerID, const char* returnCode)
- `void requestChannelUnsubscribe(long serverConnectionHandlerID, long[] channelIDArray, String returnCode)`: unsigned int requestChannelUnsubscribe(uint64 serverConnectionHandlerID, const uint64* channelIDArray, const char* returnCode)
- `void requestChannelUnsubscribeAll(long serverConnectionHandlerID, String returnCode)`: unsigned int requestChannelUnsubscribeAll(uint64 serverConnectionHandlerID, const char* returnCode)
- `void requestChannelDescription(long serverConnectionHandlerID, long channelID, String returnCode)`: unsigned int requestChannelDescription(uint64 serverConnectionHandlerID, uint64 channelID, const char* returnCode)
- `void requestMuteClients(long serverConnectionHandlerID, int[] clientIDArray, String returnCode)`: unsigned int requestMuteClients(uint64 serverConnectionHandlerID, const anyID* clientIDArray, const char* returnCode)
- `void requestUnmuteClients(long serverConnectionHandlerID, int[] clientIDArray, String returnCode)`: unsigned int requestUnmuteClients(uint64 serverConnectionHandlerID, const anyID* clientIDArray, const char* returnCode)
- `void requestClientPoke(long serverConnectionHandlerID, int clientID, String message, String returnCode)`: unsigned int requestClientPoke(uint64 serverConnectionHandlerID, anyID clientID, const char* message, const char* returnCode)
- `void requestClientIDs(long serverConnectionHandlerID, String clientUniqueIdentifier, String returnCode)`: unsigned int requestClientIDs(uint64 serverConnectionHandlerID, const char* clientUniqueIdentifier, const char* returnCode)
- `void clientChatClosed(long serverConnectionHandlerID, String clientUniqueIdentifier, int clientID, String returnCode)`: unsigned int clientChatClosed(uint64 serverConnectionHandlerID, const char* clientUniqueIdentifier, anyID clientID, const char* returnCode)
- `void clientChatComposing(long serverConnectionHandlerID, int clientID, String returnCode)`: unsigned int clientChatComposing(uint64 serverConnectionHandlerID, anyID clientID, const char* returnCode)
- `void requestServerTemporaryPasswordAdd(long serverConnectionHandlerID, String password, String description, long duration, long targetChannelID, String targetChannelPW, String returnCode)`: unsigned int requestServerTemporaryPasswordAdd(uint64 serverConnectionHandlerID, const char* password, const char* description, uint64 duration, uint64 targetChannelID, const char* targetChannelPW, const char* returnCode)
- `void requestServerTemporaryPasswordDel(long serverConnectionHandlerID, String password, String returnCode)`: unsigned int requestServerTemporaryPasswordDel(uint64 serverConnectionHandlerID, const char* password, const char* returnCode)
- `void requestServerTemporaryPasswordList(long serverConnectionHandlerID, String returnCode)`: unsigned int requestServerTemporaryPasswordList(uint64 serverConnectionHandlerID, const char* returnCode)
- `int getClientID(long serverConnectionHandlerID)`: unsigned int getClientID(uint64 serverConnectionHandlerID, anyID* result)
- `int getClientSelfVariableAsInt(long serverConnectionHandlerID, int flag)`: unsigned int getClientSelfVariableAsInt(uint64 serverConnectionHandlerID, size_t flag, int* result)
- `String getClientSelfVariableAsString(long serverConnectionHandlerID, int flag)`: unsigned int getClientSelfVariableAsString(uint64 serverConnectionHandlerID, size_t flag, char** result)
- `void setClientSelfVariableAsInt(long serverConnectionHandlerID, int flag, int value)`: unsigned int setClientSelfVariableAsInt(uint64 serverConnectionHandlerID, size_t flag, int value)
- `void setClientSelfVariableAsString(long serverConnectionHandlerID, int flag, String value)`: unsigned int setClientSelfVariableAsString(uint64 serverConnectionHandlerID, size_t flag, const char* value)
- `void flushClientSelfUpdates(long serverConnectionHandlerID, String returnCode)`: unsigned int flushClientSelfUpdates(uint64 serverConnectionHandlerID, const char* returnCode)
- `int getClientVariableAsInt(long serverConnectionHandlerID, int clientID, int flag)`: unsigned int getClientVariableAsInt(uint64 serverConnectionHandlerID, anyID clientID, size_t flag, int* result)
- `long getClientVariableAsUInt64(long serverConnectionHandlerID, int clientID, int flag)`: unsigned int getClientVariableAsUInt64(uint64 serverConnectionHandlerID, anyID clientID, size_t flag, uint64* result)
- `String getClientVariableAsString(long serverConnectionHandlerID, int clientID, int flag)`: unsigned int getClientVariableAsString(uint64 serverConnectionHandlerID, anyID clientID, size_t flag, char** result)
- `int[] getClientList(long serverConnectionHandlerID)`: unsigned int getClientList(uint64 serverConnectionHandlerID, anyID** result)
- `long getChannelOfClient(long serverConnectionHandlerID, int clientID)`: unsigned int getChannelOfClient(uint64 serverConnectionHandlerID, anyID clientID, uint64* result)
- `int getChannelVariableAsInt(long serverConnectionHandlerID, long channelID, int flag)`: unsigned int getChannelVariableAsInt(uint64 serverConnectionHandlerID, uint64 channelID, size_t flag, int* result)
- `long getChannelVariableAsUInt64(long serverConnectionHandlerID, long channelID, int flag)`: unsigned int getChannelVariableAsUInt64(uint64 serverConnectionHandlerID, uint64 channelID, size_t flag, uint64* result)
- `String getChannelVariableAsString(long serverConnectionHandlerID, long channelID, int flag)`: unsigned int getChannelVariableAsString(uint64 serverConnectionHandlerID, uint64 channelID, size_t flag, char** result)
- `long getChannelIDFromChannelNames(long serverConnectionHandlerID, String[] channelNameArray)`: unsigned int getChannelIDFromChannelNames(uint64 serverConnectionHandlerID, char** channelNameArray, uint64* result)
- `void setChannelVariableAsInt(long serverConnectionHandlerID, long channelID, int flag, int value)`: unsigned int setChannelVariableAsInt(uint64 serverConnectionHandlerID, uint64 channelID, size_t flag, int value)
- `void setChannelVariableAsUInt64(long serverConnectionHandlerID, long channelID, int flag, long value)`: unsigned int setChannelVariableAsUInt64(uint64 serverConnectionHandlerID, uint64 channelID, size_t flag, uint64 value)
- `void setChannelVariableAsString(long serverConnectionHandlerID, long channelID, int flag, String value)`: unsigned int setChannelVariableAsString(uint64 serverConnectionHandlerID, uint64 channelID, size_t flag, const char* value)
- `void flushChannelUpdates(long serverConnectionHandlerID, long channelID, String returnCode)`: unsigned int flushChannelUpdates(uint64 serverConnectionHandlerID, uint64 channelID, const char* returnCode)
- `void flushChannelCreation(long serverConnectionHandlerID, long channelParentID, String returnCode)`: unsigned int flushChannelCreation(uint64 serverConnectionHandlerID, uint64 channelParentID, const char* returnCode)
- `long[] getChannelList(long serverConnectionHandlerID)`: unsigned int getChannelList(uint64 serverConnectionHandlerID, uint64** result)
- `int[] getChannelClientList(long serverConnectionHandlerID, long channelID)`: unsigned int getChannelClientList(uint64 serverConnectionHandlerID, uint64 channelID, anyID** result)
- `long getParentChannelOfChannel(long serverConnectionHandlerID, long channelID)`: unsigned int getParentChannelOfChannel(uint64 serverConnectionHandlerID, uint64 channelID, uint64* result)
- `long[] getServerConnectionHandlerList()`: unsigned int getServerConnectionHandlerList(uint64** result)
- `int getServerVariableAsInt(long serverConnectionHandlerID, int flag)`: unsigned int getServerVariableAsInt(uint64 serverConnectionHandlerID, size_t flag, int* result)
- `long getServerVariableAsUInt64(long serverConnectionHandlerID, int flag)`: unsigned int getServerVariableAsUInt64(uint64 serverConnectionHandlerID, size_t flag, uint64* result)
- `String getServerVariableAsString(long serverConnectionHandlerID, int flag)`: unsigned int getServerVariableAsString(uint64 serverConnectionHandlerID, size_t flag, char** result)
- `void requestServerVariables(long serverConnectionHandlerID)`: unsigned int requestServerVariables(uint64 serverConnectionHandlerID)
- `int getConnectionStatus(long serverConnectionHandlerID)`: unsigned int getConnectionStatus(uint64 serverConnectionHandlerID, int* result)
- `long getConnectionVariableAsUInt64(long serverConnectionHandlerID, int clientID, int flag)`: unsigned int getConnectionVariableAsUInt64(uint64 serverConnectionHandlerID, anyID clientID, size_t flag, uint64* result)
- `double getConnectionVariableAsDouble(long serverConnectionHandlerID, int clientID, int flag)`: unsigned int getConnectionVariableAsDouble(uint64 serverConnectionHandlerID, anyID clientID, size_t flag, double* result)
- `String getConnectionVariableAsString(long serverConnectionHandlerID, int clientID, int flag)`: unsigned int getConnectionVariableAsString(uint64 serverConnectionHandlerID, anyID clientID, size_t flag, char** result)
- `void cleanUpConnectionInfo(long serverConnectionHandlerID, int clientID)`: unsigned int cleanUpConnectionInfo(uint64 serverConnectionHandlerID, anyID clientID)
- `void requestClientDBIDfromUID(long serverConnectionHandlerID, String clientUniqueIdentifier, String returnCode)`: unsigned int requestClientDBIDfromUID(uint64 serverConnectionHandlerID, const char* clientUniqueIdentifier, const char* returnCode)
- `void requestClientNamefromUID(long serverConnectionHandlerID, String clientUniqueIdentifier, String returnCode)`: unsigned int requestClientNamefromUID(uint64 serverConnectionHandlerID, const char* clientUniqueIdentifier, const char* returnCode)
- `void requestClientNamefromDBID(long serverConnectionHandlerID, long clientDatabaseID, String returnCode)`: unsigned int requestClientNamefromDBID(uint64 serverConnectionHandlerID, uint64 clientDatabaseID, const char* returnCode)
- `void requestClientEditDescription(long serverConnectionHandlerID, int clientID, String clientDescription, String returnCode)`: unsigned int requestClientEditDescription(uint64 serverConnectionHandlerID, anyID clientID, const char* clientDescription, const char* returnCode)
- `void requestClientSetIsTalker(long serverConnectionHandlerID, int clientID, int isTalker, String returnCode)`: unsigned int requestClientSetIsTalker(uint64 serverConnectionHandlerID, anyID clientID, int isTalker, const char* returnCode)
- `void requestIsTalker(long serverConnectionHandlerID, int isTalkerRequest, String isTalkerRequestMessage, String returnCode)`: unsigned int requestIsTalker(uint64 serverConnectionHandlerID, int isTalkerRequest, const char* isTalkerRequestMessage, const char* returnCode)
- `void requestSendClientQueryCommand(long serverConnectionHandlerID, String command, String returnCode)`: unsigned int requestSendClientQueryCommand(uint64 serverConnectionHandlerID, const char* command, const char* returnCode)
- `String getTransferFileName(int transferID)`: unsigned int getTransferFileName(anyID transferID, char** result)
- `String getTransferFilePath(int transferID)`: unsigned int getTransferFilePath(anyID transferID, char** result)
- `long getTransferFileSize(int transferID)`: unsigned int getTransferFileSize(anyID transferID, uint64* result)
- `long getTransferFileSizeDone(int transferID)`: unsigned int getTransferFileSizeDone(anyID transferID, uint64* result)
- `int isTransferSender(int transferID)`: unsigned int isTransferSender(anyID transferID, int* result)
- `int getTransferStatus(int transferID)`: unsigned int getTransferStatus(anyID transferID, int* result)
- `float getCurrentTransferSpeed(int transferID)`: unsigned int getCurrentTransferSpeed(anyID transferID, float* result)
- `float getAverageTransferSpeed(int transferID)`: unsigned int getAverageTransferSpeed(anyID transferID, float* result)
- `long getTransferRunTime(int transferID)`: unsigned int getTransferRunTime(anyID transferID, uint64* result)
- `int sendFile(long serverConnectionHandlerID, long channelID, String channelPW, String file, int overwrite, int resume, String sourceDirectory, String returnCode)`: unsigned int sendFile(uint64 serverConnectionHandlerID, uint64 channelID, const char* channelPW, const char* file, int overwrite, int resume, const char* sourceDirectory, anyID* result, const char* returnCode)
- `int requestFile(long serverConnectionHandlerID, long channelID, String channelPW, String file, int overwrite, int resume, String destinationDirectory, String returnCode)`: unsigned int requestFile(uint64 serverConnectionHandlerID, uint64 channelID, const char* channelPW, const char* file, int overwrite, int resume, const char* destinationDirectory, anyID* result, const char* returnCode)
- `void haltTransfer(long serverConnectionHandlerID, int transferID, int deleteUnfinishedFile, String returnCode)`: unsigned int haltTransfer(uint64 serverConnectionHandlerID, anyID transferID, int deleteUnfinishedFile, const char* returnCode)
- `void requestFileList(long serverConnectionHandlerID, long channelID, String channelPW, String path, String returnCode)`: unsigned int requestFileList(uint64 serverConnectionHandlerID, uint64 channelID, const char* channelPW, const char* path, const char* returnCode)
- `void requestFileInfo(long serverConnectionHandlerID, long channelID, String channelPW, String file, String returnCode)`: unsigned int requestFileInfo(uint64 serverConnectionHandlerID, uint64 channelID, const char* channelPW, const char* file, const char* returnCode)
- `void requestDeleteFile(long serverConnectionHandlerID, long channelID, String channelPW, String[] file, String returnCode)`: unsigned int requestDeleteFile(uint64 serverConnectionHandlerID, uint64 channelID, const char* channelPW, const char** file, const char* returnCode)
- `void requestCreateDirectory(long serverConnectionHandlerID, long channelID, String channelPW, String directoryPath, String returnCode)`: unsigned int requestCreateDirectory(uint64 serverConnectionHandlerID, uint64 channelID, const char* channelPW, const char* directoryPath, const char* returnCode)
- `void requestRenameFile(long serverConnectionHandlerID, long fromChannelID, String channelPW, long toChannelID, String toChannelPW, String oldFile, String newFile, String returnCode)`: unsigned int requestRenameFile(uint64 serverConnectionHandlerID, uint64 fromChannelID, const char* channelPW, uint64 toChannelID, const char* toChannelPW, const char* oldFile, const char* newFile, const char* returnCode)
- `void requestMessageAdd(long serverConnectionHandlerID, String toClientUID, String subject, String message, String returnCode)`: unsigned int requestMessageAdd(uint64 serverConnectionHandlerID, const char* toClientUID, const char* subject, const char* message, const char* returnCode)
- `void requestMessageDel(long serverConnectionHandlerID, long messageID, String returnCode)`: unsigned int requestMessageDel(uint64 serverConnectionHandlerID, uint64 messageID, const char* returnCode)
- `void requestMessageGet(long serverConnectionHandlerID, long messageID, String returnCode)`: unsigned int requestMessageGet(uint64 serverConnectionHandlerID, uint64 messageID, const char* returnCode)
- `void requestMessageList(long serverConnectionHandlerID, String returnCode)`: unsigned int requestMessageList(uint64 serverConnectionHandlerID, const char* returnCode)
- `void requestMessageUpdateFlag(long serverConnectionHandlerID, long messageID, int flag, String returnCode)`: unsigned int requestMessageUpdateFlag(uint64 serverConnectionHandlerID, uint64 messageID, int flag, const char* returnCode)
- `void verifyServerPassword(long serverConnectionHandlerID, String serverPassword, String returnCode)`: unsigned int verifyServerPassword(uint64 serverConnectionHandlerID, const char* serverPassword, const char* returnCode)
- `void verifyChannelPassword(long serverConnectionHandlerID, long channelID, String channelPassword, String returnCode)`: unsigned int verifyChannelPassword(uint64 serverConnectionHandlerID, uint64 channelID, const char* channelPassword, const char* returnCode)
- `void banclient(long serverConnectionHandlerID, int clientID, long timeInSeconds, String banReason, String returnCode)`: unsigned int banclient(uint64 serverConnectionHandlerID, anyID clientID, uint64 timeInSeconds, const char* banReason, const char* returnCode)
- `void banadd(long serverConnectionHandlerID, String ipRegExp, String nameRegexp, String uniqueIdentity, String mytsID, long timeInSeconds, String banReason, String returnCode)`: unsigned int banadd(uint64 serverConnectionHandlerID, const char* ipRegExp, const char* nameRegexp, const char* uniqueIdentity, const char* mytsID, uint64 timeInSeconds, const char* banReason, const char* returnCode)
- `void banclientdbid(long serverConnectionHandlerID, long clientDBID, long timeInSeconds, String banReason, String returnCode)`: unsigned int banclientdbid(uint64 serverConnectionHandlerID, uint64 clientDBID, uint64 timeInSeconds, const char* banReason, const char* returnCode)
- `void bandel(long serverConnectionHandlerID, long banID, String returnCode)`: unsigned int bandel(uint64 serverConnectionHandlerID, uint64 banID, const char* returnCode)
- `void bandelall(long serverConnectionHandlerID, String returnCode)`: unsigned int bandelall(uint64 serverConnectionHandlerID, const char* returnCode)
- `void requestBanList(long serverConnectionHandlerID, long start, int duration, String returnCode)`: unsigned int requestBanList(uint64 serverConnectionHandlerID, uint64 start, unsigned int duration, const char* returnCode)
- `void requestComplainAdd(long serverConnectionHandlerID, long targetClientDatabaseID, String complainReason, String returnCode)`: unsigned int requestComplainAdd(uint64 serverConnectionHandlerID, uint64 targetClientDatabaseID, const char* complainReason, const char* returnCode)
- `void requestComplainDel(long serverConnectionHandlerID, long targetClientDatabaseID, long fromClientDatabaseID, String returnCode)`: unsigned int requestComplainDel(uint64 serverConnectionHandlerID, uint64 targetClientDatabaseID, uint64 fromClientDatabaseID, const char* returnCode)
- `void requestComplainDelAll(long serverConnectionHandlerID, long targetClientDatabaseID, String returnCode)`: unsigned int requestComplainDelAll(uint64 serverConnectionHandlerID, uint64 targetClientDatabaseID, const char* returnCode)
- `void requestComplainList(long serverConnectionHandlerID, long targetClientDatabaseID, String returnCode)`: unsigned int requestComplainList(uint64 serverConnectionHandlerID, uint64 targetClientDatabaseID, const char* returnCode)
- `void requestServerGroupList(long serverConnectionHandlerID, String returnCode)`: unsigned int requestServerGroupList(uint64 serverConnectionHandlerID, const char* returnCode)
- `void requestServerGroupAdd(long serverConnectionHandlerID, String groupName, int groupType, String returnCode)`: unsigned int requestServerGroupAdd(uint64 serverConnectionHandlerID, const char* groupName, int groupType, const char* returnCode)
- `void requestServerGroupDel(long serverConnectionHandlerID, long serverGroupID, int force, String returnCode)`: unsigned int requestServerGroupDel(uint64 serverConnectionHandlerID, uint64 serverGroupID, int force, const char* returnCode)
- `void requestServerGroupAddClient(long serverConnectionHandlerID, long serverGroupID, long clientDatabaseID, String returnCode)`: unsigned int requestServerGroupAddClient(uint64 serverConnectionHandlerID, uint64 serverGroupID, uint64 clientDatabaseID, const char* returnCode)
- `void requestServerGroupDelClient(long serverConnectionHandlerID, long serverGroupID, long clientDatabaseID, String returnCode)`: unsigned int requestServerGroupDelClient(uint64 serverConnectionHandlerID, uint64 serverGroupID, uint64 clientDatabaseID, const char* returnCode)
- `void requestServerGroupsByClientID(long serverConnectionHandlerID, long clientDatabaseID, String returnCode)`: unsigned int requestServerGroupsByClientID(uint64 serverConnectionHandlerID, uint64 clientDatabaseID, const char* returnCode)
- `void requestServerGroupAddPerm(long serverConnectionHandlerID, long serverGroupID, int continueonerror, int[] permissionIDArray, int[] permissionValueArray, int[] permissionNegatedArray, int[] permissionSkipArray, String returnCode)`: unsigned int requestServerGroupAddPerm(uint64 serverConnectionHandlerID, uint64 serverGroupID, int continueonerror, const unsigned int* permissionIDArray, const int* permissionValueArray, const int* permissionNegatedArray, const int* permissionSkipArray, int arraySize, const char* returnCode)
- `void requestServerGroupDelPerm(long serverConnectionHandlerID, long serverGroupID, int continueOnError, int[] permissionIDArray, String returnCode)`: unsigned int requestServerGroupDelPerm(uint64 serverConnectionHandlerID, uint64 serverGroupID, int continueOnError, const unsigned int* permissionIDArray, int arraySize, const char* returnCode)
- `void requestServerGroupPermList(long serverConnectionHandlerID, long serverGroupID, String returnCode)`: unsigned int requestServerGroupPermList(uint64 serverConnectionHandlerID, uint64 serverGroupID, const char* returnCode)
- `void requestServerGroupClientList(long serverConnectionHandlerID, long serverGroupID, int withNames, String returnCode)`: unsigned int requestServerGroupClientList(uint64 serverConnectionHandlerID, uint64 serverGroupID, int withNames, const char* returnCode)
- `void requestChannelGroupList(long serverConnectionHandlerID, String returnCode)`: unsigned int requestChannelGroupList(uint64 serverConnectionHandlerID, const char* returnCode)
- `void requestChannelGroupAdd(long serverConnectionHandlerID, String groupName, int groupType, String returnCode)`: unsigned int requestChannelGroupAdd(uint64 serverConnectionHandlerID, const char* groupName, int groupType, const char* returnCode)
- `void requestChannelGroupDel(long serverConnectionHandlerID, long channelGroupID, int force, String returnCode)`: unsigned int requestChannelGroupDel(uint64 serverConnectionHandlerID, uint64 channelGroupID, int force, const char* returnCode)
- `void requestChannelGroupAddPerm(long serverConnectionHandlerID, long channelGroupID, int continueonerror, int[] permissionIDArray, int[] permissionValueArray, String returnCode)`: unsigned int requestChannelGroupAddPerm(uint64 serverConnectionHandlerID, uint64 channelGroupID, int continueonerror, const unsigned int* permissionIDArray, const int* permissionValueArray, int arraySize, const char* returnCode)
- `void requestChannelGroupDelPerm(long serverConnectionHandlerID, long channelGroupID, int continueOnError, int[] permissionIDArray, String returnCode)`: unsigned int requestChannelGroupDelPerm(uint64 serverConnectionHandlerID, uint64 channelGroupID, int continueOnError, const unsigned int* permissionIDArray, int arraySize, const char* returnCode)
- `void requestChannelGroupPermList(long serverConnectionHandlerID, long channelGroupID, String returnCode)`: unsigned int requestChannelGroupPermList(uint64 serverConnectionHandlerID, uint64 channelGroupID, const char* returnCode)
- `void requestSetClientChannelGroup(long serverConnectionHandlerID, long[] channelGroupIDArray, long[] channelIDArray, long[] clientDatabaseIDArray, String returnCode)`: unsigned int requestSetClientChannelGroup(uint64 serverConnectionHandlerID, const uint64* channelGroupIDArray, const uint64* channelIDArray, const uint64* clientDatabaseIDArray, int arraySize, const char* returnCode)
- `void requestChannelAddPerm(long serverConnectionHandlerID, long channelID, int[] permissionIDArray, int[] permissionValueArray, String returnCode)`: unsigned int requestChannelAddPerm(uint64 serverConnectionHandlerID, uint64 channelID, const unsigned int* permissionIDArray, const int* permissionValueArray, int arraySize, const char* returnCode)
- `void requestChannelDelPerm(long serverConnectionHandlerID, long channelID, int[] permissionIDArray, String returnCode)`: unsigned int requestChannelDelPerm(uint64 serverConnectionHandlerID, uint64 channelID, const unsigned int* permissionIDArray, int arraySize, const char* returnCode)
- `void requestChannelPermList(long serverConnectionHandlerID, long channelID, String returnCode)`: unsigned int requestChannelPermList(uint64 serverConnectionHandlerID, uint64 channelID, const char* returnCode)
- `void requestClientAddPerm(long serverConnectionHandlerID, long clientDatabaseID, int[] permissionIDArray, int[] permissionValueArray, int[] permissionSkipArray, String returnCode)`: unsigned int requestClientAddPerm(uint64 serverConnectionHandlerID, uint64 clientDatabaseID, const unsigned int* permissionIDArray, const int* permissionValueArray, const int* permissionSkipArray, int arraySize, const char* returnCode)
- `void requestClientDelPerm(long serverConnectionHandlerID, long clientDatabaseID, int[] permissionIDArray, String returnCode)`: unsigned int requestClientDelPerm(uint64 serverConnectionHandlerID, uint64 clientDatabaseID, const unsigned int* permissionIDArray, int arraySize, const char* returnCode)
- `void requestClientPermList(long serverConnectionHandlerID, long clientDatabaseID, String returnCode)`: unsigned int requestClientPermList(uint64 serverConnectionHandlerID, uint64 clientDatabaseID, const char* returnCode)
- `void requestChannelClientAddPerm(long serverConnectionHandlerID, long channelID, long clientDatabaseID, int[] permissionIDArray, int[] permissionValueArray, String returnCode)`: unsigned int requestChannelClientAddPerm(uint64 serverConnectionHandlerID, uint64 channelID, uint64 clientDatabaseID, const unsigned int* permissionIDArray, const int* permissionValueArray, int arraySize, const char* returnCode)
- `void requestChannelClientDelPerm(long serverConnectionHandlerID, long channelID, long clientDatabaseID, int[] permissionIDArray, String returnCode)`: unsigned int requestChannelClientDelPerm(uint64 serverConnectionHandlerID, uint64 channelID, uint64 clientDatabaseID, const unsigned int* permissionIDArray, int arraySize, const char* returnCode)
- `void requestChannelClientPermList(long serverConnectionHandlerID, long channelID, long clientDatabaseID, String returnCode)`: unsigned int requestChannelClientPermList(uint64 serverConnectionHandlerID, uint64 channelID, uint64 clientDatabaseID, const char* returnCode)
- `void privilegeKeyUse(long serverConnectionHandler, String tokenKey, String returnCode)`: unsigned int privilegeKeyUse(uint64 serverConnectionHandler, const char* tokenKey, const char* returnCode)
- `void requestPermissionList(long serverConnectionHandler, String returnCode)`: unsigned int requestPermissionList(uint64 serverConnectionHandler, const char* returnCode)
- `void requestPermissionOverview(long serverConnectionHandler, long clientDBID, long channelID, String returnCode)`: unsigned int requestPermissionOverview(uint64 serverConnectionHandler, uint64 clientDBID, uint64 channelID, const char* returnCode)
- `int clientPropertyStringToFlag(String clientPropertyString)`: unsigned int clientPropertyStringToFlag(const char* clientPropertyString, size_t* resultFlag)
- `int channelPropertyStringToFlag(String channelPropertyString)`: unsigned int channelPropertyStringToFlag(const char* channelPropertyString, size_t* resultFlag)
- `int serverPropertyStringToFlag(String serverPropertyString)`: unsigned int serverPropertyStringToFlag(const char* serverPropertyString, size_t* resultFlag)
- `String getAppPath()`: void getAppPath(char* path, size_t maxLen)
- `String getResourcesPath()`: void getResourcesPath(char* path, size_t maxLen)
- `String getConfigPath()`: void getConfigPath(char* path, size_t maxLen)
- `String getPluginPath(String pluginID)`: void getPluginPath(char* path, size_t maxLen, const char* pluginID)
- `long getCurrentServerConnectionHandlerID()`: uint64 getCurrentServerConnectionHandlerID()
- `void printMessage(long serverConnectionHandlerID, String message, PluginMessageTarget messageTarget)`: void printMessage(uint64 serverConnectionHandlerID, const char* message, enum PluginMessageTarget messageTarget)
- `void printMessageToCurrentTab(String message)`: void printMessageToCurrentTab(const char* message)
- `String urlsToBB(String text)`: void urlsToBB(const char* text, char* result, size_t maxLen)
- `void sendPluginCommand(long serverConnectionHandlerID, String pluginID, String command, int targetMode, int[] targetIDs, String returnCode)`: void sendPluginCommand(uint64 serverConnectionHandlerID, const char* pluginID, const char* command, int targetMode, const anyID* targetIDs, const char* returnCode)
- `String getDirectories(String path)`: void getDirectories(const char* path, char* result, size_t maxLen)
- `GetServerConnectInfoResult getServerConnectInfo(long scHandlerID)`: unsigned int getServerConnectInfo(uint64 scHandlerID, char* host, unsigned short* port, char* password, size_t maxLen)
- `GetChannelConnectInfoResult getChannelConnectInfo(long scHandlerID, long channelID)`: unsigned int getChannelConnectInfo(uint64 scHandlerID, uint64 channelID, char* path, char* password, size_t maxLen)
- `String createReturnCode(String pluginID)`: void createReturnCode(const char* pluginID, char* returnCode, size_t maxLen)
- `void requestInfoUpdate(long scHandlerID, PluginItemType itemType, long itemID)`: unsigned int requestInfoUpdate(uint64 scHandlerID, enum PluginItemType itemType, uint64 itemID)
- `long getServerVersion(long scHandlerID)`: uint64 getServerVersion(uint64 scHandlerID)
- `int isWhispering(long scHandlerID, int clientID)`: unsigned int isWhispering(uint64 scHandlerID, anyID clientID, int* result)
- `int isReceivingWhisper(long scHandlerID, int clientID)`: unsigned int isReceivingWhisper(uint64 scHandlerID, anyID clientID, int* result)
- `String getAvatar(long scHandlerID, int clientID)`: unsigned int getAvatar(uint64 scHandlerID, anyID clientID, char* result, size_t maxLen)
- `void setPluginMenuEnabled(String pluginID, int menuID, int enabled)`: void setPluginMenuEnabled(const char* pluginID, int menuID, int enabled)
- `void showHotkeySetup()`: void showHotkeySetup()
- `void requestHotkeyInputDialog(String pluginID, String keyword, int isDown)`: void requestHotkeyInputDialog(const char* pluginID, const char* keyword, int isDown, void* qParentWindow)
- `String getClientDisplayName(long scHandlerID, int clientID)`: unsigned int getClientDisplayName(uint64 scHandlerID, anyID clientID, char* result, size_t maxLen)
- `GetProfileListResult getProfileList(PluginGuiProfile profile)`: unsigned int getProfileList(enum PluginGuiProfile profile, int* defaultProfileIdx, char*** result)
- `long guiConnect(PluginConnectTab connectTab, String serverLabel, String serverAddress, String serverPassword, String nickname, String channel, String channelPassword, String captureProfile, String playbackProfile, String hotkeyProfile, String soundProfile, String userIdentity, String oneTimeKey, String phoneticName)`: unsigned int guiConnect(enum PluginConnectTab connectTab, const char* serverLabel, const char* serverAddress, const char* serverPassword, const char* nickname, const char* channel, const char* channelPassword, const char* captureProfile, const char* playbackProfile, const char* hotkeyProfile, const char* soundProfile, const char* userIdentity, const char* oneTimeKey, const char* phoneticName, uint64* scHandlerID)
- `long guiConnectBookmark(PluginConnectTab connectTab, String bookmarkuuid)`: unsigned int guiConnectBookmark(enum PluginConnectTab connectTab, const char* bookmarkuuid, uint64* scHandlerID)
- `void createBookmark(String bookmarkuuid, String serverLabel, String serverAddress, String serverPassword, String nickname, String channel, String channelPassword, String captureProfile, String playbackProfile, String hotkeyProfile, String soundProfile, String uniqueUserId, String oneTimeKey, String phoneticName)`: unsigned int createBookmark(const char* bookmarkuuid, const char* serverLabel, const char* serverAddress, const char* serverPassword, const char* nickname, const char* channel, const char* channelPassword, const char* captureProfile, const char* playbackProfile, const char* hotkeyProfile, const char* soundProfile, const char* uniqueUserId, const char* oneTimeKey, const char* phoneticName)
- `int getPermissionIDByName(long serverConnectionHandlerID, String permissionName)`: unsigned int getPermissionIDByName(uint64 serverConnectionHandlerID, const char* permissionName, unsigned int* result)
- `int getClientNeededPermission(long serverConnectionHandlerID, String permissionName)`: unsigned int getClientNeededPermission(uint64 serverConnectionHandlerID, const char* permissionName, int* result)
- `void notifyKeyEvent(String pluginID, String keyIdentifier, int up_down)`: void notifyKeyEvent(const char* pluginID, const char* keyIdentifier, int up_down)
- `void startRecording(long serverConnectionHandlerID, int multitrack, int noFileSelector, String path)`: unsigned int startRecording(uint64 serverConnectionHandlerID, int multitrack, int noFileSelector, const char* path)
- `void stopRecording(long serverConnectionHandlerID)`: unsigned int stopRecording(uint64 serverConnectionHandlerID)
- `void requestClientsMove(long serverConnectionHandlerID, int[] clientIDArray, long newChannelID, String password, String returnCode)`: unsigned int requestClientsMove(uint64 serverConnectionHandlerID, const anyID* clientIDArray, uint64 newChannelID, const char* password, const char* returnCode)
- `void requestClientsKickFromChannel(long serverConnectionHandlerID, int[] clientIDArray, String kickReason, String returnCode)`: unsigned int requestClientsKickFromChannel(uint64 serverConnectionHandlerID, const anyID* clientIDArray, const char* kickReason, const char* returnCode)
- `void requestClientsKickFromServer(long serverConnectionHandlerID, int[] clientIDArray, String kickReason, String returnCode)`: unsigned int requestClientsKickFromServer(uint64 serverConnectionHandlerID, const anyID* clientIDArray, const char* kickReason, const char* returnCode)
- `void requestMuteClientsTemporary(long serverConnectionHandlerID, int[] clientIDArray, String returnCode)`: unsigned int requestMuteClientsTemporary(uint64 serverConnectionHandlerID, const anyID* clientIDArray, const char* returnCode)
- `void requestUnmuteClientsTemporary(long serverConnectionHandlerID, int[] clientIDArray, String returnCode)`: unsigned int requestUnmuteClientsTemporary(uint64 serverConnectionHandlerID, const anyID* clientIDArray, const char* returnCode)
- `String getPermissionNameByID(long scHandlerID, int permissionID)`: unsigned int getPermissionNameByID(uint64 scHandlerID, unsigned int permissionID, char* result, size_t max_len)
- `String clientPropertyFlagToString(int clientPropertyFlag)`: unsigned int clientPropertyFlagToString(size_t clientPropertyFlag, char** resultString)
- `String channelPropertyFlagToString(int channelPropertyFlag)`: unsigned int channelPropertyFlagToString(size_t channelPropertyFlag, char** resultString)
- `String serverPropertyFlagToString(int serverPropertyFlag)`: unsigned int serverPropertyFlagToString(size_t serverPropertyFlag, char** resultString)
- `void setServerVariableAsInt(long serverConnectionHandlerID, int flag, int value)`: unsigned int setServerVariableAsInt(uint64 serverConnectionHandlerID, size_t flag, int value)
- `void setServerVariableAsUInt64(long serverConnectionHandlerID, int flag, long value)`: unsigned int setServerVariableAsUInt64(uint64 serverConnectionHandlerID, size_t flag, uint64 value)
- `void setServerVariableAsDouble(long serverConnectionHandlerID, int flag, double value)`: unsigned int setServerVariableAsDouble(uint64 serverConnectionHandlerID, size_t flag, double value)
- `void setServerVariableAsString(long serverConnectionHandlerID, int flag, String value)`: unsigned int setServerVariableAsString(uint64 serverConnectionHandlerID, size_t flag, const char* value)
- `void flushServerUpdates(long serverConnectionHandlerID, String returnCode)`: unsigned int flushServerUpdates(uint64 serverConnectionHandlerID, const char* returnCode)
- `int getServerGroupIDByName(long serverConnectionHandlerID, String groupName)`: unsigned int getServerGroupIDByName(uint64 serverConnectionHandlerID, const char* groupName, unsigned int* result)
- `String getServerGroupNameByID(long scHandlerID, int groupID)`: unsigned int getServerGroupNameByID(uint64 scHandlerID, unsigned int groupID, char* result, size_t max_len)
- `int getChannelGroupIDByName(long serverConnectionHandlerID, String groupName)`: unsigned int getChannelGroupIDByName(uint64 serverConnectionHandlerID, const char* groupName, unsigned int* result)
- `String getChannelGroupNameByID(long scHandlerID, int groupID)`: unsigned int getChannelGroupNameByID(uint64 scHandlerID, unsigned int groupID, char* result, size_t max_len)

## Ts3Functions.GetChannelConnectInfoResult

`record com.github.ozanaaslan.ts3jbridge.api.sdk.Ts3Functions.GetChannelConnectInfoResult`

Outputs of getChannelConnectInfo.

- `String path()`
- `String password()`

## Ts3Functions.GetCurrentCaptureDeviceNameResult

`record com.github.ozanaaslan.ts3jbridge.api.sdk.Ts3Functions.GetCurrentCaptureDeviceNameResult`

Outputs of getCurrentCaptureDeviceName.

- `String result()`
- `int isDefault()`

## Ts3Functions.GetCurrentPlaybackDeviceNameResult

`record com.github.ozanaaslan.ts3jbridge.api.sdk.Ts3Functions.GetCurrentPlaybackDeviceNameResult`

Outputs of getCurrentPlaybackDeviceName.

- `String result()`
- `int isDefault()`

## Ts3Functions.GetProfileListResult

`record com.github.ozanaaslan.ts3jbridge.api.sdk.Ts3Functions.GetProfileListResult`

Outputs of getProfileList.

- `int defaultProfileIdx()`
- `String[] result()`

## Ts3Functions.GetServerConnectInfoResult

`record com.github.ozanaaslan.ts3jbridge.api.sdk.Ts3Functions.GetServerConnectInfoResult`

Outputs of getServerConnectInfo.

- `String host()`
- `int port()`
- `String password()`

## Vector3

`record com.github.ozanaaslan.ts3jbridge.api.sdk.Vector3`

TS3_VECTOR: a position or direction for 3D sound.

- `float x()`
- `float y()`
- `float z()`
- `Vector3 ZERO`

## VirtualServerProperties

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.VirtualServerProperties`

enum VirtualServerProperties from teamspeak/public_definitions.h.

- `UNIQUE_IDENTIFIER`: VIRTUALSERVER_UNIQUE_IDENTIFIER = 0
- `NAME`: VIRTUALSERVER_NAME = 1
- `WELCOMEMESSAGE`: VIRTUALSERVER_WELCOMEMESSAGE = 2
- `PLATFORM`: VIRTUALSERVER_PLATFORM = 3
- `VERSION`: VIRTUALSERVER_VERSION = 4
- `MAXCLIENTS`: VIRTUALSERVER_MAXCLIENTS = 5
- `PASSWORD`: VIRTUALSERVER_PASSWORD = 6
- `CLIENTS_ONLINE`: VIRTUALSERVER_CLIENTS_ONLINE = 7
- `CHANNELS_ONLINE`: VIRTUALSERVER_CHANNELS_ONLINE = 8
- `CREATED`: VIRTUALSERVER_CREATED = 9
- `UPTIME`: VIRTUALSERVER_UPTIME = 10
- `CODEC_ENCRYPTION_MODE`: VIRTUALSERVER_CODEC_ENCRYPTION_MODE = 11
- `ENCRYPTION_CIPHERS`: VIRTUALSERVER_ENCRYPTION_CIPHERS = 12
- `ENDMARKER`: VIRTUALSERVER_ENDMARKER = 13
- `FILEBASE`: VIRTUALSERVER_FILEBASE = 24
- `MAX_DOWNLOAD_TOTAL_BANDWIDTH`: VIRTUALSERVER_MAX_DOWNLOAD_TOTAL_BANDWIDTH = 29
- `MAX_UPLOAD_TOTAL_BANDWIDTH`: VIRTUALSERVER_MAX_UPLOAD_TOTAL_BANDWIDTH = 30
- `LOG_FILETRANSFER`: VIRTUALSERVER_LOG_FILETRANSFER = 64
- `static VirtualServerProperties fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## VirtualServerPropertiesRare

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.VirtualServerPropertiesRare`

enum VirtualServerPropertiesRare from teamspeak/public_rare_definitions.h.

- `DUMMY_1`: VIRTUALSERVER_DUMMY_1 = 13
- `DUMMY_2`: VIRTUALSERVER_DUMMY_2 = 14
- `DUMMY_3`: VIRTUALSERVER_DUMMY_3 = 15
- `DUMMY_4`: VIRTUALSERVER_DUMMY_4 = 16
- `DUMMY_5`: VIRTUALSERVER_DUMMY_5 = 17
- `DUMMY_6`: VIRTUALSERVER_DUMMY_6 = 18
- `DUMMY_7`: VIRTUALSERVER_DUMMY_7 = 19
- `DUMMY_8`: VIRTUALSERVER_DUMMY_8 = 20
- `KEYPAIR`: VIRTUALSERVER_KEYPAIR = 21
- `HOSTMESSAGE`: VIRTUALSERVER_HOSTMESSAGE = 22
- `HOSTMESSAGE_MODE`: VIRTUALSERVER_HOSTMESSAGE_MODE = 23
- `DEFAULT_SERVER_GROUP`: VIRTUALSERVER_DEFAULT_SERVER_GROUP = 25
- `DEFAULT_CHANNEL_GROUP`: VIRTUALSERVER_DEFAULT_CHANNEL_GROUP = 26
- `FLAG_PASSWORD`: VIRTUALSERVER_FLAG_PASSWORD = 27
- `DEFAULT_CHANNEL_ADMIN_GROUP`: VIRTUALSERVER_DEFAULT_CHANNEL_ADMIN_GROUP = 28
- `HOSTBANNER_URL`: VIRTUALSERVER_HOSTBANNER_URL = 31
- `HOSTBANNER_GFX_URL`: VIRTUALSERVER_HOSTBANNER_GFX_URL = 32
- `HOSTBANNER_GFX_INTERVAL`: VIRTUALSERVER_HOSTBANNER_GFX_INTERVAL = 33
- `COMPLAIN_AUTOBAN_COUNT`: VIRTUALSERVER_COMPLAIN_AUTOBAN_COUNT = 34
- `COMPLAIN_AUTOBAN_TIME`: VIRTUALSERVER_COMPLAIN_AUTOBAN_TIME = 35
- `COMPLAIN_REMOVE_TIME`: VIRTUALSERVER_COMPLAIN_REMOVE_TIME = 36
- `MIN_CLIENTS_IN_CHANNEL_BEFORE_FORCED_SILENCE`: VIRTUALSERVER_MIN_CLIENTS_IN_CHANNEL_BEFORE_FORCED_SILENCE = 37
- `PRIORITY_SPEAKER_DIMM_MODIFICATOR`: VIRTUALSERVER_PRIORITY_SPEAKER_DIMM_MODIFICATOR = 38
- `ID`: VIRTUALSERVER_ID = 39
- `ANTIFLOOD_POINTS_TICK_REDUCE`: VIRTUALSERVER_ANTIFLOOD_POINTS_TICK_REDUCE = 40
- `ANTIFLOOD_POINTS_NEEDED_COMMAND_BLOCK`: VIRTUALSERVER_ANTIFLOOD_POINTS_NEEDED_COMMAND_BLOCK = 41
- `ANTIFLOOD_POINTS_NEEDED_IP_BLOCK`: VIRTUALSERVER_ANTIFLOOD_POINTS_NEEDED_IP_BLOCK = 42
- `CLIENT_CONNECTIONS`: VIRTUALSERVER_CLIENT_CONNECTIONS = 43
- `QUERY_CLIENT_CONNECTIONS`: VIRTUALSERVER_QUERY_CLIENT_CONNECTIONS = 44
- `HOSTBUTTON_TOOLTIP`: VIRTUALSERVER_HOSTBUTTON_TOOLTIP = 45
- `HOSTBUTTON_URL`: VIRTUALSERVER_HOSTBUTTON_URL = 46
- `HOSTBUTTON_GFX_URL`: VIRTUALSERVER_HOSTBUTTON_GFX_URL = 47
- `QUERYCLIENTS_ONLINE`: VIRTUALSERVER_QUERYCLIENTS_ONLINE = 48
- `DOWNLOAD_QUOTA`: VIRTUALSERVER_DOWNLOAD_QUOTA = 49
- `UPLOAD_QUOTA`: VIRTUALSERVER_UPLOAD_QUOTA = 50
- `MONTH_BYTES_DOWNLOADED`: VIRTUALSERVER_MONTH_BYTES_DOWNLOADED = 51
- `MONTH_BYTES_UPLOADED`: VIRTUALSERVER_MONTH_BYTES_UPLOADED = 52
- `TOTAL_BYTES_DOWNLOADED`: VIRTUALSERVER_TOTAL_BYTES_DOWNLOADED = 53
- `TOTAL_BYTES_UPLOADED`: VIRTUALSERVER_TOTAL_BYTES_UPLOADED = 54
- `PORT`: VIRTUALSERVER_PORT = 55
- `AUTOSTART`: VIRTUALSERVER_AUTOSTART = 56
- `MACHINE_ID`: VIRTUALSERVER_MACHINE_ID = 57
- `NEEDED_IDENTITY_SECURITY_LEVEL`: VIRTUALSERVER_NEEDED_IDENTITY_SECURITY_LEVEL = 58
- `LOG_CLIENT`: VIRTUALSERVER_LOG_CLIENT = 59
- `LOG_QUERY`: VIRTUALSERVER_LOG_QUERY = 60
- `LOG_CHANNEL`: VIRTUALSERVER_LOG_CHANNEL = 61
- `LOG_PERMISSIONS`: VIRTUALSERVER_LOG_PERMISSIONS = 62
- `LOG_SERVER`: VIRTUALSERVER_LOG_SERVER = 63
- `MIN_CLIENT_VERSION`: VIRTUALSERVER_MIN_CLIENT_VERSION = 65
- `NAME_PHONETIC`: VIRTUALSERVER_NAME_PHONETIC = 66
- `ICON_ID`: VIRTUALSERVER_ICON_ID = 67
- `RESERVED_SLOTS`: VIRTUALSERVER_RESERVED_SLOTS = 68
- `TOTAL_PACKETLOSS_SPEECH`: VIRTUALSERVER_TOTAL_PACKETLOSS_SPEECH = 69
- `TOTAL_PACKETLOSS_KEEPALIVE`: VIRTUALSERVER_TOTAL_PACKETLOSS_KEEPALIVE = 70
- `TOTAL_PACKETLOSS_CONTROL`: VIRTUALSERVER_TOTAL_PACKETLOSS_CONTROL = 71
- `TOTAL_PACKETLOSS_TOTAL`: VIRTUALSERVER_TOTAL_PACKETLOSS_TOTAL = 72
- `TOTAL_PING`: VIRTUALSERVER_TOTAL_PING = 73
- `IP`: VIRTUALSERVER_IP = 74
- `WEBLIST_ENABLED`: VIRTUALSERVER_WEBLIST_ENABLED = 75
- `AUTOGENERATED_PRIVILEGEKEY`: VIRTUALSERVER_AUTOGENERATED_PRIVILEGEKEY = 76
- `ASK_FOR_PRIVILEGEKEY`: VIRTUALSERVER_ASK_FOR_PRIVILEGEKEY = 77
- `HOSTBANNER_MODE`: VIRTUALSERVER_HOSTBANNER_MODE = 78
- `CHANNEL_TEMP_DELETE_DELAY_DEFAULT`: VIRTUALSERVER_CHANNEL_TEMP_DELETE_DELAY_DEFAULT = 79
- `MIN_ANDROID_VERSION`: VIRTUALSERVER_MIN_ANDROID_VERSION = 80
- `MIN_IOS_VERSION`: VIRTUALSERVER_MIN_IOS_VERSION = 81
- `MIN_WINPHONE_VERSION`: VIRTUALSERVER_MIN_WINPHONE_VERSION = 82
- `NICKNAME`: VIRTUALSERVER_NICKNAME = 83
- `ACCOUNTING_TOKEN`: VIRTUALSERVER_ACCOUNTING_TOKEN = 84
- `PROTOCOL_VERIFY_KEYPAIR`: VIRTUALSERVER_PROTOCOL_VERIFY_KEYPAIR = 85
- `ANTIFLOOD_POINTS_NEEDED_PLUGIN_BLOCK`: VIRTUALSERVER_ANTIFLOOD_POINTS_NEEDED_PLUGIN_BLOCK = 86
- `CAPABILITY_EXTENSIONS`: VIRTUALSERVER_CAPABILITY_EXTENSIONS = 87
- `STORAGE_QUOTA`: VIRTUALSERVER_STORAGE_QUOTA = 88
- `WEBRTC_CERTIFICATE`: VIRTUALSERVER_WEBRTC_CERTIFICATE = 89
- `WEBRTC_PRIVATE_KEY`: VIRTUALSERVER_WEBRTC_PRIVATE_KEY = 90
- `UUID`: VIRTUALSERVER_UUID = 91
- `ADMINISTRATIVE_DOMAIN`: VIRTUALSERVER_ADMINISTRATIVE_DOMAIN = 92
- `CANONICAL_NAME`: VIRTUALSERVER_CANONICAL_NAME = 93
- `MYTSID_CONNECT_ONLY`: VIRTUALSERVER_MYTSID_CONNECT_ONLY = 94
- `MAX_HOMEBASES`: VIRTUALSERVER_MAX_HOMEBASES = 95
- `HOMEBASE_STORAGE_QUOTA`: VIRTUALSERVER_HOMEBASE_STORAGE_QUOTA = 96
- `ENDMARKER_RARE`: VIRTUALSERVER_ENDMARKER_RARE = 97
- `static VirtualServerPropertiesRare fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.

## Visibility

`enum com.github.ozanaaslan.ts3jbridge.api.sdk.Visibility`

enum Visibility from teamspeak/public_definitions.h.

- `ENTER_VISIBILITY`: ENTER_VISIBILITY = 0
- `RETAIN_VISIBILITY`: RETAIN_VISIBILITY = 1
- `LEAVE_VISIBILITY`: LEAVE_VISIBILITY = 2
- `static Visibility fromNative(int value)`: The constant with this native value (the first one for aliases), or null if unknown.
