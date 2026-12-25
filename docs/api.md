# API

Made from the sources of the SDK. How to use it is in guide.md.

## TeamSpeak

`interface com.github.ozanaaslan.ts3jbridge.api.TeamSpeak`

Entry point to the TeamSpeak 3 client.
 This first version offers the basics; it grows into the full object model (Connection, Channel, Client, ...) and the complete low-level function table in later versions.

- `void printToCurrentTab(String message)`: Prints a message (BBCode allowed) into the chat tab the user is looking at.
- `void printToTab(long connectionId, MessageTarget target, String message)`: Prints a message into the server or channel tab of a connection.
- `long currentConnectionId()`: ID of the server connection tab currently selected in the client (0 if none).
- `String clientLibVersion()`: Version string of the TeamSpeak client library, e.g. "3.6.2 [Build: ...]".
- `Ts3Functions sdk()`: Every client function of the TeamSpeak SDK, 1:1 (struct TS3Functions). Low level: IDs, property flags and error codes as in the C SDK.
- `Servers servers()`: Server tabs, channels and clients as objects; the friendly layer over sdk().
- `Contacts contacts()`: Friends and blocked people.
- `User user(String uniqueId)`: A person by unique ID, also while offline.
- `User user(Client client)`: The person behind a client.

## TeamSpeak.MessageTarget

`enum com.github.ozanaaslan.ts3jbridge.api.TeamSpeak.MessageTarget`

Where printToTab writes to.

- `SERVER`
- `CHANNEL`

## Audio

`interface com.github.ozanaaslan.ts3jbridge.api.audio.Audio`

Changing and playing sound. Everything a module starts here ends with the module.

- `Subscription microphone(AudioEffect effect)`: Changes your voice before it is sent to others.
- `Subscription voice(Client client, AudioEffect effect)`: Changes one client's voice, only for you.
- `Subscription voices(Supplier<AudioEffect> effect)`: Changes the voice of everybody else, only for you. The supplier makes a new effect for each client.
- `Subscription listen(VoiceListener listener)`: Listens to the voices of everybody else without changing them, before any effects. For meters, recordings (ask people first) or speech recognition.
- `Subscription output(AudioEffect effect)`: Changes everything you hear, after mixing.
- `LocalSound play(Server server, Path file, boolean loop)`: Plays a WAV file that only you hear.
- `Sound play(Server server, AudioClip clip)`: Plays a sound from memory that only you hear, on the playback device of this server. Writes a temporary file, so not for audio threads.
- `Sound speak(Server server, AudioClip clip)`: Plays a sound into your microphone, so that everybody in your channel hears it. If your microphone is not sending at that moment, only the sound is sent, never what the microphone picks up. This also works while push-to-talk is not pressed. If somebody muted the microphone in TeamSpeak, others hear nothing.
- `Space space(Server server)`: Where voices come from on a server connection.

## AudioBlock

`class com.github.ozanaaslan.ts3jbridge.api.audio.AudioBlock`

A few milliseconds of sound, to be changed in place. 16 bit, .SAMPLE_RATE samples per second.

- `int SAMPLE_RATE`
- `short[] samples()`: The samples, channels interleaved (left, right, left, right...). Write into this array to change the sound.
- `int channels()`: 1 = mono, 2 = stereo, more for surround output.
- `int frames()`: Samples per channel.
- `double level()`: Average loudness from 0 (silence) to 1.
- `void silence()`
- `static short clip(double value)`: Rounds and limits a value to what a sample can hold.

## AudioClip

`class com.github.ozanaaslan.ts3jbridge.api.audio.AudioClip`

A sound in memory, stereo with AudioBlock.SAMPLE_RATE samples per second.

- `new AudioClip(short[] stereo)`: stereo: left and right samples interleaved
- `static AudioClip load(Path file)`: Reads a WAV, AIFF or AU file of up to 10 minutes.
- `static AudioClip read(AudioInputStream in)`: Reads up to 10 minutes of uncompressed sound and converts it, for sounds that do not come from a WAV file.
- `AudioClip volume(double factor)`: The same sound louder (above 1) or quieter (below 1).
- `AudioClip cut(double from, double to)`: A part of this sound, in seconds from its start. Times outside of it are moved to its edges.
- `static AudioClip tone(double hertz, double seconds)`: A plain tone, handy for signals and tests.
- `int frames()`
- `double seconds()`
- `int sample(int frame, int channel, int channels)`: The sample of a frame for one of channels output channels; mono gets the average of left and right.

## AudioEffect

`interface com.github.ozanaaslan.ts3jbridge.api.audio.AudioEffect`

Changes sound as it passes through. Runs on TeamSpeak's audio threads about 50 to 100 times per second, so it must be fast: no files, network or waiting. An effect with memory (echo, filters) belongs to one stream only. See Effects for ready-made ones.

- `void process(AudioBlock block)`
- `AudioEffect then(AudioEffect next)`: This effect, then next.

## Effects

`class com.github.ozanaaslan.ts3jbridge.api.audio.Effects`

Ready-made effects. Every call makes a new one; do not share it between streams.

- `static AudioEffect named(String name, Double amount)`: An effect by name, for scripts and settings: volume, robot, echo, muffled, telephone, distortion, pitch. amount is what the effect's method takes first; null uses a typical value.
- `static List<String> names()`
- `static AudioEffect volume(double factor)`: Louder (above 1) or quieter (below 1); 0 is silence.
- `static AudioEffect robot(double hertz)`: A metallic voice; hertz around 30 to 100.
- `static AudioEffect echo(double seconds, double strength)`: Repeats after seconds (at most 2), each time with strength (0 to 0.9) of the loudness before.
- `static AudioEffect lowPass(double hertz)`: Lets only low sounds through: like someone talking behind a wall.
- `static AudioEffect highPass(double hertz)`: Lets only high sounds through.
- `static AudioEffect telephone()`: Thin and narrow like an old phone line.
- `static AudioEffect distortion(double strength)`: Overdriven; strength from 1 (none) to about 30.
- `static AudioEffect pitch(double semitones)`: Higher (positive) or lower (negative) voice, in semitones from -12 to 12, at the same speed.

## LocalSound

`interface com.github.ozanaaslan.ts3jbridge.api.audio.LocalSound`

A sound only you hear.

- `LocalSound at(double x, double y, double z)`: Puts the sound at a place in the room, see Space.

## Sound

`interface com.github.ozanaaslan.ts3jbridge.api.audio.Sound`

A sound that is being played. Ends with the module.

- `void stop()`
- `void setPaused(boolean paused)`
- `boolean isPlaying()`: False as soon as the sound is over or stopped. A file that TeamSpeak plays itself counts until it is stopped.

## Space

`interface com.github.ozanaaslan.ts3jbridge.api.audio.Space`

Where voices come from, for one server connection and only for you. You start at 0, 0, 0 looking along z; x is to the side, y is up. Everything is put back when the module stops.

- `void place(Client client, double x, double y, double z)`: Moves a client's voice to a place.
- `void circle(List<Client> clients, double radius)`: Spreads clients in a circle around you, the first one in front.
- `void listenAt(double x, double y, double z)`: Moves you.
- `void look(double x, double z)`: Turns you to look in a direction along the ground.
- `void volumeByDistance(DoubleUnaryOperator volume)`: How loud a voice is (0 to 1) at a distance, instead of TeamSpeak's own rule.
- `void reset()`: Everyone back to the normal place.

## VoiceListener

`interface com.github.ozanaaslan.ts3jbridge.api.audio.VoiceListener`

Gets what somebody says, piece by piece. See Audio.listen.

- `void heard(Client client, AudioBlock block)`: Runs on TeamSpeak's audio thread: copy what you need and return at once. The block must not be changed.

## Action

`class com.github.ozanaaslan.ts3jbridge.api.client.Action`

Something the server was asked to do, and later its answer. Ignore it, or react to it:
 client.kickFromServer("Bye") .onDone(x -> show("Kicked")) .onError(e -> show("Not possible: " + e.reason())); 
 If nobody handles an error, TeamSpeak shows it as usual. Handlers normally run on TeamSpeak's own thread: be quick there and never wait for another action, use then instead.
 <T>: the result, Void if there is none

- `static Action<T> completed(T value)`: An action that has already worked.
- `static Action<T> of(String what, CompletableFuture<T> future)`: An action that ends when the future does. what completes the sentence "Could not ...".
- `Action<T> onDone(Consumer<? super T> handler)`: Runs when it worked.
- `Action<T> onError(Consumer<? super ActionException> handler)`: Runs when it did not work. TeamSpeak then no longer shows the error itself.
- `Action<R> map(Function<? super T, ? extends R> change)`: The same action with its result turned into something else.
- `Action<R> then(Function<? super T, Action<R>> next)`: Does the next thing once this one worked; the returned action ends with the last one and carries any error.
- `CompletableFuture<T> future()`: For waiting on a thread of your own or for combining several; never wait on TeamSpeak's thread.
- `boolean isFinished()`: Whether the answer is there, good or bad.

## ActionException

`class com.github.ozanaaslan.ts3jbridge.api.client.ActionException`

Why an Action did not work.

- `String action()`: What was tried, e.g. "kick from server".
- `String reason()`: The answer in words, e.g. "insufficient client permissions".
- `int errorCode()`: One of the Ts3Errors constants, or 0 if the problem did not come from TeamSpeak.
- `boolean isPermissionProblem()`: Whether you lack a permission.
- `String missingPermission()`: The name of the permission you lack, e.g. i_client_kick_from_server_power; empty if unknown.

## Audience

`class com.github.ozanaaslan.ts3jbridge.api.client.Audience`

Who may have what a module shares: never people the user has blocked in TeamSpeak, nobody the user has left out, and if wanted only friends. The choice is kept in the store of the module. Any thread may use it.

- `boolean allows(String uniqueId)`
- `Contacts.Relation relation(String uniqueId)`
- `boolean isLeftOut(String uniqueId)`
- `void leaveOut(String uniqueId, boolean out)`
- `boolean isOnlyFriends()`
- `void setOnlyFriends(boolean only)`

## Ban

`record com.github.ozanaaslan.ts3jbridge.api.client.Ban`

