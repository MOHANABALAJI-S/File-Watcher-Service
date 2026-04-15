import java.io.IOException;
import java.nio.file.*;

import static java.nio.file.StandardWatchEventKinds.*;

public class WatcherService {

    private final Path path;

    public WatcherService(Path path) {
        this.path = path;
    }

    public void startWatching() {
        try (WatchService watchService = FileSystems.getDefault().newWatchService()) {

            path.register(watchService, ENTRY_CREATE, ENTRY_DELETE, ENTRY_MODIFY);

            System.out.println("Watching directory: " + path);

            while (true) {
                WatchKey key = watchService.take();

                for (WatchEvent<?> event : key.pollEvents()) {
                    WatchEvent.Kind<?> kind = event.kind();
                    Path fileName = (Path) event.context();

                    EventHandler.handleEvent(kind, fileName);
                }

                boolean valid = key.reset();
                if (!valid) {
                    System.out.println("Key no longer valid. Exiting...");
                    break;
                }
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
