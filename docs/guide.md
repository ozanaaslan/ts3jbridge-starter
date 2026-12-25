# Your own modules for TeamSpeak 3

ts3jbridge is a plugin for the TeamSpeak 3 client. It loads modules: small `.js` files, or `.jar` files written in Java. A module can react to events, offer chat commands, add widgets and menus, change sound and even reshape the client's window. When you switch a module off, everything it added goes away again.

| Level | Good for | Example |
| --- | --- | --- |
| JavaScript | Commands, small widgets, quick ideas | `command("hello", () => "Hi")` |
| Java, high level | Larger modules with libraries and tests | `server.self().channel()` |
| Java, low level | Everything TeamSpeak offers to plugins, one to one | `sdk.requestClientMove(...)` |

New here? Do the quick start, then play the game. After that you can read and write modules.

## Quick start

- **Install.** Close TeamSpeak and double-click the `.ts3_plugin` file for your system. Java is included. For TeamSpeak from Flathub, see here.
- **Look around.** Start TeamSpeak and open **Plugins → ts3jbridge → Module Manager…**. The examples are switched off. Select **Widgets** and click **Enable**.
- **Write something.** Save these two lines as `hello.js`:

```js
command("roll", (msg, sides = 6) => `You rolled ${1 + Math.floor(Math.random() * sides)}`);
on("poke", e => show(`${e.fromName} poked you: ${e.message}`));
```

- **Run it.** Drop the file onto the Module Manager and write `!roll 20` in a chat. Only you see the answer.
- **Change it.** Edit the file and drop it again. If something is wrong, the Module Manager shows the reason, and the tab **Log** the details.

Only install modules you trust: they have the same rights as TeamSpeak itself.

## First module in JavaScript

- In TeamSpeak, open **Plugins → ts3jbridge → Module Manager…**
- Save the code below as `hello.js`.
- Drag the file onto the Module Manager window. That's it: write `!roll` in a chat.

```js
// @name        Hello
// @version     1.0.0
// @description My first module

command("roll", (msg, sides = 6) => `You rolled ${1 + Math.floor(Math.random() * sides)}`);
on("poke", e => show(`${e.fromName} poked you: ${e.message}`));
```

The comments at the top are optional. You can use `@name`, `@version`, `@author`, `@description`, `@id` and `@depends`. After a change, press **Reload** in the Module Manager. Errors appear in red in your chat, with file and line.

Three rules that make everything easier:

- Values have no parentheses: `me.nickname`, `server.clients`. Actions do: `me.moveTo(channel)`.
- Lists are ordinary arrays, so `map`, `filter` and `find` work.
- `on`, `every`, `audio.mic` and most others return something with `stop()`.

## First module in Java

The SDK is not in a public Maven repository yet. Take `ts3jbridge-sdk.jar` from a release, or from `ts3jbridge/lib` in the plugin folder, and add it to your computer's Maven once (all in one line):

```text
mvn install:install-file -Dfile=ts3jbridge-sdk.jar -DgroupId=com.github.ozanaaslan -DartifactId=ts3jbridge-sdk -Dversion=0.1.0-SNAPSHOT -Dpackaging=jar -DgeneratePom=true
```