One entry of the ban list, from Server.bans. A ban matches an IP address, a name or a unique ID; the others are empty.
 seconds: how long it lasts from created on, 0 for ever

- `Server server()`
- `long id()`
- `String ip()`
- `String name()`
- `String uniqueId()`
- `String lastNickname()`
- `String reason()`
- `String byName()`
- `Instant created()`
- `long seconds()`
- `Action<Void> remove()`: Lifts this ban.

## Channel

`class com.github.ozanaaslan.ts3jbridge.api.client.Channel`

One channel on a Server. See Servers for how handles behave.

- `Server server()`
- `long id()`
- `boolean exists()`: Whether the channel still exists (and this connection knows it).
- `String name()`
- `String topic()`
- `String description()`: The description, if the client already has it; the client loads descriptions on demand, requestDescription() asks the server for it (a ChannelDescriptionUpdateEvent follows).
- `void requestDescription()`
- `boolean isDefault()`
- `boolean hasPassword()`
- `boolean isPermanent()`
- `boolean isSemiPermanent()`
- `boolean isTemporary()`: Temporary channels disappear when the last client leaves.
- `int maxClients()`: Maximum clients, or -1 for unlimited.
- `int neededTalkPower()`
- `boolean isSubscribed()`: Whether you are subscribed, i.e. see the clients inside.
- `Optional<Channel> parent()`: The parent channel, empty at the top level.
- `List<Channel> children()`: Direct sub-channels, in the server's order.
- `List<String> path()`: Names from the top level down to this channel.
- `List<Client> clients()`: Visible clients in this channel.
- `Action<Void> join()`: Moves you into this channel.
- `Action<Void> join(String password)`
- `Action<Void> sendMessage(String text)`: Sends a message to this channel's chat; the server only allows it for the channel you are in.
- `Action<Void> subscribe()`
- `Action<Void> unsubscribe()`
- `ChannelEdit edit()`: Starts changing this channel: channel.edit().topic("New topic").save().
- `Action<Void> delete(boolean force)`: Deletes the channel. force: also with people in it.
- `Action<List<RemoteFile>> files(String folder)`: The files and folders in a folder of this channel; "/" is the top.
- `Action<Void> upload(Path file, String folder)`: Uploads a file into a folder of this channel, replacing one with the same name. Done when the transfer is.
- `Action<Void> createFolder(String folder)`: Creates a folder, e.g. "/pictures".

## ChannelEdit

`class com.github.ozanaaslan.ts3jbridge.api.client.ChannelEdit`

Collects changes to a channel, or the settings of a new one, until save. From Channel.edit and Server.newChannel.

- `ChannelEdit name(String name)`
- `ChannelEdit topic(String topic)`
- `ChannelEdit description(String description)`
- `ChannelEdit password(String password)`: An empty password removes it.
- `ChannelEdit maxClients(int max)`: How many people fit in; -1 for no limit.
- `ChannelEdit quality(int quality)`: From 0 to 10.
- `ChannelEdit neededTalkPower(int power)`: Talk power needed to speak in it.
- `ChannelEdit permanent()`: It stays for good.
- `ChannelEdit semiPermanent()`: It stays until the server restarts.
- `ChannelEdit temporary()`: It disappears when the last person leaves.
- `ChannelEdit under(Channel parent)`: Puts it below another channel.
- `Action<Channel> save()`: Sends everything to the server. The result is the channel.

## Client

`class com.github.ozanaaslan.ts3jbridge.api.client.Client`

One client (user) on a Server, possibly yourself. See Servers for how handles behave.

- `Server server()`
- `int id()`: The client ID on this server; it changes with every connection. Use uniqueId() to recognise people.
- `boolean exists()`: Whether this connection still sees the client.
- `boolean isSelf()`
- `String nickname()`
- `String uniqueId()`: The unique identity, the same on every server and connection.
- `Channel channel()`
- `boolean isTalking()`
- `boolean isMicrophoneMuted()`
- `boolean isSpeakersMuted()`
- `boolean isMutedByMe()`: Whether you muted this client locally.
- `boolean isRecording()`
- `boolean isAway()`
- `String awayMessage()`
- `boolean isServerQuery()`: True for ServerQuery clients (bots, scripts) rather than people.
- `String platform()`
- `String version()`
- `String country()`: Two-letter country code, may be empty.
- `String description()`
- `long databaseId()`
- `int talkPower()`
- `boolean isPrioritySpeaker()`
- `boolean isChannelCommander()`
- `List<Long> serverGroups()`: Server group IDs.
- `long channelGroup()`
- `Action<Void> sendMessage(String text)`: Sends a private message.
- `Action<Void> poke(String message)`
- `Action<Void> moveTo(Channel channel)`: Moves this client (yourself, or someone else if you have the permission).
- `Action<Void> moveTo(Channel channel, String password)`
- `Action<Void> kickFromChannel(String reason)`
- `Action<Void> kickFromServer(String reason)`
- `Action<Void> setMutedByMe(boolean muted)`: Mutes or unmutes this client for you only.
- `Action<Void> ban(long seconds, String reason)`: Bans this person. seconds 0: forever.
- `Action<Void> setDescription(String text)`: Changes the description others see for this person.
- `List<Group> groups()`: The server groups with their names.
- `boolean isInGroup(String name)`: Whether this person is in the server group with this name (upper and lower case do not matter).
- `Action<List<Permission>> permissions()`: Permissions set for this person alone, without those from groups.
- `Action<Void> setPermission(String name, int value)`: Sets a permission for this person alone.
- `Action<Void> removePermission(String name)`: Removes a permission set for this person alone.

## Contacts

`interface com.github.ozanaaslan.ts3jbridge.api.client.Contacts`

The user's contacts in TeamSpeak: who is a friend, who is blocked. Read only.

- `Relation of(String uniqueId)`: uniqueId: of the person, see Client.uniqueId()
- `boolean isFriend(Client client)`
- `boolean isBlocked(Client client)`

## Contacts.Relation

`enum com.github.ozanaaslan.ts3jbridge.api.client.Contacts.Relation`

- `FRIEND`
- `BLOCKED`
- `NONE`: Neither, or not in the contacts at all.

## Group

`record com.github.ozanaaslan.ts3jbridge.api.client.Group`

A server group or channel group. Get it from Server.group, Server.groups, Server.channelGroup or Client.groups.
 type: 0 template, 1 regular, 2 ServerQuery

- `Server server()`
- `long id()`
- `String name()`
- `Kind kind()`
- `int type()`
- `boolean isRegular()`: Whether people can be in it (not a template and not for ServerQuery).
- `Action<Void> add(Client client)`: Puts somebody into this group; a channel group is given for the channel they are in.
- `Action<Void> remove(Client client)`: Takes somebody out of this server group. For channel groups, give another group instead.
- `Action<List<Member>> members()`: Everybody in this server group, also those who are offline.
- `Action<List<Permission>> permissions()`
- `Action<Void> setPermission(String permission, int value)`
- `Action<Void> removePermission(String permission)`

## Group.Kind

`enum com.github.ozanaaslan.ts3jbridge.api.client.Group.Kind`

- `SERVER`
- `CHANNEL`

## Group.Member

`record com.github.ozanaaslan.ts3jbridge.api.client.Group.Member`

Somebody in a server group, online or not.

- `long databaseId()`
- `String nickname()`
- `String uniqueId()`

## Permission

`record com.github.ozanaaslan.ts3jbridge.api.client.Permission`

A permission and its value, as set for a group or a person.
 name: e.g. i_channel_join_power
 value: a number; 1 or 0 for permissions that start with b_
 negated: the lowest instead of the highest value counts
 skip: channel groups do not override it

- `String name()`
- `int value()`
- `boolean negated()`
- `boolean skip()`

## RemoteFile

`record com.github.ozanaaslan.ts3jbridge.api.client.RemoteFile`

A file or folder in a channel, from Channel.files.
 folder: where it is, e.g. / or /pictures/
 size: in bytes

- `Channel channel()`
- `String folder()`
- `String name()`
- `long size()`
- `Instant changed()`
- `boolean isFolder()`
- `String path()`: The full path in the channel, e.g. /pictures/cat.png.
- `Action<Void> download(Path localFolder)`: Downloads the file into a folder on this computer, replacing one with the same name. Done when it is complete.
- `Action<Void> delete()`
- `Action<Void> rename(String newName)`: Gives it another name in the same folder.

## Server

`class com.github.ozanaaslan.ts3jbridge.api.client.Server`

One server connection (server tab). See Servers for how handles behave.

- `long id()`: The connection ID ("server connection handler ID") the SDK and raw events use.
- `boolean exists()`: Whether this server tab still exists.
- `ConnectStatus status()`
- `boolean isConnected()`: Fully connected: channels and clients are known.
- `boolean isCurrent()`: Whether this is the tab the user is looking at.
- `String name()`
- `String welcomeMessage()`
- `String platform()`
- `String version()`
- `String uniqueId()`
- `List<Channel> channels()`
- `List<Channel> rootChannels()`: Channels without a parent, in the server's order.
- `Channel channel(long channelId)`: The channel with this ID (as in events), without checking that it exists.
- `Optional<Channel> channelNamed(String name)`: The first channel with exactly this name (case ignored), anywhere in the tree.
- `Optional<Channel> channelAt(String... path)`: A channel by its path from the top, e.g. channelAt("Gaming", "Room 1").
- `List<Client> clients()`: Clients this connection can see (those in subscribed channels, plus yourself).
- `Client client(int clientId)`: The client with this ID (as in events), without checking that it exists.
- `Client self()`: Yourself on this server.
- `Optional<Client> clientByUid(String uniqueId)`: A visible client by unique identity.
- `List<Client> findClients(String nicknamePart)`: Visible clients whose nickname contains this text (case ignored).
- `Channel currentChannel()`: The channel you are in.
- `Action<Void> sendMessage(String text)`: Sends a message to the server chat.
- `Action<Void> sendPluginCommand(String command, PluginTargetMode target, Client... to)`: Sends a raw text to the ts3jbridge plugin of others, who get a com.github.ozanaaslan.ts3jbridge.api.event.sdk.PluginCommandEvent. Modules usually use com.github.ozanaaslan.ts3jbridge.api.peer.Peers instead.  target: CURRENT_CHANNEL, SERVER or CLIENT  to: the receivers for CLIENT, otherwise nobody
- `void print(String text)`: Shows a line in this tab's server chat, only for you.
- `Action<Void> setNickname(String nickname)`
- `Action<Void> setAway(String messageOrNull)`: Sets you away with a message, or back (null).
- `Action<Void> setMicrophoneMuted(boolean muted)`: Mutes or unmutes your microphone on this server.
- `Action<Void> setSpeakersMuted(boolean muted)`: Mutes or unmutes your speakers on this server.
- `Action<List<Group>> groups()`: The server groups.
- `Action<List<Group>> channelGroups()`: The channel groups.
- `Action<Group> group(String name)`: A regular server group by its exact name (upper and lower case do not matter); fails if there is none.
- `Action<Group> channelGroup(String name)`: A regular channel group by its exact name; fails if there is none.
- `Action<List<Ban>> bans()`: All bans. Needs the permission to see them.
- `Action<Void> ban(String uniqueId, long seconds, String reason)`: Bans somebody who may not be online by unique ID. seconds 0: forever.
- `int myPermission(String permissionName)`: Your own value of a permission as far as the client knows it, by name, e.g. i_client_kick_from_server_power; 0 if you do not have it or the name is unknown.
- `ChannelEdit newChannel(String name)`: Starts a new channel: server.newChannel("Room").topic("Hello").save(). Temporary unless you say otherwise.

