import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;

public class EventHandler {

    public static void handleEvent(WatchEvent.Kind<?> kind, Object fileName) {

        if (kind == StandardWatchEventKinds.ENTRY_CREATE) {
            System.out.println("File Created: " + fileName);
        } else if (kind == StandardWatchEventKinds.ENTRY_DELETE) {
            System.out.println("File Deleted: " + fileName);
        } else if (kind == StandardWatchEventKinds.ENTRY_MODIFY) {
            System.out.println("File Modified: " + fileName);
        }
    }
}
