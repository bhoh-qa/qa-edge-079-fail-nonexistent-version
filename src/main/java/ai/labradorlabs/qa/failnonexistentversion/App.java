package ai.labradorlabs.qa.failnonexistentversion;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;
import java.util.List;

public class App {
    private static final Logger log = LogManager.getLogger(App.class);

    private final List<String> items = new ArrayList<>();

    public void add(String item) {
        if (item == null || item.isEmpty()) {
            throw new IllegalArgumentException("item must not be empty");
        }
        items.add(item);
    }

    public List<String> process() {
        log.info("processing {} items", items.size());
        List<String> out = new ArrayList<>();
        for (String s : items) {
            out.add(s.trim().toLowerCase());
        }
        return out;
    }

    public int size() {
        return items.size();
    }
}