## Servers

`class com.github.ozanaaslan.ts3jbridge.api.client.Servers`

The client's server connections (one per server tab) as objects. Get it from context.teamSpeak().servers().
 All objects of this package are light handles (a connection ID plus a channel or client ID) that read their values from the client when asked, so they are always current and cost nothing to keep. A handle whose channel or client is gone answers exists() == false; other reads then throw com.github.ozanaaslan.ts3jbridge.api.sdk.TeamSpeakException. Any thread may use them.

- `static Servers of(Ts3Functions sdk)`: The object layer over these SDK functions. Without events, actions cannot be confirmed and always seem to work.
- `static Servers of(Ts3Functions sdk, EventBus events, Supplier<String> pluginId, Logger logger)`: For the runtime: actions report what the server answered. pluginId may give null until TeamSpeak has set it.
- `List<Server> all()`: Every server tab, connected or not.
- `List<Server> connected()`: Server tabs that are fully connected.
- `Optional<Server> current()`: The server tab the user is looking at.
- `Server get(long connectionId)`: The server tab with this connection ID (as in events), without checking that it exists.

## User

`class com.github.ozanaaslan.ts3jbridge.api.client.User`

A person, recognised by the unique ID and not by a connection: the same after leaving and coming back, on every server, and also while offline. Get one with TeamSpeak.user(String); keep the uniqueId() to find the person again after a restart.

- `String uniqueId()`
- `Contacts.Relation relation()`: Friend, blocked, or neither.
- `boolean isFriend()`
- `boolean isBlocked()`
- `List<Client> clients()`: Every connection of this person that you can see now, on all your servers. Empty while offline.
- `Optional<Client> clientOn(Server server)`
- `boolean isOnline()`
- `Optional<String> nickname()`: The name now, empty while offline. See lastNicknameOn for that case.
- `Action<String> lastNicknameOn(Server server)`: Asks the server for the last name it knows, also while the person is offline. Fails if it never saw them.
- `Action<Long> databaseIdOn(Server server)`: Asks the server for its number of this person, which other server functions need for people who are offline.

## Command

`class com.github.ozanaaslan.ts3jbridge.api.command.Command`

Somebody used a chat command: who, where, and the words after it.

- `MessageReceivedEvent message()`
- `Server server()`
- `Client from()`
- `boolean isOwn()`: Whether you used it yourself.
- `List<String> args()`: The words after the command.
- `String arg(int index, String fallback)`: A word after the command, counted from 0, or fallback if there are fewer.
- `int number(int index, int fallback)`: A whole number after the command, or fallback if it is missing or not a number.
- `String text()`: Everything after the command as it was written.

## CommandHandler

`interface com.github.ozanaaslan.ts3jbridge.api.command.CommandHandler`

What a chat command does.

- `Object run(Command command)`: Runs on TeamSpeak's thread, so be quick.  Returns the answer; null for none. For an com.github.ozanaaslan.ts3jbridge.api.client.Action only a failure is answered.

## Commands

`interface com.github.ozanaaslan.ts3jbridge.api.command.Commands`

Chat commands: a word with an exclamation mark, written in any chat.
 commands().add("roll", c -> 1 + new Random().nextInt(c.number(0, 6))); // !roll 20

- `Subscription add(String name, CommandHandler handler)`: A command only you can use; only you see the answer. The exclamation mark is added if it is missing.
- `Subscription addForEveryone(String name, CommandHandler handler)`: A command for everybody. Others get the answer as a message from you.

## Cancellable

`interface com.github.ozanaaslan.ts3jbridge.api.event.Cancellable`

An event whose default action can be prevented, e.g. hiding an incoming text message or poke. Cancellation only has an effect if the handler runs synchronously on the TeamSpeak thread that fired the event.

- `boolean isCancelled()`
- `void setCancelled(boolean cancelled)`

## Event

`class com.github.ozanaaslan.ts3jbridge.api.event.Event`

Base class of every event. Modules can define and post their own events by extending this class.

- `String eventName()`: Name used in logs and diagnostics.

## EventBus

`interface com.github.ozanaaslan.ts3jbridge.api.event.EventBus`

Publishes TeamSpeak events and module-defined events. Each module gets its own view of the bus, so everything it registers is cleaned up when it is disabled or reloaded.

- `Subscription subscribe(Class<T> type, Consumer<? super T> handler)`
- `Subscription subscribe(Class<T> type, EventPriority priority, boolean ignoreCancelled, Consumer<? super T> handler)`
- `void registerListener(Object listener)`: Registers every Subscribe-annotated method of the given object.
- `void unregisterListener(Object listener)`
- `T post(T event)`: Delivers an event to all handlers on the calling thread and returns it, so the caller can inspect cancellation or other results.

## EventPriority

`enum com.github.ozanaaslan.ts3jbridge.api.event.EventPriority`

Handlers run from LOWEST to MONITOR. MONITOR handlers should only observe, never modify.

- `LOWEST`
- `LOW`
- `NORMAL`
- `HIGH`
- `HIGHEST`
- `MONITOR`

## HighFrequencyEvent

`interface com.github.ozanaaslan.ts3jbridge.api.event.HighFrequencyEvent`

Marks opt-in events (audio processing, client log lines). They are fired only while some handler is subscribed to that exact event type, and never delivered to handlers of general types like Event.

## Subscribe

`annotation com.github.ozanaaslan.ts3jbridge.api.event.Subscribe`

Marks a method of a listener object as an event handler. The method must take exactly one parameter: the event type it handles (subclasses are delivered too). Register the object with EventBus.registerListener.
 @Subscribe public void onConnect(ConnectStatusChangeEvent event) { ... }

## Subscription

`interface com.github.ozanaaslan.ts3jbridge.api.event.Subscription`

Handle for a registered handler. All handlers of a module are removed automatically when it is disabled.

- `void unsubscribe()`

## ClientJoinedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.client.ClientJoinedEvent`

Someone connected to the server (into a channel you can see).

- `Client client()`
- `Channel channel()`

## ClientLeftEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.client.ClientLeftEvent`

Someone left the server. The client is gone by now, so this event carries what was known about them instead of a com.github.ozanaaslan.ts3jbridge.api.client.Client.

- `int clientId()`
- `String nickname()`: Their nickname, or "" if the client no longer knew it.
- `String uniqueId()`: Their unique identity, or "" if the client no longer knew it.
- `Channel fromChannel()`
- `Reason reason()`
- `String message()`: Their leave message, or the kick/ban reason.
- `String byName()`: Who kicked or banned them, or null.

## ClientLeftEvent.Reason

`enum com.github.ozanaaslan.ts3jbridge.api.event.client.ClientLeftEvent.Reason`

- `LEFT`: Disconnected on their own.
- `TIMEOUT`: Connection timed out.
- `KICKED`
- `BANNED`

## ClientMovedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.client.ClientMovedEvent`

Someone (maybe you) changed channel: on their own, moved by someone, or kicked from the channel.

- `Client client()`
- `Channel from()`
- `Channel to()`
- `Client by()`: Who moved or kicked them, or null if they moved themselves.
- `boolean wasKicked()`: Whether they were kicked out of from().
- `String message()`: Move or kick message, may be empty.
- `boolean isSelf()`: Whether you are the one who changed channel.

## MessageReceivedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.client.MessageReceivedEvent`

A chat message: private, channel or server chat. Your own messages arrive too (isOwn()). To hide a message from the chat window, cancel the raw event.sdk.TextMessageEvent instead.

- `Kind kind()`
- `Client from()`: The sender.
- `String fromName()`
- `String fromUniqueId()`
- `String text()`: The message, with BBCode as sent.
- `boolean isOwn()`: Whether you sent it.
- `Action<Void> reply(String text)`: Replies where the message came from: privately, in the channel or in the server chat.

## MessageReceivedEvent.Kind

`enum com.github.ozanaaslan.ts3jbridge.api.event.client.MessageReceivedEvent.Kind`

- `PRIVATE`
- `CHANNEL`
- `SERVER`

## PokedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.client.PokedEvent`

Someone poked you. To hide the poke, cancel the raw event.sdk.ClientPokeEvent instead.

- `Client from()`
- `String fromName()`
- `String message()`

## ServerConnectedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.client.ServerConnectedEvent`

A server tab finished connecting: channels and clients are now known.

## ServerDisconnectedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.client.ServerDisconnectedEvent`

A server tab lost or closed its connection.

- `int errorCode()`: 0 if you disconnected yourself, otherwise the SDK error code.
- `String errorName()`

## ServerEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.client.ServerEvent`

Base of the friendly events: what happened, already turned into Server, com.github.ozanaaslan.ts3jbridge.api.client.Channel and com.github.ozanaaslan.ts3jbridge.api.client.Client objects. The raw SDK events (package event.sdk) still arrive as well; these are posted right after them.

