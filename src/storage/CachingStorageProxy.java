package storage;

import java.util.ArrayList;
import java.util.List;
import model.Contact;

/** Proxy: same interface as the real storage, but keeps the list in memory. */
public class CachingStorageProxy implements ContactStorage {

    private final ContactStorage realStorage;
    private List<Contact> cache; // null means "not loaded yet"

    public CachingStorageProxy(ContactStorage realStorage) {
        this.realStorage = realStorage;
    }

    @Override
    public List<Contact> load() {
        // Lazy loading: read the real storage only when needed.
        if (cache == null) {
            cache = realStorage.load();
        }
        // Return a copy so callers cannot change the cache.
        return new ArrayList<>(cache);
    }

    @Override
    public void save(List<Contact> contacts) {
        realStorage.save(contacts);
        cache = null; // the data changed, so read it again next time
    }
}
