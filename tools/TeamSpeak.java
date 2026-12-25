import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * For the run configurations: {@code install} copies the module into TeamSpeak, {@code preview} shows it in a small
 * stand-in window without TeamSpeak (only on Windows). Another place of the plugin: TS3JBRIDGE=folder.
 */
class TeamSpeak {

    public static void main(String[] args) throws Exception {
        Path plugin = plugin();
        if (!Files.isDirectory(plugin.resolve("lib"))) {
            stop("ts3jbridge is not installed in " + plugin + ". Install it first: https://github.com/ozanaaslan/ts3jbridge");
        }
        Path jar;
        try (Stream<Path> all = Files.list(Path.of("target"))) {
            jar = all.filter(p -> p.toString().endsWith(".jar")).findFirst().orElseThrow(() -> new IOException("Nothing was built yet"));
        }
        if (args.length > 0 && args[0].equals("preview")) {
            preview(plugin, jar.toAbsolutePath(), List.of(args).subList(1, args.length));
        } else {
            install(plugin, jar);
        }
    }

    private static Path plugin() {
        String set = System.getenv("TS3JBRIDGE");
        if (set != null) {
            return Path.of(set);
        }
        String os = System.getProperty("os.name");
        String home = System.getProperty("user.home");
        return os.startsWith("Windows") ? Path.of(System.getenv("APPDATA"), "TS3Client", "plugins", "ts3jbridge")
                : os.startsWith("Mac") ? Path.of(home, "Library", "Application Support", "TeamSpeak 3", "plugins", "ts3jbridge")
                : Path.of(home, ".ts3client", "plugins", "ts3jbridge");
    }

    private static void install(Path plugin, Path jar) throws IOException {
        if (ProcessHandle.allProcesses().anyMatch(p -> p.info().command().map(c -> Path.of(c).getFileName().toString().startsWith("ts3client")).orElse(false))) {
            stop("TeamSpeak is running. Drop " + jar.toAbsolutePath() + " onto Plugins > ts3jbridge > Module Manager there, or close it and try again.");
        }
        Path to = Files.createDirectories(plugin.resolve("modules")).resolve(jar.getFileName());
        Files.copy(jar, to, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Installed: " + to + ". Start TeamSpeak.");
    }

    private static void preview(Path plugin, Path jar, List<String> more) throws Exception {
        Path java = plugin.resolve("jre-win64/bin/java.exe");
        if (!Files.exists(java)) {
            stop("The preview only runs on Windows");
        }
        String libraries = plugin.resolve("lib") + "\\*;" + plugin.resolve("lib/qt") + "\\*;" + plugin.resolve("lib/js") + "\\*";
        List<String> command = new ArrayList<>(List.of(java.toString(), "--add-exports=java.desktop/sun.awt=ALL-UNNAMED", "--add-exports=java.desktop/sun.awt.windows=ALL-UNNAMED",
                "--enable-native-access=ALL-UNNAMED", "-cp", libraries, "com.github.ozanaaslan.ts3jbridge.qt.Preview", jar.toString()));
        command.addAll(more);
        System.exit(new ProcessBuilder(command).inheritIO().start().waitFor());
    }

    private static void stop(String why) {
        System.err.println(why);
        System.exit(1);
    }
}