- `Server server()`

## TalkingChangedEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.client.TalkingChangedEvent`

Someone (maybe you) started or stopped talking. Fires often: keep handlers short.

- `Client client()`
- `boolean isTalking()`
- `boolean isWhisper()`: Whether you receive this as a whisper.

## ConnectionEvent

`class com.github.ozanaaslan.ts3jbridge.api.event.connection.ConnectionEvent`

An event that belongs to one server connection (server tab) of the client.

- `long connectionId()`: The server connection handler ID (one per server tab).

## Hooks

`interface com.github.ozanaaslan.ts3jbridge.api.hook.Hooks`

The places where the TeamSpeak client itself asks plugins for additions: right-click menus, hotkeys and the info panel. Everything is removed when the module stops.
 TeamSpeak asks for menu entries and hotkeys only once, while it loads the plugin. Register them in onEnable(). An entry that is new because the module was installed or changed while TeamSpeak was running shows up after the next start of TeamSpeak (the log says so).
 Handlers run on TeamSpeak's main thread: keep them short.

- `Subscription clientMenu(String text, Consumer<Client> onClick)`: Adds an entry to the right-click menu of clients; the handler gets the clicked client.
- `Subscription channelMenu(String text, Consumer<Channel> onClick)`: Adds an entry to the right-click menu of channels; the handler gets the clicked channel.
- `Subscription hotkey(String id, String description, Runnable action)`: Offers an action in TeamSpeak's hotkey settings, where the user binds a key to it.  id: short and stable (letters, digits, . _ -): the user's key binding refers to it  description: what the user sees in the hotkey settings
- `Subscription clientInfo(Function<Client, String> text)`: Adds text (BBCode allowed) to the info panel while a client is selected. Return null for nothing. Called often: answer from memory, never wait.
- `Subscription channelInfo(Function<Channel, String> text)`: Like clientInfo, while a channel is selected.
- `Subscription serverInfo(Function<Server, String> text)`: Like clientInfo, while the server is selected.

## Logger

`interface com.github.ozanaaslan.ts3jbridge.api.log.Logger`

Logger handed to every module. Messages end up in ts3jbridge/logs/latest.log and, from INFO upwards, in the TeamSpeak client log.
 Messages support {} placeholders: logger.info("Joined {", name)}. A trailing Throwable argument is logged with its stack trace.
 DEBUG messages are only kept while the user has ticked "Detailed log" for the module in the module manager, so they may be many. Never log what people say, addresses or passwords.

- `void log(Level level, String message, Object... args)`
- `void debug(String message, Object... args)`
- `void info(String message, Object... args)`
- `void warn(String message, Object... args)`
- `void error(String message, Object... args)`
- `boolean isDetailed()`: Whether DEBUG messages are kept at the moment; to skip work that is only done for them.
- `String name()`

## Logger.Level

`enum com.github.ozanaaslan.ts3jbridge.api.log.Logger.Level`

- `DEBUG`
- `INFO`
- `WARN`
- `ERROR`

## Module

`class com.github.ozanaaslan.ts3jbridge.api.module.Module`

Base class of a ts3jbridge module. The class named as main in the module's module.json must extend it and have a public no-arg constructor.
 Lifecycle: onLoad() for every module (in dependency order), then onEnable(), and onDisable() in reverse order when the module is unloaded, reloaded or TeamSpeak shuts down.

- `void initialize(ModuleContext context)`: Called by the runtime before onLoad(); not for module code.
- `void onLoad()`: Early setup that must happen before any module is enabled.
- `void onEnable()`: Register listeners, start work.
- `void onDisable()`: Stop work. Listeners and subscriptions are removed automatically afterwards.
- `ModuleContext context()`
- `ModuleDescriptor descriptor()`
- `Logger logger()`
- `EventBus events()`
- `TeamSpeak teamSpeak()`
- `Ui ui()`
- `Hooks hooks()`
- `Audio audio()`
- `Widgets widgets()`
- `Commands commands()`: Chat commands such as !roll.
- `Peers peers()`: Messages to the same module in other people's clients.
- `Settings settings()`: Options the user can change in the module manager.
- `Store store()`: Values that survive a restart.
- `Timers timers()`: Do something later or repeatedly.
- `void show(Object text)`: Writes a line into the current chat tab. Only you see it, nothing is sent. BBCode works.
- `Path dataFolder()`

## ModuleContext

`interface com.github.ozanaaslan.ts3jbridge.api.module.ModuleContext`

Everything the runtime provides to one module.

- `ModuleDescriptor descriptor()`
- `Logger logger()`
- `EventBus events()`: Event bus view owned by this module.
- `TeamSpeak teamSpeak()`
- `Path dataFolder()`: Per-module folder for configuration and data (ts3jbridge/config/<module id>), created on first access.
- `ModuleRegistry modules()`: Information about the other installed modules.
- `Ui ui()`: The TeamSpeak client's user interface (menus, docks, windows, sections).
- `Hooks hooks()`: Right-click menus, hotkeys and the info panel.
- `Audio audio()`: Voice effects, sounds and 3D positions.
- `Widgets widgets()`: Small panels in the info area of the TeamSpeak window.
- `Commands commands()`: Chat commands.
- `Peers peers()`: Messages to the same module in other people's clients.
- `Settings settings()`: Options on the module's page in the module manager.
- `Store store()`: Values that survive a restart.
- `Timers timers()`: Later and repeated actions.

## ModuleDescriptor

`interface com.github.ozanaaslan.ts3jbridge.api.module.ModuleDescriptor`

Parsed contents of a module's module.json.

- `String id()`: Unique ID: lowercase letters, digits, '.', '-' and '_'.
- `String name()`
- `String version()`
- `String description()`
- `List<String> authors()`
- `String mainClass()`: Fully qualified name of the class extending Module.
- `List<String> depends()`: Modules that must be present and are enabled before this one.
- `List<String> softDepends()`: Modules that are enabled before this one if present.

## ModuleInfo

`interface com.github.ozanaaslan.ts3jbridge.api.module.ModuleInfo`

Read-only view of an installed module.

- `ModuleDescriptor descriptor()`
- `ModuleState state()`
- `Path file()`
- `Optional<String> failure()`: Why the module is in state ModuleState.FAILED.
- `Optional<Module> instance()`: The module instance, if it is loaded. Useful to talk to a dependency directly.

## ModuleRegistry

`interface com.github.ozanaaslan.ts3jbridge.api.module.ModuleRegistry`

- `List<? extends ModuleInfo> all()`
- `Optional<? extends ModuleInfo> find(String id)`
- `Optional<T> instance(String id, Class<T> type)`: The loaded instance of a module, cast to its main class.

## ModuleState

`enum com.github.ozanaaslan.ts3jbridge.api.module.ModuleState`

- `DISCOVERED`: Found, not loaded yet.
- `LOADED`
- `ENABLED`
- `DISABLED`
- `FAILED`: Loading or enabling failed; see ModuleInfo.failure().

## Peers

`interface com.github.ozanaaslan.ts3jbridge.api.peer.Peers`

Talks to the same module in other people's clients, without anything showing up in the chat. Only people who have ts3jbridge and this module receive it.
 The text can hold up to MAX_BYTES bytes (UTF-8). It travels through the server as a few small commands, so send changes, not a constant stream: servers disconnect clients that send too much.
 Anybody can send anything here. Treat what arrives like a chat message from a stranger.

- `int MAX_BYTES`
- `Action<Void> send(String text)`: To everybody in your current channel.
- `Action<Void> sendToChannel(Server server, String text)`: To everybody in your channel on this server, also while another server's tab is in front.
- `Action<Void> sendToServer(Server server, String text)`: To everybody on this server.
- `Action<Void> sendTo(Client client, String text)`: To one person.
- `Subscription onMessage(BiConsumer<Client, String> handler)`: Calls the handler with sender and text. What you send yourself does not come back.

## Setting

`interface com.github.ozanaaslan.ts3jbridge.api.settings.Setting`

One option of a module. The value is saved by itself.

- `T get()`: The current value.
- `void set(T value)`: Changes it like the user would.
- `Setting<T> help(String text)`: A sentence shown below the option in the module manager.
- `Setting<T> onChange(Consumer<? super T> handler)`: Runs with the new value after a change, on the module's own thread.

## Settings

`interface com.github.ozanaaslan.ts3jbridge.api.settings.Settings`

Options the user can change in the module manager, on the module's "Settings" page. Create them in onEnable; they appear in that order.
 Setting<String> greeting = settings().text("greeting", "Greeting", "Hello!"); show(greeting.get()); 
 id is the name in settings.json and must stay the same between versions.

- `Setting<Boolean> check(String id, String label, boolean fallback)`: A checkbox.
- `Setting<String> text(String id, String label, String fallback)`: A line of text. Saved as plain text, so not meant for passwords.
- `Setting<Integer> number(String id, String label, int fallback, int min, int max)`: A whole number from min to max.
- `Setting<String> choice(String id, String label, String fallback, String... options)`: One of several texts.

## Store

`interface com.github.ozanaaslan.ts3jbridge.api.store.Store`

Values that survive a restart, in store.json in the module's folder. Every set saves right away, so do not use it many times per second. Any thread may use it.

- `String get(String key, String fallback)`: The saved text, or fallback if there is none. The other get methods work the same way.
- `int get(String key, int fallback)`
- `double get(String key, double fallback)`
- `boolean get(String key, boolean fallback)`
- `List<String> get(String key, List<String> fallback)`: A list of texts.
- `void set(String key, Object value)`: Saves a text, number, boolean, or a list or map of those.
- `void remove(String key)`
- `Set<String> keys()`

## Timers

`interface com.github.ozanaaslan.ts3jbridge.api.time.Timers`

Does things later or again and again. Everything runs on one thread of the module's own, one after the other, and ends with the module.

- `Subscription after(double seconds, Runnable action)`: Runs once after some seconds.
- `Subscription every(double seconds, Runnable action)`: Runs every so many seconds, the first time after that time. At least 0.05 seconds.

## Badge

`interface com.github.ozanaaslan.ts3jbridge.api.ui.Badge`

