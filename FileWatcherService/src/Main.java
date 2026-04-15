import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        Path path = Paths.get("C:/watch-folder"); // Change this path

        WatcherService watcherService = new WatcherService(path);
        watcherService.startWatching();
    }
}
