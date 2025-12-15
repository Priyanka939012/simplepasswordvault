package passwordvault.utility;

public interface Cipher {
	String encrypt(String plaintext, String key) throws Exception;
    String decrypt(String ciphertext, String key) throws Exception;
}