A small symbol right behind somebody's name in the channel tree, see Ui.badge.

- `Badge show(BufferedImage picture)`: Shows this picture, as high as the row; null hides it. Draw it about 48 pixels high, so that it is sharp on every screen.
- `void remove()`

## Bubble

`interface com.github.ozanaaslan.ts3jbridge.api.ui.Bubble`

A small text next to somebody in the channel tree, see Ui.bubble.

- `Bubble setText(String text)`: Shows this text; an empty one hides the bubble. Plain text, long texts are wrapped.
- `void remove()`

## ChatArea

`interface com.github.ozanaaslan.ts3jbridge.api.ui.ChatArea`

The chat at the bottom of the TeamSpeak window: its tabs, and the field where the user writes. A module can show a page of its own in the place of the text, while the tabs, the field and the text below stay as they are.

- `WebPanel cover(Path page)`: A local HTML file over the text of the chat, hidden until Panel.setVisible. One page for all tabs; what it shows is up to the module (see onTab). While it is visible, its right edge has no scroll bar of TeamSpeak.  Throws UnsupportedOperationException: if Ui.hasBrowser() is false
- `Subscription onTab(Consumer<Tab> handler)`: Gets the tab in front, now and whenever that changes.
- `Subscription onSend(Predicate<String> handler)`: Gets the text when the user presses Enter, on TeamSpeak's UI thread. If the handler returns true, the field is emptied and TeamSpeak sends nothing. Commands (with "/") never come here.
- `Subscription onFiles(Predicate<List<Path>> handler)`: Gets files that the user drops on the page, and files or a picture that they paste into the field (a picture as a temporary PNG file). On TeamSpeak's UI thread; if the handler returns false, TeamSpeak does what it usually does.
- `void insert(String text)`: Writes into the field at the cursor, and puts the focus there.
- `void openPrivate(long server, int clientId, String uniqueId, String name, boolean front)`: Opens the tab of a private chat with this person, unless there is one. In the background it is marked like after a new message, and the taskbar blinks if TeamSpeak is not in front.
- `UiAction button(String text, String toolTip, Runnable onClick)`: A small button next to the tabs. Hidden while the text is empty.

## ChatArea.Kind

`enum com.github.ozanaaslan.ts3jbridge.api.ui.ChatArea.Kind`

- `PRIVATE`
- `CHANNEL`
- `SERVER`

## ChatArea.Tab

`record com.github.ozanaaslan.ts3jbridge.api.ui.ChatArea.Tab`

A tab.
 server: the connection ID
 uniqueId: of the other person in a private chat, otherwise empty

- `long server()`
- `Kind kind()`
- `String uniqueId()`

## ClassInfo

`record com.github.ozanaaslan.ts3jbridge.api.ui.ClassInfo`

What Qt knows about a class of the client.
 className: most derived class
 hierarchy: the class and its base classes, most derived first
 methods: signals, slots and invokable methods, own and inherited
 properties: properties, own and inherited

- `String className()`
- `List<String> hierarchy()`
- `List<MethodInfo> methods()`
- `List<PropertyInfo> properties()`
- `List<MethodInfo> signals()`
- `List<MethodInfo> slots()`
- `List<MethodInfo> ownMethods()`: Methods declared by className itself, not by Qt's base classes.
- `Optional<MethodInfo> method(String nameOrSignature)`
- `Optional<PropertyInfo> property(String name)`
- `String toText()`: Several lines: hierarchy, then each method and property.

## ClientAction

`interface com.github.ozanaaslan.ts3jbridge.api.ui.ClientAction`

A built-in action of the TeamSpeak client (a menu entry such as Connect or Away).

- `void trigger()`: Runs the action as if the user had clicked it.
- `Subscription onTriggered(Runnable listener)`: Called on TeamSpeak's UI thread whenever the action runs (by the user, a shortcut or trigger()).

## ClientObject

`interface com.github.ozanaaslan.ts3jbridge.api.ui.ClientObject`

Handle to one live object of the client (see ClientObjects). Name, class and class information are captured when the handle is made; everything else goes to the live object on TeamSpeak's UI thread. Once the client deletes the object, calls complete exceptionally and isAlive() is false.
 Values: Java strings, numbers and booleans are converted to and from their Qt types; other objects of the client come back as ClientObjects; any other Qt value is handed over as the QtJambi object (usable with Ui.withQt).

- `String className()`: Most derived class name, e.g. "ServerViewManager".
- `String objectName()`: The object's objectName (often empty).
- `List<String> classHierarchy()`: The class and its base classes, most derived first.
- `ClassInfo classInfo()`: Signals, slots, other invokable methods and properties of the object's class.
- `boolean inherits(String className)`: Whether the object's class is className or derives from it.
- `boolean isAlive()`
- `CompletableFuture<Object> invoke(String method, Object... args)`: Calls a slot or invokable method by name or signature, e.g. invoke("setVisible", true). Completes with the return value (or null).
- `CompletableFuture<Object> property(String name)`: Reads a property, e.g. property("windowTitle"). Also reads dynamic properties.
- `CompletableFuture<Boolean> setProperty(String name, Object value)`: Writes a property; completes with whether Qt accepted it.
- `Subscription on(String signal, SignalHandler handler)`: Connects handler to a signal of this object, by name or signature. Removed when the object or the module goes away.
- `Subscription intercept(String eventType, EventInterceptor handler)`: Shows handler every event of one type before this object gets it, and lets it cancel the event. Types are the names of QEvent::Type: MouseButtonPress, KeyPress, Close, Show, ContextMenu, ... Removed when the module stops.
- `Subscription change(String property, Object value)`: Sets a property until the subscription ends or the module stops, then puts the old value back (unless the client has set a new one itself), e.g. change("visible", false) or change("styleSheet", "color: red").
- `CompletableFuture<List<ItemRow>> items()`: What a list, table, tree or combo box shows (or an item model contains), up to 20,000 rows.
- `CompletableFuture<Boolean> selectItem(boolean activate, String... path)`: Selects the row with these first-column texts, from the top level down, and with activate also double-clicks it. Completes with whether there is such a row.
- `CompletableFuture<Void> click()`: Clicks a button, a menu entry (QAction) or the middle of any other element, without moving the mouse.
- `CompletableFuture<Void> type(String text)`: Types text into the element.
- `CompletableFuture<Void> press(String key)`: Presses a key in the element, e.g. "Return" or "Ctrl+A". Does not trigger menu shortcuts; click their action.
- `CompletableFuture<List<ClientObject>> children()`: The direct children.
- `CompletableFuture<Optional<ClientObject>> parent()`
- `void highlight()`: Briefly outlines the object on screen if it is a visible widget (for finding things).

## ClientObjects

`interface com.github.ozanaaslan.ts3jbridge.api.ui.ClientObjects`

The live objects of the TeamSpeak client, reached through Qt's meta-object system: find them by class or object name, connect to their signals, call their slots and read or write their properties, all by name. This reaches much of what the plugin SDK does not offer.
 Names come from the client itself (see the object explorer in the module manager, or describeClass). They are not a stable API: a different client version may rename or remove them. Signals and calls that do not exist fail with an exception, they never crash the client. TeamSpeak 3.6.2 is the last TS3 release, so in practice the names stay put.
 Threading. Everything may be called from any thread; futures complete on TeamSpeak's UI thread. Signal handlers also run on the UI thread, while the client is waiting: keep them short and never block in them.

- `CompletableFuture<List<ClientObject>> ofClass(String className)`: All objects whose class, or one of its base classes, is className, e.g. "ServerViewManager".
- `CompletableFuture<Optional<ClientObject>> first(String className)`: The first object of className, if there is one.
- `CompletableFuture<List<ClientObject>> named(String objectName)`: All objects with this objectName.
- `CompletableFuture<ClientObject> application()`: The application object (TS3Application).
- `CompletableFuture<ClientObject> mainWindow()`: The main window (MainWindow).
- `CompletableFuture<ObjectNode> tree()`: A snapshot of every object: the application, all top-level windows and their children.
- `Subscription onSignal(String className, String signal, SignalHandler handler)`: Connects handler to signal on every object of className, including objects created later (they are picked up within about a second). signal is a name ("serverStatusChanged") or a full signature ("serverStatusChanged(uint64,int)").
- `CompletableFuture<Optional<ClassInfo>> describeClass(String className)`: Class, base classes, signals, slots and properties of a class that currently has a live object.
- `Subscription onObject(String className, Consumer<ClientObject> handler)`: Calls handler on the UI thread for every object of this class (or a subclass): those that exist now, and later ones as they appear, e.g. "QDialog" for every dialog the client opens. New objects are noticed when a window gets the focus and otherwise every few seconds, so an object that lives only for a moment can be missed.
- `Subscription intercept(String className, String eventType, EventInterceptor handler)`: ClientObject.intercept on every object of this class, also later ones (see onObject).
- `Subscription change(String className, String property, Object value)`: ClientObject.change on every object of this class, also later ones (see onObject).

## ConnectRequest

`record com.github.ozanaaslan.ts3jbridge.api.ui.ConnectRequest`

What the user entered in TeamSpeak's connect dialog, see Ui.onConnect.
 address: without the scheme, as it was written, for example voice.example.com:9797
 nickname: may be empty
 password: of the server, may be empty
 privilegeKey: may be empty
 newTab: the user chose "In New Tab"

- `String address()`
- `String nickname()`
- `String password()`
- `String privilegeKey()`
- `boolean newTab()`

## DockArea

`enum com.github.ozanaaslan.ts3jbridge.api.ui.DockArea`

- `LEFT`
- `RIGHT`
- `TOP`
- `BOTTOM`

## EventInterceptor

`interface com.github.ozanaaslan.ts3jbridge.api.ui.EventInterceptor`

Sees an event before the client does. Runs on TeamSpeak's UI thread, so it must be quick.

- `void intercept(InterceptedEvent event)`

## FilePicker

`class com.github.ozanaaslan.ts3jbridge.api.ui.FilePicker`

The file dialog of the system: Explorer on Windows, and on Linux the one of the desktop (GNOME, KDE, ...), also from inside a Flatpak. Every method waits for the user. On Swing's thread windows go on being drawn meanwhile.
 List<Path> sounds = FilePicker.open(panel, "Add sounds", true, "Sounds", "mp3", "wav");

