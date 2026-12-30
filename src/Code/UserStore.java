package Code;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;

/** Saves accounts in users.txt, one per line: username:salt:passwordHash */
public class UserStore {

    private final Path file;

    public UserStore() {
        this(Path.of("users.txt"));
    }

    public UserStore(Path file) {
        this.file = file;
    }

    /** Returns false if the username is already taken. */
    public boolean register(String username, String password) throws IOException {
        if (find(username) != null) {
            return false;
        }
        byte[] random = new byte[16];
        new SecureRandom().nextBytes(random);
        String salt = HexFormat.of().formatHex(random);
        String line = username + ":" + salt + ":" + hash(salt, password) + System.lineSeparator();
        Files.writeString(file, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        return true;
    }

    public boolean login(String username, String password) throws IOException {
        String[] user = find(username);
        return user != null && user[2].equals(hash(user[1], password));
    }

    private String[] find(String username) throws IOException {
        if (!Files.exists(file)) {
            return null;
        }
        for (String line : Files.readAllLines(file)) {
            String[] parts = line.split(":");
            if (parts.length == 3 && parts[0].equalsIgnoreCase(username)) {
                return parts;
            }
        }
        return null;
    }

    private String hash(String salt, String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] result = md.digest((salt + password).getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(result);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
