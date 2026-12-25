# ts3jbridge starter

A module of your own for the **TeamSpeak 3 client**, in Java. The SDK with its sources, the build, the run configurations and the
signing are in this project: clone it, open it in IntelliJ IDEA, press run.

> Needs [ts3jbridge](https://github.com/ozanaaslan/ts3jbridge) in your TeamSpeak. A community project, not made, supported or
> endorsed by TeamSpeak Systems GmbH.

## Begin

1. In IntelliJ: **File → New → Project from Version Control**, and the address of this repository.
2. If it says that the JDK is missing, click **Download**: any JDK 21 or newer. IntelliJ brings Maven, which gets the rest the
   first time you build.
3. Choose what to do at the top right:

| Run | What happens |
|---|---|
| **1 Build** | Makes `target/starter.jar` |
| **2 Preview without TeamSpeak** | Shows it in a small stand-in window with invented people. Windows only |
| **3 Install into TeamSpeak** | Copies it into the closed TeamSpeak. If TeamSpeak is open, drop the jar onto **Plugins → ts3jbridge → Module Manager** instead, also after every change |
| **4 Make my signing key** | Once: asks for a name and a password |
| **5 Signed release** | Builds, signs, and writes the description for updates |

Then write `!roll 20` in a chat, or poke yourself. Without IntelliJ: `mvn package`.

## Make it yours

1. `pom.xml`: `groupId`, `artifactId`, `version`.
2. `src/main/resources/module.json`: `id`, `name`, `main`, `description`, `authors`.
3. Rename the package and the class `StarterModule`; `main` in `module.json` has to be the same.
4. In the run configuration **5 Signed release**, change `target/starter.jar` to your artifactId. If 2 to 5 miss their module
   afterwards, choose the new name there.

The guide with everything a module can do is `ts3jbridge/docs/index.html` in the plugin folder of TeamSpeak.

## Publish it, with updates

1. Put the address of your updates into `module.json`. On GitHub this one always leads to the newest release:
   `"updates": "https://github.com/<you>/<repository>/releases/latest/download/<id>.json"`
2. For each version: raise `version` in `pom.xml` and run **5 Signed release**.
3. Upload `target/<artifactId>.jar` and `target/<id>.json` as a release.

People click **Check for updates** in the Module Manager. It only accepts files with the same key as the version they have, so no
central place is needed. Your key is `.ts3jbridge/author.p12` in your home folder, outside of this project. **Keep a copy of it and its
password, and never publish it:** without it nobody accepts your updates, and whoever has it can publish in your name.

## Licence

This project and the SDK are under the [GNU General Public License](LICENSE), version 3 or later, with a
[permission to combine them with TeamSpeak](LICENSE-EXCEPTION.md). The sources of the SDK lie next to it in `sdk/`.
TeamSpeak is a trademark of its owner.