- `static void use(Native way)`: For ts3jbridge itself.
- `static List<Path> open(Component parent, String title, boolean many, String kind, String... endings)`: Asks for files to open.  parent: something in the window it belongs to; may be null  kind: what the files are, for example "Sounds"; without endings it does not matter  Returns empty if the user cancelled
- `static List<Path> open(Component parent, String title, boolean many)`: Asks for files of any kind.
- `static Path save(Component parent, String title, Path suggested)`: Asks where to save a file.  suggested: the folder with a name  Returns null if the user cancelled

## FilePicker.Native

`interface com.github.ozanaaslan.ts3jbridge.api.ui.FilePicker.Native`

For ts3jbridge itself: the way to the dialog of the system.

- `List<Path> show(Request request)`: Returns empty if the user cancelled, null if there is no such dialog here

## FilePicker.Request

`record com.github.ozanaaslan.ts3jbridge.api.ui.FilePicker.Request`

What is asked for.
 save: whether a name for a new file is asked for
 many: whether several files may be chosen
 start: the folder to begin in, for saving with the suggested name; may be null
 kind: what the files are, for example "Sounds"
 endings: without dots; empty for all files

- `String title()`
- `boolean save()`
- `boolean many()`
- `Path start()`
- `String kind()`
- `List<String> endings()`

## InterceptedEvent

`class com.github.ozanaaslan.ts3jbridge.api.ui.InterceptedEvent`

Something about to happen to one object of the client: a mouse press, a key, a window closing... cancel() keeps the client from ever seeing it. The values are a snapshot.

- `ClientObject target()`: The object the event is meant for.
- `String type()`: Name of the Qt event type, e.g. "MouseButtonPress".
- `int x()`: Mouse position inside the object; 0 for other events.
- `int y()`
- `String button()`: "LeftButton", "RightButton", ...; empty for other events.
- `String key()`: The key with its modifiers, e.g. "Ctrl+F"; empty for other events and in password fields.
- `String text()`: The text the key types; empty for other events and in password fields.
- `void cancel()`: The client does not get this event.
- `boolean isCancelled()`

## ItemRow

`record com.github.ozanaaslan.ts3jbridge.api.ui.ItemRow`

One row of a list, table or tree of the client: the displayed text of each column, and the rows below it.

- `List<String> cells()`
- `List<ItemRow> children()`
- `String text()`: The text of the first column.

## KnownObjects

`class com.github.ozanaaslan.ts3jbridge.api.ui.KnownObjects`

Names of client classes and signals found in TeamSpeak 3.6.2 that the plugin SDK does not expose, for use with ClientObjects. Read the explorer in the module manager for everything else. Argument types are given as the client declares them.

- `String APPLICATION`: The application. Slots: showMainWindow(); signal-like slots run on startup and quit.
- `String MAIN_WINDOW`: The main window. Signals: SERVER_LOG_MESSAGE, TRANSFER_COMPLETED, toTray(), fromTray().
- `String SERVER_VIEW_MANAGER`: Owns the server tabs. Signals: SERVER_STATUS_CHANGED, CURRENT_SERVER_VIEW_CHANGED, closeServerView.
- `String SERVER_VIEW`: One server tab (channel tree, info panel, chat).
- `String CHAT_TAB_WIDGET`: The chat area with its tabs. Signal: fireContextMenu(uint64,QWidget*,bool,QString,QString).
- `String CHAT_LINE_EDIT`: The chat input line.
- `String BOOKMARKS_MANAGER`: Bookmarks.
- `String HOTKEY_PROFILE_MANAGER`: Hotkey profiles.
- `String SERVER_STATUS_CHANGED`: serverStatusChanged(uint64 scHandlerID, int newStatus) on SERVER_VIEW_MANAGER.
- `String CURRENT_SERVER_VIEW_CHANGED`: current_serverview_changed(ServerView*) on SERVER_VIEW_MANAGER: the user switched server tabs.
- `String SERVER_LOG_MESSAGE`: serverLogMessage(uint64 scHandlerID, QString logMsg) on MAIN_WINDOW: every line of the server log tab.
- `String TRANSFER_COMPLETED`: transferCompleted(...) on MAIN_WINDOW: a file transfer finished.

## LinkClick

`record com.github.ozanaaslan.ts3jbridge.api.ui.LinkClick`

A click on a link in TeamSpeak, see Ui.onLink.
 address: the whole one, for example shadow://voice.example.com; written by a stranger
 uniqueId: of the person who wrote the message with the link, or empty if the link is somewhere else or its writer is not known

- `String address()`
- `String uniqueId()`

## Look

`class com.github.ozanaaslan.ts3jbridge.api.ui.Look`

Colours, shapes and controls for flat Swing windows. Everything starts from the colours Swing has at that moment, which follow TeamSpeak's skin and the system, light or dark. A module can extend it with shapes of its own.

- `double CORNER`
- `static Color background()`
- `static Color text()`
- `static Color highlight()`
- `static Color quiet()`
- `static Color card()`: A surface a little above the background.
- `static Color line()`
- `static boolean dark()`
- `static boolean plain()`: High contrast: no tints, clear outlines.
- `static Color mix(Color a, Color b, double t)`
- `static Graphics2D smooth(Graphics g)`
- `static RoundRectangle2D round(double x, double y, double w, double h, double corner)`
- `static void ring(Graphics2D g, Component c, Color color, double width, double corner)`
- `double ROUND`: Corners of cards.
- `Color RED`
- `static void slimScrollBar(JScrollBar bar)`: A thin scroll bar without arrows.
- `static Font bold(Component c)`
- `static Font small(Component c)`

## Look.Card

`class com.github.ozanaaslan.ts3jbridge.api.ui.Look.Card`

A surface with round corners.

## Look.Choice

`class com.github.ozanaaslan.ts3jbridge.api.ui.Look.Choice`

A flat list to choose from.

- `Choice<T> as(Function<T, String> name)`: Shows the values like this.

## Look.FieldBorder

`class com.github.ozanaaslan.ts3jbridge.api.ui.Look.FieldBorder`

The outline of a text field, with room around the text.

## Look.Flat

`class com.github.ozanaaslan.ts3jbridge.api.ui.Look.Flat`

A flat button; the main one is filled with the highlight colour.

- `new Flat(String text, boolean main, Color color, Runnable action)`: color: what the main one is filled with instead

## Look.Slim

`class com.github.ozanaaslan.ts3jbridge.api.ui.Look.Slim`

A thin slider with a round knob.

- `new Slim(int min, int max, int value, boolean over)`: over: a white one, over a video

## Look.Toggle

`class com.github.ozanaaslan.ts3jbridge.api.ui.Look.Toggle`

On or off, with its text beside it.

## MenuRef

`interface com.github.ozanaaslan.ts3jbridge.api.ui.MenuRef`

A menu of the client's menu bar, or a submenu.

- `UiAction addAction(String text, Runnable onClick)`: Adds an entry at the end of the menu.
- `UiAction insertAction(String beforeText, String text, Runnable onClick)`: Adds an entry right before the entry with this visible text (or at the end if there is none).
- `UiAction addCheck(String text, boolean checked, Consumer<Boolean> onChange)`: Adds an entry with a tick box. A click changes the tick, then onChange gets the new state.
- `void addSeparator()`: Adds a separator line; removed together with the module's other entries.
- `MenuRef addSubMenu(String title)`: Adds a submenu owned by the module.
- `void onAboutToShow(Runnable action)`: Called every time just before the menu opens (to update texts, enable entries, ...).

## MethodInfo

`record com.github.ozanaaslan.ts3jbridge.api.ui.MethodInfo`

A signal, slot or invokable method.
 declaringClass: class that declares it
 kind: what it is
 name: plain name, e.g. "serverStatusChanged"
 signature: normalized signature, e.g. "serverStatusChanged(uint64,int)"
 parameterTypes: C++ type names
 parameterNames: names from the source (may be empty strings)
 returnType: C++ return type ("void" if none)
 access: "public", "protected" or "private"

- `String declaringClass()`
- `Kind kind()`
- `String name()`
- `String signature()`
- `List<String> parameterTypes()`
- `List<String> parameterNames()`
- `String returnType()`
- `String access()`
- `boolean matches(String nameOrSignature)`: Whether nameOrSignature names this method (plain name, or signature ignoring spaces).

## MethodInfo.Kind

`enum com.github.ozanaaslan.ts3jbridge.api.ui.MethodInfo.Kind`

- `SIGNAL`
- `SLOT`
- `METHOD`
- `CONSTRUCTOR`

## ObjectNode

`record com.github.ozanaaslan.ts3jbridge.api.ui.ObjectNode`

One object in a ClientObjects.tree() snapshot, with its children at that moment.

- `ClientObject object()`
- `List<ObjectNode> children()`
- `String label()`: ClassName "objectName", for display.

## Panel

`interface com.github.ozanaaslan.ts3jbridge.api.ui.Panel`

Swing content shown inside TeamSpeak (dock, window or embedded section).

- `Panel setTitle(String title)`
- `Panel setVisible(boolean visible)`
- `Panel show()`: Brings a window, dock or tab to the front and shows it.
- `Panel reload()`: Throws the content away and builds it anew in the same place, for example when it was not drawn properly.
- `Panel onClosed(Runnable action)`: Called on the Swing thread when the user closes the window or dock (not when the module removes it).
- `void remove()`

## Placement

`enum com.github.ozanaaslan.ts3jbridge.api.ui.Placement`

Where embedded content goes relative to a Section.

- `BEFORE`: Before the section (left of it or above it, depending on its container).
- `AFTER`: After the section (right of it or below it).
- `TAB`: As a new tab, for sections that are tab widgets (Section.CHAT_TABS, Section.SERVER_TABS); otherwise like AFTER.

## PropertyInfo

`record com.github.ozanaaslan.ts3jbridge.api.ui.PropertyInfo`

A Qt property.
 declaringClass: class that declares it
 name: property name
 type: C++ type name
 readable: can be read
 writable: can be written
 notifySignal: signal emitted on change ("" if none)

