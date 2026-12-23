package storage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/**
 * A general tool that reads and writes any object in a file. It knows nothing
 * about contacts, so its interface does not match ContactStorage (the "adaptee").
 */
public class ObjectFile {

    private final File file;

    public ObjectFile(String fileName) {
        this.file = new File(fileName);
    }

    public boolean exists() {
        return file.exists();
    }

    public Object readObject() throws IOException, ClassNotFoundException {
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            return input.readObject();
        }
    }

    /** Writes to a temporary file first, so a failed save keeps the old data. */
    public void writeObject(Object data) throws IOException {
        File temp = new File(file.getPath() + ".tmp");
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(temp))) {
            output.writeObject(data);
        }
        Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }
}
