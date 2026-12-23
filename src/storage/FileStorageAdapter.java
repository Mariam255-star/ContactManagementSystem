package storage;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import model.Contact;

/** Adapter: makes ObjectFile usable as a ContactStorage. */
public class FileStorageAdapter implements ContactStorage {

    private final ObjectFile objectFile;

    public FileStorageAdapter(ObjectFile objectFile) {
        this.objectFile = objectFile;
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Contact> load() {
        // No file yet means there are no contacts.
        if (!objectFile.exists()) {
            return new ArrayList<>();
        }
        try {
            return (List<Contact>) objectFile.readObject();
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read the contacts file", e);
        } catch (ClassNotFoundException e) {
            throw new UncheckedIOException("Could not read the contacts file", new IOException(e));
        }
    }

    @Override
    public void save(List<Contact> contacts) {
        try {
            objectFile.writeObject(new ArrayList<>(contacts));
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save the contacts file", e);
        }
    }
}