- `String declaringClass()`
- `String name()`
- `String type()`
- `boolean readable()`
- `boolean writable()`
- `String notifySignal()`

## QtCallback

`interface com.github.ozanaaslan.ts3jbridge.api.ui.QtCallback`

Direct Qt access. mainWindow is an io.qt.widgets.QMainWindow (QtJambi 5.15). Compile against io.qtjambi:qtjambi with scope provided. Runs on TeamSpeak's UI thread; widgets you create are not removed automatically, so clean them up in onDisable.

- `void run(Object mainWindow)`

## Section

`enum com.github.ozanaaslan.ts3jbridge.api.ui.Section`

Named parts of the TeamSpeak 3 main window.

- `TOOL_BAR`: Main toolbar (Away, Mute, ...). Content is added as toolbar widgets.
- `STATUS_BAR`: Status bar at the bottom. Placement.BEFORE: left side, otherwise right side.
- `CHAT`: The whole chat area (tabs and input line), part of the main vertical splitter.
- `CHAT_TABS`: The chat tab widget; Placement.TAB adds a tab next to Server/Channel chat.
- `CHAT_INPUT`: The chat input line.
- `SERVER_TABS`: The area with the server tabs (channel tree and info panel), part of the main vertical splitter. Placement.TAB adds a tab next to the servers. While it is in front, no server is the current one.
- `CHANNEL_TREE`: The channel tree of each server tab.
- `INFO_PANEL`: The info panel of each server tab (right of the channel tree).
- `boolean perServerTab()`: Whether the section exists once per server tab (content is created for every tab).

## ServerPage

`interface com.github.ozanaaslan.ts3jbridge.api.ui.ServerPage`

A tab next to the servers that looks and works like one: the tree with TeamSpeak's own icons, the information about what is selected beside it, and the chat below, for connections that are not TeamSpeak's.
 While it is in front, the field under the chat and the toolbar's buttons for the microphone and the speakers belong to it. All texts are plain, never HTML. Every method may be called from any thread; handlers run on TeamSpeak's UI thread and must return quickly.

- `ServerPage show()`: Brings the tab to the front.
- `boolean isInFront()`: Whether the user sees this tab now, and not that of a server.
- `ServerPage setTitle(String title)`
- `ServerPage setBanner(Path picture, String link)`: A picture above the information, such as the banner of the server; made smaller if there is less room.  picture: null for none  link: the web address a click opens, or empty
- `ServerPage setRows(List<Row> rows)`: The whole tree. Only what is different changes, so this may be called often.
- `ServerPage openChat(String chat, Icon icon, String title, boolean front)`: One more tab of the chat, or another title for one that is there. The first tab has the ID "" and the title of the page, and is always there. Private ones, with the icon of a person, can be closed by the user.  front: whether it comes to the front
- `ServerPage closeChat(String chat)`
- `boolean hasChat(String chat)`: Whether it has a tab now; the user can close all but that of the server.
- `ServerPage onChat(Consumer<String> handler)`: Gets the ID of the tab of the chat in front whenever that changes.
- `ServerPage event(Tone tone, String text)`: A line in the first tab of the chat about something that happened; what is bad is also in the one in front.
- `ServerPage message(String chat, String name, boolean own, String text)`: A message in this tab of the chat. If it is not the user's own and nobody sees it, the tabs are marked.
- `ServerPage earlier(String chat, List<Earlier> messages)`: Puts messages above all others in a chat, the oldest first. What the user is reading stays where it is.
- `ServerPage onTop(Consumer<String> handler)`: Runs when the user has scrolled to the top of a chat, for earlier.
- `ServerPage clear(String chat)`: Takes everything out of a chat.
- `ServerPage message(String name, boolean own, String text)`: In the first tab of the chat.
- `ServerPage picture(String chat, Path picture, String link)`: A small picture in the chat, from a file that this computer made. A click opens the link.
- `ServerPage onLink(Predicate<String> handler)`: Gets a click on a link in the chat, and opens it itself if it returns true. Otherwise the browser does.
- `ServerPage onSend(BiConsumer<String, String> handler)`: Gets the tab of the chat in front, and what the user writes. Without a handler the text stays in the field.
- `ServerPage onFiles(BiConsumer<String, List<Path>> handler)`: Gets the tab of the chat in front, and files that the user drops on it or pastes into the field (a picture as a temporary PNG file).
- `UiAction button(String text, String toolTip, Runnable onClick)`: A small button beside the tabs of the chat, like ChatArea.button. There is room for one.
- `WebPanel cover(Path page)`: A local HTML file over the text of the chat, like ChatArea.cover. One for all tabs of this page.  Throws UnsupportedOperationException: if Ui.hasBrowser() is false
- `String TAB`: In place of a row: the tab itself.
- `ServerPage onMenu(Function<String, List<Item>> entries)`: Gives the entries for a right click on the row with this ID, on an empty place (then the ID is empty), or on the tab (TAB). The tab's menu ends with "Close" and "Close All Tabs but This" by itself; "Close" calls onClose.
- `ServerPage onActivate(Consumer<String> handler)`: Gets the ID of a row that is double-clicked, as people do to switch the channel.
- `ServerPage onDrag(BiConsumer<String, String> handler)`: Gets the IDs of a row that was dragged with the mouse and of the one where it was let go.
- `ServerPage onMuteButton(Consumer<Boolean> speakers)`: Gets a press on the toolbar's microphone button (false) or speaker button (true) while this tab is in front.
- `ServerPage setMuted(boolean microphone, boolean speakers)`: How these two buttons look while this tab is in front.
- `ServerPage onClose(Runnable handler)`: The user closes the tab with the middle mouse button. It stays until remove.
- `void remove()`

## ServerPage.Detail

`record com.github.ozanaaslan.ts3jbridge.api.ui.ServerPage.Detail`

Something about a row that is shown beside the tree while it is selected.
 name: may be empty if there are lines
 lines: instead of the value, each below the other; else empty

- `String name()`
- `String value()`
- `Mark mark()`
- `List<Line> lines()`
- `Detail GAP`: Some room between two of them.
- `static Detail of(String name, String value)`
- `static Detail of(String name, String value, Mark mark)`
- `static Detail list(String name, List<Line> lines)`

## ServerPage.Earlier

`record com.github.ozanaaslan.ts3jbridge.api.ui.ServerPage.Earlier`

A message from before.
 time: in milliseconds since 1970

- `long time()`
- `String name()`
- `String text()`

## ServerPage.Icon

`enum com.github.ozanaaslan.ts3jbridge.api.ui.ServerPage.Icon`

From the icon pack that the user has chosen.

- `SERVER`
- `CHANNEL`
- `SILENT`
- `TALKING`
- `MICROPHONE_MUTED`
- `SPEAKERS_MUTED`
- `AWAY`
- `CHANNEL_LOCKED`: A channel with a password.
- `CHANNEL_FULL`
- `CHANNEL_TEXT`: Only for writing.
- `SPACER`: No icon. The text is the name of a spacer as in TeamSpeak, such as "[cspacer1]Team" or "[*spacer2]=".

## ServerPage.Item

`record com.github.ozanaaslan.ts3jbridge.api.ui.ServerPage.Item`

An entry of a context menu. With entries in more it is a menu itself.
 icon: the name of one in TeamSpeak's icon pack, such as channel_create or poke, or empty

- `String text()`
- `String icon()`
- `boolean checked()`
- `Runnable action()`
- `List<Item> more()`
- `Item LINE`: A line between groups of entries.
- `static Item of(String text, Runnable action)`
- `static Item check(String text, boolean checked, Runnable action)`
- `static Item menu(String text, List<Item> more)`
- `Item icon(String name)`

## ServerPage.Line

`record com.github.ozanaaslan.ts3jbridge.api.ui.ServerPage.Line`

A line below a name in the information, such as a group.
 picture: in front of it, or null
 icon: otherwise the name of one in TeamSpeak's icon pack, such as input_muted, or empty

- `Path picture()`
- `String icon()`
- `String text()`

## ServerPage.Mark

`enum com.github.ozanaaslan.ts3jbridge.api.ui.ServerPage.Mark`

The colour of a value in the information, as in TeamSpeak's own.

- `NORMAL`
- `HIGHLIGHT`: Properties, such as those of a channel.
- `IMPORTANT`

## ServerPage.Row

`record com.github.ozanaaslan.ts3jbridge.api.ui.ServerPage.Row`

A line of the tree.
 id: of your choice, different for each row
 depth: 0 for the server, 1 for its channels, and so on; at most one more than the row above
 bold: as for the user themself
 info: what is shown beside the tree while it is selected, in this order
 picture: shown below them, such as an avatar; null for none
 description: shown below that, with BB code as in TeamSpeak and simple HTML; empty for none
 icons: small pictures at the end of the line, such as those of groups

- `String id()`
- `int depth()`
- `Icon icon()`
- `String text()`
- `boolean bold()`
- `List<Detail> info()`
- `Path picture()`
- `String description()`
- `List<Path> icons()`
- `new Row(String id, int depth, Icon icon, String text, boolean bold, Map<String, String> info)`: With names and values.
- `String info(String name)`: The value with this name in the information, or null.

## ServerPage.Tone

`enum com.github.ozanaaslan.ts3jbridge.api.ui.ServerPage.Tone`

The colour of a line about something that happened.

- `NORMAL`
- `GOOD`
- `BAD`

## SignalEvent

`record com.github.ozanaaslan.ts3jbridge.api.ui.SignalEvent`

One emission of a client signal.
 sender: the emitting object
 signal: the signal's signature, e.g. "serverStatusChanged(uint64,int)"
 arguments: the arguments, converted as described in ClientObject

- `ClientObject sender()`
- `String signal()`
- `List<Object> arguments()`
- `Object arg(int index)`
- `long longArg(int index)`: An argument as a long (numbers only), e.g. a server connection handler id.
- `int intArg(int index)`
- `String stringArg(int index)`

## SignalHandler

`interface com.github.ozanaaslan.ts3jbridge.api.ui.SignalHandler`

Receives emissions of a client signal (see ClientObjects.onSignal); runs on TeamSpeak's UI thread.

- `void handle(SignalEvent event)`