The quickest way is to clone [ts3jbridge-starter](https://github.com/ozanaaslan/ts3jbridge-starter) and open it in IntelliJ IDEA: the SDK is in it. To do it by hand, make an empty folder for your project and put this `pom.xml` into it. You need Java 21 or newer:

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.example</groupId>
    <artifactId>hello</artifactId>
    <version>1.0.0</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>com.github.ozanaaslan</groupId>
            <artifactId>ts3jbridge-sdk</artifactId>
            <version>0.1.0-SNAPSHOT</version>
            <scope>provided</scope>
        </dependency>
    </dependencies>
</project>
```

The main class extends `Module`. Save it as `src/main/java/com/example/HelloModule.java`, with `package com.example;` at the top. Your editor adds the imports:

```java
public final class HelloModule extends Module {
    @Override
    public void onEnable() {
        events().registerListener(this);
        show("Hello from Java!");
    }

    @Subscribe
    public void onPoke(PokedEvent e) {
        logger().info("{} poked: {}", e.fromName(), e.message());
    }

    @Override
    public void onDisable() {
        // ts3jbridge removes events, menus, widgets and sound by itself.
    }
}
```

Add `src/main/resources/module.json`:

```json
{
  "id": "hello",
  "name": "Hello",
  "version": "1.0.0",
  "main": "com.example.HelloModule",
  "description": "My first Java module",
  "authors": ["You"],
  "depends": [],
  "softDepends": []
}
```

Build with `mvn package` and drag `target/hello-1.0.0.jar` onto the Module Manager. Do the same after every change: the new version replaces the old one. With `"autostart": false` in `module.json` (`// @autostart false` in a script), a module that comes with a package stays off until the user enables it.

Inside a module you can use these methods:

| Method | What you get |
| --- | --- |
| `show(text)` | Writes to your chat. Only you see it |
| `teamSpeak()` | Servers and the raw SDK |
| `commands()` | Chat commands |
| `peers()` | Messages to the same module at other people's clients |
| `events()` | Subscribe to events and send your own |
| `hooks()` | Right-click menus, hotkeys, info texts |
| `widgets()` | Small panels in the info area |
| `settings()` | Options in the Module Manager |
| `store()` | Values that survive a restart |
| `timers()` | Do something later or repeatedly |
| `ui()` | Menus, buttons, windows and the inside of the client |
| `audio()` | Effects, sounds and 3D positions |
| `dataFolder()` | A folder for your files |
| `logger()` | The log in `logs/latest.log` |
| `context().modules()` | Find and use other modules |

## Preview without TeamSpeak

The preview shows your module in a small stand-in window with an invented server, a few people and a chat line for commands. When you save the file, it reloads right away.

```text
preview.cmd my-widget.js
```

The file is in the plugin folder `ts3jbridge`. You can also drag a `.js` file onto `preview.cmd`. The **Preview** menu makes somebody join or leave. With `--shot picture.png` you get a picture instead of a window. The preview only runs on Windows for now and needs an installed TeamSpeak 3 client. Sound, right-click menus and SDK functions that a real server would have to answer do nothing there.

## Checksum and signature

A module may do everything the user may, so only install modules of people you trust. The Module Manager shows the **SHA-256** checksum of every module: compare it with the one its author published. If a file is another one than before, it says since when.

Authors can sign a jar. The Module Manager remembers the key, warns when a signed file was changed, and does not install a version of somebody else over it. The name in a signature proves nothing: compare the key once.

## Updates

**Check for updates** in the Module Manager asks the authors of your modules, not a central place, and whether there is a new ts3jbridge on GitHub. Nothing is asked without that click, and nothing is installed before you say yes. An update has to be signed with the key of the installed version, so it does not matter who runs the server it comes from. A friend can also just send you the file: the same check runs when you drop it onto the Module Manager.

For your own module, name its repository in `module.json`. Every module has its own entry, and `name/repository` means GitHub:

```
"updates": "me/my-modules"
```

It does not have to be GitHub: write the whole address for Codeberg, GitLab or a Forgejo, Gitea or GitLab of your own, such as `https://codeberg.org/me/my-modules`. Without a repository, name the address of the description itself, `https://example.org/my-module.json`. The repository has to be public.

Then sign each version and upload the two files it names to a release. On GitLab, give both a direct asset path with their names. Several modules can share one release. The tool lies in the folder `tools` of the source:

```
java tools/Release.java my-module.jar --notes "What is new"
```

The first time it makes your key, in `.ts3jbridge/author.p12` of your home folder. Keep a copy of that file and its password: without them nobody accepts your updates, and whoever has them can publish in your name. Files that differ by system are named like `windows=a.jar linux=b.jar`. Scripts (`.js`) cannot be signed.

## Servers, channels, people

These are light objects that read the current value every time you ask. You can keep them, they do not go stale. Once somebody has left, `exists()` returns false.

```js
show(me.nickname, "is in", me.channel.path.join(" / "));

const anna = server.findClients("anna")[0];
if (anna) anna.sendMessage("Hi!");

const games = server.channelNamed("Games");
if (games) me.moveTo(games);

server.setAway("Getting coffee");
server.setAway(null);              // back again
server.setMicrophoneMuted(true);
```

```java
Server server = teamSpeak().servers().current().orElseThrow();
Client me = server.self();
logger().info("{} is in {}", me.nickname(), String.join(" / ", me.channel().path()));

server.findClients("anna").forEach(c -> c.sendMessage("Hi!"));
server.channelAt("Games", "Room 1").ifPresent(Channel::join);

server.setAway("Getting coffee");
server.setAway(null);              // back again
server.setMicrophoneMuted(true);
```

| Object | Read | Do |
| --- | --- | --- |
| `Server` | name, channels, rootChannels, clients, self, currentChannel, findClients, clientByUid, channelNamed | sendMessage, print, setNickname, setAway, setMicrophoneMuted, setSpeakersMuted, newChannel, groups, bans, ban |
| `Channel` | name, topic, description, path, parent, children, clients, maxClients, hasPassword | join, sendMessage, subscribe, unsubscribe, edit, delete, files, upload, createFolder |
| `Client` | nickname, uniqueId, channel, isTalking, isAway, isMicrophoneMuted, groups, isInGroup, country | sendMessage, poke, moveTo, kickFromChannel, kickFromServer, ban, setDescription, setMutedByMe |
| `User` | uniqueId, isOnline, clients, clientOn, nickname, isFriend, isBlocked, lastNicknameOn, databaseIdOn |  |

A `Client` is one connection: its `id()` changes every time somebody connects. To recognise a person later, keep the unique ID and use `teamSpeak().user(uniqueId)`. It works while they are offline, too, and knows whether they are your friend or blocked.

You only see people in channels you are subscribed to. Whether you may move or kick somebody is up to the server. Did it work? shows how to find out.

## Events

| JavaScript | Java | When | Contents |
| --- | --- | --- | --- |
| `message` | MessageReceivedEvent | A text message arrives, including your own | text, from, fromName, kind, isOwn, reply() |
| `join` | ClientJoinedEvent | Somebody comes onto the server | client, channel |
| `leave` | ClientLeftEvent | Somebody leaves, times out, is kicked or banned | nickname, uniqueId, fromChannel, reason, message, byName |
| `move` | ClientMovedEvent | Somebody changes channel | client, from, to, by, wasKicked |
| `poke` | PokedEvent | Somebody pokes you | from, fromName, message |
| `talk` | TalkingChangedEvent | Somebody starts or stops talking | client, isTalking, isWhisper |
| `connect` | ServerConnectedEvent | You are connected | server |
| `disconnect` | ServerDisconnectedEvent | You are disconnected | server, errorCode, errorName |

```js
on("move", e => {
    if (e.to.equals(server.currentChannel)) show(e.client.nickname + " is joining us");
});

const listener = on("talk", e => log(e.client.nickname, e.isTalking));
after(60, () => listener.stop());   // stop after a minute
```

```java
Subscription listener = events().subscribe(TalkingChangedEvent.class,
        e -> logger().info("{} {}", e.client().nickname(), e.isTalking()));

// later
listener.unsubscribe();
```

In Java you can also mark methods with `@Subscribe` and register the object with `events().registerListener(this)`. Your own events extend `Event` and are sent with `events().post(...)`. That is how modules talk to each other.

## Chat commands

A command is a word with an exclamation mark, written in any chat. Unless you say otherwise, only you can use it and only you see the answer.

The command itself is an ordinary chat message, so the others in that chat can read it. To keep it to yourself, type it where nobody else is, or use a widget, a menu entry or a hotkey instead.

```js
// !add 2 3   →  5
command("add", (msg, a, b) => Number(a) + Number(b));

// The whole text after the command
command("say", msg => {
    const text = msg.text.split(" ").slice(1).join(" ");
    if (!text) return "Usage: !say Hello everybody";
    server.currentChannel.sendMessage(text);
});

// For others too. They get the answer as a message from you.
command("time", { everyone: true }, () => new Date().toLocaleTimeString());
```

The same in Java. The words after the command are in `c.args()`, and `c.number(0, 6)` reads the first one as a number, with 6 if it is missing:

```java
commands().add("roll", c -> 1 + new java.util.Random().nextInt(Math.max(1, c.number(0, 6))));
commands().add("say", c -> c.server().currentChannel().sendMessage(c.text()));
commands().addForEveryone("time", c -> java.time.LocalTime.now().withNano(0));
```

What the function returns becomes the answer. Return nothing (`null` in Java) for no answer. If you return an action such as `sendMessage(...)`, you only get an answer when it fails.

### ts3jbridge's own commands

Type these into the chat with a slash:

| `/ts3jbridge help` | Overview |
| `/ts3jbridge list` | All modules and their state |
| `/ts3jbridge info <module>` | Details about one module |
| `/ts3jbridge reload` | Reload modules |
| `/ts3jbridge survey` | Writes down which internal classes your client has |
| `/ts3jbridge diag` | Information for troubleshooting |

## Did it work?

A kick, a move or a message is only a request. The server decides and answers a moment later. Everything you do on a server, channel or person returns an action, and you can wait for its answer:

```js
const anna = server.findClients("anna")[0];
anna?.kickFromChannel("Too loud")
    .then(() => show("Kicked"))
    .catch(e => show("Not possible: " + e.reason, e.missingPermission));

// One after the other
server.channelNamed("Games")?.join()
    .then(() => server.currentChannel.sendMessage("Hello everybody"));
```

```java
Server server = teamSpeak().servers().current().orElseThrow();
Client anna = server.findClients("anna").get(0);
anna.kickFromChannel("Too loud")
        .onDone(x -> show("Kicked"))
        .onError(e -> show("Not possible: " + e.reason() + " " + e.missingPermission()));

// One after the other
server.channelNamed("Games").orElseThrow().join()
        .then(x -> server.currentChannel().sendMessage("Hello everybody"));
```

- You don't have to look at the answer. If nobody handles an error, TeamSpeak shows it as usual.
- `e.missingPermission` is the name of the permission you lack, for example `i_client_kick_from_channel_power`. It is empty if the server did not say.
- In Java, never wait for an action on TeamSpeak's thread, for example in an event. The answer needs that same thread. Use `then`.

## Groups, bans, permissions

What the server has to look up arrives later, so these are actions too.

```js
server.groups().then(all => show(all.filter(g => g.isRegular).map(g => g.name).join(", ")));

const anna = server.findClients("anna")[0];
if (anna) {
    show(anna.groups.map(g => g.name).join(", "));
    server.group("Guest").then(g => g.add(anna)).catch(e => show(e.message));
    server.channelGroup("Operator").then(g => g.add(anna));   // in their current channel
    anna.ban(10 * 60, "Spam");                                // seconds, 0 = forever
}

server.bans().then(bans => bans.filter(b => b.reason === "Spam").forEach(b => b.remove()));
```

```java
Server server = teamSpeak().servers().current().orElseThrow();
Client anna = server.findClients("anna").get(0);

server.group("Guest").then(g -> g.add(anna)).onError(e -> show(e.getMessage()));
server.group("Guest").then(Group::members)
        .onDone(members -> members.forEach(m -> logger().info("{}", m.nickname())));
server.group("Guest").then(g -> g.setPermission("i_client_talk_power", 20));
anna.permissions().onDone(list -> list.forEach(p -> logger().info("{} = {}", p.name(), p.value())));

anna.ban(10 * 60, "Spam");       // seconds, 0 = forever
server.bans().onDone(bans -> bans.stream().filter(b -> b.reason().equals("Spam")).forEach(Ban::remove));
```

Groups and permissions change what people may do on a real server. Try such modules on a test server first.

## Channels and files

Collect the settings first, then `save()` sends them. A new channel is temporary unless you call `permanent()` or `semiPermanent()`.

```js
server.newChannel("Movie night").topic("8 pm").maxClients(10).save()
    .then(channel => channel.sendMessage("Welcome"))
    .catch(e => show(e.message));

server.currentChannel.edit().description("Rules: be nice").save();

// Files are read from and saved to the module's folder
const channel = server.currentChannel;
channel.upload(file("cat.png"), "/pictures").then(() => show("Uploaded"));
channel.files("/pictures").then(files => files.forEach(f => {
    if (f.name.endsWith(".png")) f.download(file());
}));
```

```java
Server server = teamSpeak().servers().current().orElseThrow();
server.newChannel("Movie night").topic("8 pm").maxClients(10).under(server.currentChannel()).save()
        .then(Channel::join)
        .onError(e -> show(e.getMessage()));

Channel channel = server.currentChannel();
channel.edit().description("Rules: be nice").save();
channel.createFolder("/pictures")
        .then(x -> channel.upload(dataFolder().resolve("cat.png"), "/pictures"));
channel.files("/pictures").onDone(files -> files.forEach(f -> f.download(dataFolder())));
```

Uploads and downloads replace files with the same name. Files in channels with a password do not work yet.

## Between clients

Your module can talk to the same module in other people's clients. Nothing shows up in the chat. This is how games, shared notes or a shared drawing board work.

```js
let note = "";
const board = widget("Shared note", w => [
    w.text(note || "Nothing here yet"),
    w.input("Write something", text => { note = text; peers.send({ note: text }); })
]);
peers.on((from, data) => { note = `${from.nickname}: ${data.note}`; board.update(); });
```

```java
peers().onMessage((from, text) -> show(from.nickname() + " sent " + text));
peers().send("hello");                          // everybody in your channel

Server server = teamSpeak().servers().current().orElseThrow();
peers().sendToChannel(server, "hello");         // your channel there, also while another tab is in front
peers().sendToServer(server, "hello");          // everybody on the server
peers().sendTo(server.clients().get(0), "hi");  // one person
```

- In JavaScript you send any value that JSON can hold, in Java a text.
- A message can have 8,000 bytes. Servers disconnect clients that send too much, so send changes instead of a constant stream.
- Only people with ts3jbridge and your module get it. The module needs the same `@id` everywhere, or the same file name if it has none.
- Anybody can send anything. Treat what arrives like a chat message from a stranger, and never let it move files or run code.

## Widgets

Widgets sit in the info area, where avatars are shown. You write a function that describes what to show right now. It is called again after every click, when you switch servers, and when somebody joins, leaves or changes channel.

```js
let volume = 100;
widget("Mixer", (w, server) => [
    w.title("Mixer"),
    server && w.text(server.currentChannel.name),
    w.slider(volume + " %", 0, 200, volume, v => { volume = Math.round(v); }),
    w.row(
        w.button("Quiet", () => { volume = 20; }),
        w.button("Normal", () => { volume = 100; })
    )
]);

// Drawn again every second
widget("Clock", { every: 1 }, w => w.title(new Date().toTimeString().slice(0, 8)));
```

```java
int[] n = {0};
Widget widget = widgets().add("counter", "Counter", server -> column(
        title("Count: " + n[0]),
        server == null ? small("Not connected") : text(server.name()),
        row(button("Plus", () -> n[0]++), button("Reset", () -> n[0] = 0))));

widget.update();          // draw again by hand
widget.updateEvery(1);    // draw again every second
```

In Java the pieces come from `import static com.github.ozanaaslan.ts3jbridge.api.widget.Element.*`.

| JavaScript | Java | Shows |
| --- | --- | --- |
| `w.text`, `title`, `bold`, `small` | the same | Text in four styles |
| `w.button(text, fn)` | `button` | Button |
| `w.list(items, (text, index) => ...)` | `items(list, index -> ...)` | Clickable list |
| `w.slider(text, min, max, value, fn)` | `slider` | Slider |
| `w.check(text, on, fn)` | `check` | Checkbox |
| `w.choice(options, chosen, fn)` | `choice` | Drop-down list, greyed out without `fn` |
| `w.input(hint, fn)` | `input` | Text field, Enter submits |
| `w.bar(text, 0…1)` | `bar` | Progress |
| `w.image(file, height)` | `image` | Picture, in JavaScript from the module's folder |
|  | `picture(image, height)` | Picture from memory, a `BufferedImage` |
| `w.line()`, `w.row(...)`, `w.column(...)` | the same | Line, side by side, one below the other |

### Arranging widgets

Choose **Plugins → Edit widgets**. Drag a widget to move it, or drag its blue corner to resize it. Under **Widgets ▾** you can hide single widgets, put them above the info text or reset their positions. Click **Done** when you are finished. Everything is saved.

## Settings, storage, timers

**Settings** are for the user: name your options, and the Module Manager shows them on the **Settings** page of your module. Changes are saved at once.

```js
const options = settings({
    greeting: { label: "Greeting", value: "Hello", help: "The name is added at the end" },
    loud: { label: "Write in capitals", value: false },
    pause: { label: "Seconds to wait", value: 2, min: 0, max: 60 },
    where: { label: "Where", value: "Only for me", options: ["Only for me", "Private message"] }
}, (name, value) => log(name, "is now", value));

on("join", e => show(options.greeting, e.client.nickname));
```

```java
Setting<String> greeting = settings().text("greeting", "Greeting", "Hello").help("The name is added at the end");
Setting<Boolean> loud = settings().check("loud", "Write in capitals", false);
Setting<Integer> pause = settings().number("pause", "Seconds to wait", 2, 0, 60);
Setting<String> where = settings().choice("where", "Where", "Only for me", "Only for me", "Private message");

loud.onChange(on -> logger().info("Capitals: {}", on));
show(greeting.get());
```

The first value decides what is shown: a checkbox, a number, a text field or, with options, a list. Settings are saved as plain text, so don't ask for passwords there.

**Storage** is for the module: counters, lists, whatever it should remember. **Timers** do something later or again and again, and end with the module.

```js
store.set("visits", store.get("visits", 0) + 1);

after(5, () => show("Five seconds later"));
const clock = every(60, () => log("One more minute"));
after(600, () => clock.stop());
```

```java
store().set("visits", store().get("visits", 0) + 1);
store().set("friends", java.util.List.of("Anna", "Ben"));

timers().after(5, () -> show("Five seconds later"));
Subscription clock = timers().every(60, () -> logger().info("One more minute"));
timers().after(600, clock::unsubscribe);
```

## Menus and windows

```js
clientMenu("Poke", c => c.poke("Hey!"));               // right-click on a person
channelMenu("Go here", ch => ch.join());              // right-click on a channel
hotkey("mute", "Mute microphone", () => server.setMicrophoneMuted(true));
clientInfo(c => c.isAway ? "Away: " + c.awayMessage : null);
```

```java
hooks().clientMenu("Poke", c -> c.poke("Hey!"));
hooks().channelMenu("Go here", Channel::join);
hooks().clientInfo(c -> c.isAway() ? "Away: " + c.awayMessage() : null);

ui().menu("Tools").addAction("Hello", () -> show("Hello"));
ui().microphoneMenu().addCheck("Robot voice", false, on -> show("Robot: " + on));   // small arrow at the microphone button
ui().speakerMenu().addAction("Louder", () -> show("Louder"));   // below TeamSpeak's entries at the speaker button
ui().addToolBarButton("Java", "Shows my window",
        () -> ui().window("My window", 400, 300, () -> new javax.swing.JLabel("Swing in TeamSpeak")));
ui().embed(Section.CHAT_TABS, Placement.TAB, () -> new javax.swing.JTextArea()).setTitle("Notes");
ui().dock("Side panel", DockArea.RIGHT, () -> new javax.swing.JPanel());
WebPanel page = ui().webDock("Page", DockArea.RIGHT, dataFolder().resolve("index.html"));   // a local HTML file
page.onMessage(text -> page.send("You wrote " + text));   // in the page: ts3jbridge.send("Hi"), ts3jbridge.onMessage = text => ...
ui().chat().cover(dataFolder().resolve("chat.html"));   // a page in the place of the chat text, hidden until setVisible(true)
teamSpeak().servers().current().ifPresent(s -> s.currentChannel().clients().forEach(c -> ui().bubble(c).setText("hello")));   // texts next to people in the channel tree
teamSpeak().servers().current().ifPresent(s -> s.currentChannel().clients().forEach(c -> ui().badge(c).show(new java.awt.image.BufferedImage(60, 48, 2))));   // small symbols behind their names
```

TeamSpeak reads right-click menus and hotkeys only once, when it starts. New entries appear after a restart. The user picks the key in the hotkey settings.

Swing content takes on TeamSpeak's colours and font. Widgets are easier for small things, Swing is for windows of your own. The class `Look` has flat buttons, switches, sliders, lists and cards that follow the skin, light or dark:

```java
ui().window("My window", 300, 120, () -> {
    var p = new javax.swing.JPanel();
    p.add(new Look.Toggle("Loud", true));
    p.add(new Look.Flat("Go", true, () -> show("Went")));
    return p;
});
```

`webDock` uses the browser that comes with TeamSpeak. It is of 2020 (Chromium 83), and the page cannot load anything from the internet. Ask `ui().hasBrowser()` first. Don't use web workers: they crash the browser of TeamSpeak for Linux.

## A server of your own

A `ServerPage` is a tab next to the servers that looks and works like one, for connections that are not TeamSpeak's: the tree with TeamSpeak's icons, the information beside it, and the chat below. While it is in front, the text field and the two mute buttons belong to it. Only for Java modules.

```java
ServerPage page = ui().serverPage("My place");
page.setRows(java.util.List.of(
        new ServerPage.Row("s", 0, ServerPage.Icon.SERVER, "My place", false, java.util.Map.of("Address", "myplace://example")),
        new ServerPage.Row("x", 1, ServerPage.Icon.SPACER, "[cspacer1]Rooms", false, java.util.Map.of()),
        new ServerPage.Row("c1", 1, ServerPage.Icon.CHANNEL, "Lobby", false, java.util.Map.of("Topic", "Say hello")),
        new ServerPage.Row("p1", 2, ServerPage.Icon.TALKING, "Mia", true, java.util.Map.of())));   // call it again whenever something changes
page.onActivate(id -> page.event(ServerPage.Tone.NORMAL, "Double click on " + id))
        .onDrag((from, to) -> page.event(ServerPage.Tone.GOOD, from + " goes to " + to))
        .onMenu(id -> java.util.List.of(ServerPage.Item.of("Hello", () -> page.message("Mia", false, "Hello!")).icon("poke")))   // with an icon of TeamSpeak
        .onMuteButton(speakers -> page.setMuted(!speakers, speakers))
        .onClose(page::remove);

// More tabs of the chat. The first one has the ID "" and is always there
page.openChat("c1", ServerPage.Icon.CHANNEL_TEXT, "Lobby", true)
        .onSend((chat, text) -> page.message(chat, "Me", true, text))
        .onFiles((chat, files) -> page.message(chat, "Me", true, files.size() + " files"))
        .onTop(chat -> page.earlier(chat, java.util.List.of(new ServerPage.Earlier(0, "Mia", "From long ago"))));
page.show();

// Addresses of your own: in TeamSpeak's connect dialog, and as links in the chat
ui().onConnect("myplace", r -> ui().serverPage(r.address()).show());
ui().onLink("myplace", l -> show("Somebody clicked " + l.address()));
```

A row can also have a picture, a description with BB code such as `[b]bold[/b]` or simple HTML, and small icons at its end. All other texts are shown as they are. The clicked address was written by a stranger: ask the user before you connect anywhere. The preview window does not show such pages.

## Sound and 3D

```js
audio.mic("pitch", -4);            // others hear you deeper
audio.voices("telephone");         // you hear everybody as if on the phone
audio.voice(server.clients[0], "volume", 0.3);
audio.speakTone(660, 0.4);         // everybody in the channel hears a tone

space.circle(server.currentChannel.clients.filter(c => !c.isSelf), 2);
space.reset();
```

```java
Server server = teamSpeak().servers().current().orElseThrow();
audio().microphone(Effects.pitch(-4).then(Effects.echo(0.2, 0.4)));
audio().voices(Effects::telephone);
audio().listen((client, block) -> { });   // hear each voice without changing it

// An effect of your own: quieter, straight on the samples
audio().microphone(block -> {
    short[] s = block.samples();
    for (int i = 0; i < s.length; i++) {
        s[i] /= 2;
    }
});

audio().play(server, dataFolder().resolve("gong.wav"), false);                  // only for you
AudioClip gong = AudioClip.load(dataFolder().resolve("gong.wav")).cut(0, 1.5).volume(0.5);
audio().speak(server, gong);                                                    // for everybody
audio().play(server, gong);                                                     // the same part, only for you
audio().space(server).circle(server.currentChannel().clients(), 2);
```

The effects are `volume`, `robot`, `echo`, `muffled`, `telephone`, `distortion` and `pitch`. Put your own sounds as WAV files into the module's folder, then use `audio.play("gong.wav")` and `audio.speak("gong.wav")`. If you are not talking, or push-to-talk is not pressed, only the sound is sent, not what the microphone picks up. While the microphone is muted in TeamSpeak, others hear nothing.

Your own effects in Java run on TeamSpeak's audio thread. Keep them short: no files, no waiting, no network.

## Changing the client

Here you reach the real parts of the client, beyond what TeamSpeak allows plugins to do. Everything is undone as soon as the module stops.

```js
change("QStatusBar", "styleSheet", "background: hotpink");
intercept("MainWindow", "Close", e => e.cancel());     // the window cannot be closed
onSignal("ServerViewManager", "serverStatusChanged", (id, status) => log(id, status));
```

```java
ClientObjects client = ui().objects();
client.change("QStatusBar", "styleSheet", "background: hotpink");
client.intercept("MainWindow", "Close", InterceptedEvent::cancel);
client.first("QTreeView").thenAccept(tree -> tree.orElseThrow().items()
        .thenAccept(rows -> logger().info("{}", rows)));
```

The Module Manager shows which parts exist, under **Client objects**. Select one, click **Watch signals** and do something in TeamSpeak. **Copy Java** gives you the matching code. These names are not official and can change with a client update.

## SDK functions

`teamSpeak().sdk()` has every function of the TeamSpeak plugin SDK under its original name. Use it when the high-level objects cannot do something yet, such as whisper lists, temporary passwords or privilege keys.

- Almost every function first wants the ID of the connection (`server.id()`).
- Read values with `get…VariableAsString` or `AsInt` and a constant with `.value()`.
- Error codes become a `TeamSpeakException`.
- Everything that starts with `request` asks the server. The last parameter, `returnCode`, may be `null`. If the server refuses, a `ServerErrorEvent` arrives later.

You can mix both levels freely: the objects keep no state of their own and give you their IDs with `id()`.

```java
Ts3Functions sdk = teamSpeak().sdk();
long c = sdk.getCurrentServerConnectionHandlerID();

// Reading
String serverName = sdk.getServerVariableAsString(c, VirtualServerProperties.NAME.value());
for (int id : sdk.getClientList(c)) {
    logger().info("{}: {}", id, sdk.getClientVariableAsString(c, id, ClientProperties.NICKNAME.value()));
}

// Creating a channel: new channels have ID 0 until the server has created them
sdk.setChannelVariableAsString(c, 0, ChannelProperties.NAME.value(), "New room");
sdk.setChannelVariableAsString(c, 0, ChannelProperties.TOPIC.value(), "Made by a module");
sdk.flushChannelCreation(c, 0, null);

// Giving somebody a server group: high level to find them, low level to do it
Client anna = teamSpeak().servers().get(c).findClients("anna").get(0);
sdk.requestServerGroupAddClient(c, 7, anna.databaseId(), null);

try {
    sdk.getChannelOfClient(c, 9999);
} catch (TeamSpeakException e) {
    logger().warn("{}: {}", e.errorName(), e.getMessage());
}
```

In JavaScript the same object is called `sdk`:

```js
const c = server.id;
log(sdk.getClientList(c).length, "people visible");
```

## Raw events

Every SDK callback is an event in `com.github.ozanaaslan.ts3jbridge.api.event.sdk`, named after `ts3plugin_onXxxEvent`. All of them have `connectionId()`.

```java
@Subscribe
public void onServerError(ServerErrorEvent e) {
    logger().warn("The server says: {} ({})", e.errorMessage(), e.error());
}

/** Keeps TeamSpeak from showing the poke. */
@Subscribe
public void noPokes(ClientPokeEvent e) {
    e.setCancelled(true);
}
```

- You can cancel text messages and pokes with `setCancelled(true)`. Server errors only if they answer a request with a `returnCode`. Only Java can do this.
- Order: `LOWEST` runs first, `MONITOR` last. In `MONITOR` you should only watch.
- Audio events such as `EditCapturedVoiceDataEvent` arrive very often, and only if you subscribe to exactly that type. `audio()` is usually the better choice.
- Events run on TeamSpeak's thread. Do not compute or load anything slow there, start a thread of your own for that.

In JavaScript you get the same events by class name:

```js
on("ServerErrorEvent", e => log(e.errorMessage));
```

## Qt directly

The client is built with Qt 5. `ui().withQt(main -> ...)` gives you the real main window as a QtJambi object, and with it everything Qt can do. There are two traps:

- Do not connect signals to lambdas, but to a class of your own that implements `QMetaObject.Slot0` or `Slot1`. Lambdas are silently never called.
- Never give `QTimer.singleShot` a lambda. It crashes the client. Wait on a Java thread and then go back with `withQt`.

```java
ui().describe().thenAccept(outline -> logger().info(outline));   // write the window's structure to the log
```

## Recipes

Finished ideas to copy. Each one is a complete module.

### Remind me

```js
// !remind 10 Take the pizza out
command("remind", (msg, minutes) => {
    const text = msg.text.split(" ").slice(2).join(" ") || "Time is up";
    if (!(Number(minutes) > 0)) return "Usage: !remind 10 Take the pizza out";
    after(Number(minutes) * 60, () => { show("⏰ " + text); audio.play("gong.wav"); });
    return `I will remind you in ${minutes} minutes`;
});
```

Put a `gong.wav` into the module's folder for this (`ts3jbridge/config/<module>`).

### Bring somebody here

```js
// !bring anna   (you need the permission to move others)
command("bring", (msg, name = "") => {
    const found = server.findClients(name);
    if (found.length !== 1) return `${found.length} matches, please be more precise`;
    return found[0].moveTo(server.currentChannel);   // you get an answer if it fails
});
```

### Channel poll

```js
let votes = null;
command("poll", msg => {
    votes = {};
    server.currentChannel.sendMessage(msg.text.split(" ").slice(1).join(" ") + "  Answer with !yes or !no");
    after(60, () => {
        const all = Object.values(votes);
        const yes = all.filter(v => v).length;
        server.currentChannel.sendMessage(`Result: ${yes} yes, ${all.length - yes} no`);
        votes = null;
    });
});
function vote(msg, value) {
    if (!votes) return "There is no poll right now";
    votes[msg.fromUniqueId] = value;
    return "Counted";
}
command("yes", { everyone: true }, msg => vote(msg, true));
command("no", { everyone: true }, msg => vote(msg, false));
```

### Who was here?

```js
on("leave", e => {
    const list = store.get("list", []);
    list.unshift(new Date().toLocaleTimeString() + "  " + e.nickname);
    store.set("list", list.slice(0, 20));
    history.update();
});
const history = widget("Left recently", w => w.list(store.get("list", [])));
```

### Soundboard

```js
const sounds = ["gong", "fanfare", "applause"];   // gong.wav, fanfare.wav … in the module's folder
widget("Soundboard", w => sounds.map(k => w.button(k, () => audio.speak(k + ".wav"))));
```

## All JS functions

| Function | What it does |
| --- | --- |
| `show(...)`, `log(...)` | Write to your chat (only you see it) or to the log |
| `command(name, {everyone}, fn)` | Chat command |
| `action.then(fn)`, `action.catch(fn)` | When something you did worked, or did not |
| `peers.send(value)`, `peers.sendTo(client, value)`, `peers.sendToServer(value)`, `peers.on(fn)` | Talk to the same module at other people's clients |
| `file(name)` | A file in the module's folder, for `upload` and `download` |
| `on(event, fn)` | Listen to an event |
| `every(seconds, fn)`, `after(seconds, fn)` | Repeat, or once later |
| `onStop(fn)` | When the module is switched off |
| `widget(title, {every, id}, fn)` | Widget in the info area. Returns `update()` and `remove()` |
| `menu(text, fn)`, `button(text, tip, fn)` | Entry in the Plugins menu, button in the toolbar |
| `clientMenu`, `channelMenu (text, fn)` | Entry in the right-click menu |
| `hotkey(id, description, fn)` | Action for a key |
| `clientInfo`, `channelInfo`, `serverInfo (fn)` | Extra text in the info area |
| `audio.mic / voices / voice / output` | Effects |
| `audio.play(file, {loop})`, `audio.speak(file)`, `audio.speakTone(hertz, seconds)` | Sounds for you or for everybody |
| `space.circle / place / listenAt / look / range / reset` | Where voices come from |
| `change(class, property, value)` | Change parts of the client |
| `intercept(class, event, fn)` | See and stop clicks and keys before the client does |
| `onSignal`, `onObject` | Listen to parts of the client |
| `settings({name: value}, fn)` | Options in the Module Manager. A value can also be `{label, value, help, min, max, options}` |
| `store.get(key, fallback)`, `store.set(key, value)` | Values that survive restarts |
| `server`, `servers`, `me` | Current server, all servers, you |
| `sdk`, `ui`, `module` | The Java API behind it |

## TeamSpeak from Flathub

The plugin folder is `~/.var/app/com.teamspeak.TeamSpeak3/.ts3client/plugins`. To install by hand, unpack the `.ts3_plugin` file, which is a ZIP file, into `.ts3client` there. The sandbox only lets TeamSpeak use some things:

- Only the downloads folder can be used for files. For more: `flatpak override --user --filesystem=home com.teamspeak.TeamSpeak3`
- For cameras: `flatpak override --user --device=all com.teamspeak.TeamSpeak3`

Restart TeamSpeak after each of them.

## FAQ

### The examples do nothing. Why?

They are switched off at first. Open the Module Manager, select one and click **Enable**.

### JavaScript or Java?

JavaScript for commands, small widgets and anything you want to try quickly. Java once you need libraries, tests, sound effects of your own or events you can cancel.

### The Module Manager is empty or looks broken. What now?

Click **Refresh** in it, press F5, or choose **Plugins → ts3jbridge → Refresh Module Manager**. It is built anew.

### My module does nothing. Where do I see why?

Open the Module Manager. A failed module shows the reason there. Details are in `ts3jbridge/logs/latest.log`. For more output, add `-Dts3jbridge.debug=true` to `jvm.options` and restart TeamSpeak.

### Does a module slow TeamSpeak down?

Select it in the Module Manager. Under **Usage** you see how much of a processor core it takes, how long its events and sound effects last, its threads, errors and files. TeamSpeak waits for events and sound: a block of sound lasts 20 ms, so an effect should take far less than that. Memory cannot be told apart by module.

### My right-click entry or hotkey is missing

TeamSpeak reads both only when it starts. Restart the client once.

### Why don't I see everybody on the server?

The server only reports people in channels you are subscribed to. Subscribe to all channels in the client or use `channel.subscribe()`.

### Kicking or moving somebody just doesn't happen

You probably lack the permission. Add `.catch(e => show(e.message))` in JavaScript or `.onError(e -> show(e.getMessage()))` in Java to see why.

### Can a module crash TeamSpeak?

Scripts run on a thread of their own and are stopped after ten seconds, so an endless loop does not freeze anything. Java modules run in the same process as the client. With `withQt` or slow sound effects they can disturb it.

### Are modules safe?

Not by themselves. Modules and scripts have the same rights as TeamSpeak and can also read your files. Only install what you know or whose author you trust.

### Which JavaScript works?

Modern JavaScript with arrow functions, template strings, `?.` and `??`. Not included are `class`, `async/await`, `for (const … of …)` (use `let`), rest parameters and `f(...list)`. Browser features such as `document` or `fetch` do not exist.

### Do others see my widgets or hear my effects?

Widgets, menus and `audio.voices` exist only on your side. Others can hear `audio.mic` and `audio.speak`.

### Do others need ts3jbridge to use my commands?

No. With `everyone: true`, an ordinary message is enough. Your client has to be running.

### Which systems are supported?

It is tested on Windows with TeamSpeak 3.6.2. Linux is tried without a server so far, there is no version for macOS yet. ts3jbridge is not made for the new TeamSpeak client (versions 5 and 6).

### Where are the files?

On Windows in `%APPDATA%\TS3Client\plugins\ts3jbridge`: `modules` for modules, `config/<module>` for their data, `logs` for logs. On Linux in `~/.ts3client/plugins/ts3jbridge`. Widget positions are in `config/widgets.properties`.
