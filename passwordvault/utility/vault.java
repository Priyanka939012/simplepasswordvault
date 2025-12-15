package passwordvault.utility;
import java.util.HashMap;
import java.util.Map;

public abstract class vault {
	  protected Map<String, PasswordEntry> entries = new HashMap<>();
	    protected Cipher cipher;
	    protected String masterKey;

	    public vault(Cipher cipher, String masterKey) {
	        this.cipher = cipher;
	        this.masterKey = masterKey;
	    }

	    public void addEntry(String service, String username, String plainPassword) throws Exception {
	        String encrypted = cipher.encrypt(plainPassword, masterKey);
	        PasswordEntry entry = new PasswordEntry(service, username, encrypted);
	        entries.put(service.toLowerCase(), entry);
	    }

	    public PasswordEntry getEntry(String service) {
	        return entries.get(service.toLowerCase());
	    }

	    public PasswordEntry deleteEntry(String service) {
	        return entries.remove(service.toLowerCase());
	    }

	    public Map<String, PasswordEntry> getAllEntries() {
	        return entries;
	    }

	    public abstract void load() throws Exception;
	    public abstract void save() throws Exception;
}