## Ui

`interface com.github.ozanaaslan.ts3jbridge.api.ui.Ui`

The TeamSpeak client's own user interface: menus, toolbar, docks, windows and the existing sections of the main window.
 Threading. Every method may be called from any thread and returns immediately; the change is applied on TeamSpeak's UI thread shortly after. Swing content is created and updated on the Swing event thread (Suppliers passed here run there). Never block the Swing thread waiting for TeamSpeak's UI thread.
 Ownership. Everything a module adds is removed when the module is disabled or reloaded; call remove() on a handle to remove it earlier.
 Availability. Hooking into the client needs the Qt layer (isAvailable()). Without it, window and dock fall back to ordinary Swing windows and menu calls do nothing.

- `boolean isAvailable()`: Whether the client's UI could be reached (the Qt layer is loaded).
- `MenuRef menu(String... path)`: An existing menu of the menu bar, by visible title without '&' (case-insensitive), e.g. menu("Tools"); nested: menu("Bookmarks", "Sub").
- `MenuRef pluginsMenu()`: The client's "Plugins" menu.
- `MenuRef addMenu(String title)`: A new top-level menu in the menu bar, owned by the module.
- `UiAction addToolBarButton(String text, String toolTip, Runnable onClick)`: Adds a button to the main toolbar (next to Away, Mute, ...).
- `MenuRef microphoneMenu()`: The menu behind the small arrow at the toolbar's "mute microphone" button. TeamSpeak has none there; it appears with the first entry of a module and goes away with the last.
- `MenuRef speakerMenu()`: The menu behind the small arrow at the toolbar's speaker button. TeamSpeak has its own entries there; yours come below.
- `Bubble bubble(Client client)`: A small text that floats next to this person in the channel tree like a tooltip, and follows when the tree or the window moves. While the person cannot be seen there, it is at the bottom of the tree with the name in front. Hidden while another server tab is open.
- `Badge badge(Client client)`: A small symbol right behind this person's name in the channel tree. Hidden while they cannot be seen there.
- `Panel dock(String title, DockArea area, Supplier<? extends JComponent> content)`: Adds a dockable panel with Swing content to the main window. The user can move, float and close it.
- `boolean hasBrowser()`: Whether webDock works here.
- `WebPanel webDock(String title, DockArea area, Path page)`: A dockable panel that shows a local HTML file with TeamSpeak's own browser.  Throws UnsupportedOperationException: if hasBrowser() is false
- `ChatArea chat()`: The chat below the channels: its tabs and the field where the user writes.
- `ServerPage serverPage(String title)`: A tab next to the servers that looks and works like a server, but shows what the module says.
- `Subscription onConnect(String scheme, Consumer<ConnectRequest> handler)`: Gets what the user enters in TeamSpeak's own connect dialog if the address begins with scheme://, for example shadow://voice.example.com. The client itself does nothing with it then. The handler runs on TeamSpeak's UI thread.
- `Subscription onLink(String scheme, Consumer<LinkClick> handler)`: Makes addresses that begin with scheme:// links in TeamSpeak's chat, and gets the clicks on them. Only for a scheme of the module's own. The handler runs on TeamSpeak's UI thread.
- `void browse(String address)`: Opens a web address in the user's browser. Only http and https.
- `Panel window(String title, int width, int height, Supplier<? extends JComponent> content)`: A tool window owned by the TeamSpeak main window (stays above it, closes with it).
- `Panel embed(Section section, Placement placement, Supplier<? extends JComponent> content)`: Places Swing content inside an existing part of the main window. For sections that exist once per server tab (Section.perServerTab()), the supplier is called once for every server tab, including tabs opened later.
- `ClientAction clientAction(String... menuPath)`: A built-in client action by menu path, e.g. clientAction("Connections", "Disconnect from Current").
- `ClientObjects objects()`: The client's live objects: signals, slots and properties by name, beyond the plugin SDK. Without the Qt layer every lookup finds nothing.
- `void withQt(QtCallback callback)`: Runs code with direct QtJambi access on TeamSpeak's UI thread (for anything this API does not cover).
- `CompletableFuture<String> describe()`: A readable outline of the main window's widgets (class, objectName, size), for finding things with withQt.
- `Subscription whenReady(Runnable action)`: Runs when the client UI has been found (immediately if it already was).

## UiAction

`interface com.github.ozanaaslan.ts3jbridge.api.ui.UiAction`

A menu entry or toolbar button added by a module. Setters may be called from any thread.

- `UiAction setText(String text)`
- `UiAction setToolTip(String toolTip)`
- `UiAction setEnabled(boolean enabled)`
- `UiAction setVisible(boolean visible)`
- `UiAction setChecked(boolean checked)`: Makes the entry checkable and sets its state.
- `UiAction setShortcut(String shortcut)`: A keyboard shortcut in Qt notation, e.g. "Ctrl+Shift+J"; active while the main window has focus.
- `void remove()`

## WebPanel

`interface com.github.ozanaaslan.ts3jbridge.api.ui.WebPanel`

A local web page inside TeamSpeak, shown by the browser that comes with the client. That one is of 2020 (Chromium 83), so newer JavaScript has to be translated for it.
 The page talks to the module with ts3jbridge.send(text) and gets its messages with ts3jbridge.onMessage = text => .... It cannot leave its own files: links and other addresses are blocked. Nothing that strangers sent should reach the page as HTML or script.
 On Linux postMessage would crash the client's browser. There the bridge replaces it for windows and MessageChannel, and passes the data itself instead of a copy. Web workers do not work there.

- `WebPanel send(String text)`: Sends text to the page. What is sent before the page is ready arrives when it is.
- `WebPanel onMessage(Consumer<String> handler)`: Gets what the page sends, in order, on a thread of its own. Set it right after creating the panel.

## Places

`class com.github.ozanaaslan.ts3jbridge.api.util.Places`

Where things are on this computer, also if TeamSpeak runs as a Flatpak.

- `static boolean isFlatpak()`: Whether TeamSpeak runs in the sandbox of Flatpak. Modules then only see their own folders and the downloads, no cameras, and other programs only through the portals of the desktop.
- `static Path downloads()`: The user's folder for downloads. Many desktops for Linux name it in the user's language.
- `static boolean keeps(Path folder)`: False if what is written there is gone when TeamSpeak ends, because the Flatpak may not use this folder.

## Element

`interface com.github.ozanaaslan.ts3jbridge.api.widget.Element`

What a widget shows, as a plain description: column(title("Dice"), button("Roll", this::roll)). Handlers run on the module's widget thread, not on TeamSpeak's UI thread; the widget is drawn again after each of them.

- `static Element text(String text)`
- `static Element title(String text)`
- `static Element bold(String text)`
- `static Element small(String text)`
- `static Element button(String text, Runnable onClick)`
- `static Element image(Path file, int height)`: A picture file, scaled to at most this height.
- `static Element picture(BufferedImage picture, int height)`: A picture from memory, scaled to at most this height. Do not change it afterwards; for a new one make a new image.
- `static Element items(List<String> items, IntConsumer onClick)`: A list; onClick gets the index of the clicked line.
- `static Element slider(String label, double min, double max, double value, DoubleConsumer onChange)`
- `static Element check(String label, boolean checked, Consumer<Boolean> onChange)`
- `static Element choice(List<String> options, String chosen, Consumer<String> onChoose)`: A drop-down list; onChoose gets the option the user picks. null instead of it shows the list greyed out, for something that cannot be changed.
- `static Element input(String hint, Consumer<String> onEnter)`: A text field; onEnter gets the text when Enter is pressed, then the field is emptied.
- `static Element bar(String label, double value)`: A progress bar from 0 to 1.
- `static Element line()`
- `static Element row(Element... children)`: Side by side.
- `static Element column(Element... children)`: One below the other.

## Element.Bar

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Bar`

- `String label()`
- `double value()`

## Element.Button

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Button`

- `String text()`
- `Runnable onClick()`

## Element.Check

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Check`

- `String label()`
- `boolean checked()`
- `Consumer<Boolean> onChange()`

## Element.Choice

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Choice`

- `List<String> options()`
- `String chosen()`
- `Consumer<String> onChoose()`

## Element.Column

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Column`

- `List<Element> children()`

## Element.Image

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Image`

- `Path file()`
- `int height()`

## Element.Input

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Input`

- `String hint()`
- `Consumer<String> onEnter()`

## Element.Items

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Items`

- `List<String> items()`
- `IntConsumer onClick()`

## Element.Line

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Line`

## Element.Picture

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Picture`

- `BufferedImage picture()`
- `int height()`

## Element.Row

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Row`

- `List<Element> children()`

## Element.Slider

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Slider`

- `String label()`
- `double min()`
- `double max()`
- `double value()`
- `DoubleConsumer onChange()`

## Element.Style

`enum com.github.ozanaaslan.ts3jbridge.api.widget.Element.Style`

- `NORMAL`
- `TITLE`
- `BOLD`
- `SMALL`

## Element.Text

`record com.github.ozanaaslan.ts3jbridge.api.widget.Element.Text`

- `String text()`
- `Style style()`

## Widget

`interface com.github.ozanaaslan.ts3jbridge.api.widget.Widget`

A widget in the info area. Goes away with its module; the user's placement is remembered.

- `void update()`: Draws the widget again soon. Not needed after its own handlers.
- `Widget updateEvery(double seconds)`: Also draws it again every so many seconds (at least 0.2); 0 stops that.
- `void remove()`

## WidgetContent

`interface com.github.ozanaaslan.ts3jbridge.api.widget.WidgetContent`

Describes what a widget shows right now. Called again whenever it may have changed.

- `Element show(Server server)`: server: the server tab in front, or null if there is none or it is not connected

## Widgets

`interface com.github.ozanaaslan.ts3jbridge.api.widget.Widgets`

Small panels in the info area of the TeamSpeak window (where avatars are shown). The user can move, resize and hide them with "Edit widgets".
 Widgets are drawn again after their own handlers, when another server tab is chosen, and when somebody joins, leaves or changes the channel. For anything else call Widget.update().

- `Widget add(String id, String title, WidgetContent content)`: id: stays the same between versions, so that the user's placement is found again
