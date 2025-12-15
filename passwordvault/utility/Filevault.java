package passwordvault.utility;
import java.io.*;
import java.util.Map;
public class Filevault extends vault{
	private static final String VAULT_FILE = "vault.dat";

    public Filevault(Cipher cipher, String masterKey) {
        super(cipher, masterKey);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void load() throws Exception {
        File file = new File(VAULT_FILE);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            entries = (Map<String, PasswordEntry>) ois.readObject();
        }
    }

    @Override
    public void save() throws Exception {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(VAULT_FILE))) {
            oos.writeObject(entries);
        }
    }
}
