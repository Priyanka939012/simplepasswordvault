package passwordvault.utility;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class PasswordPolicy {
	   private int minLength = 8;
	    private boolean requireUpper = true;
	    private boolean requireDigit = true;
	    private boolean requireSymbol = true;
	    private String algorithm = "XOR";
	    private String masterPassword = "admin";

	    public PasswordPolicy() {
	        load();
	    }

	    private void load() {
	        try {
	            File f = new File("policies.cfg");
	            if (!f.exists()) return;

	            Properties props = new Properties();
	            try (FileInputStream fis = new FileInputStream(f)) {
	                props.load(fis);
	            }

	            minLength = Integer.parseInt(props.getProperty("minLength", "8"));
	            requireUpper = Boolean.parseBoolean(props.getProperty("requireUpper", "true"));
	            requireDigit = Boolean.parseBoolean(props.getProperty("requireDigit", "true"));
	            requireSymbol = Boolean.parseBoolean(props.getProperty("requireSymbol", "true"));
	            algorithm = props.getProperty("algorithm", "XOR");
	            masterPassword = props.getProperty("masterPassword", "admin");

	        } catch (Exception e) {
	            System.err.println("Error reading policies.cfg: " + e.getMessage());
	        }
	    }

	    public String getMasterPassword() {
	        return masterPassword;
	    }
}
