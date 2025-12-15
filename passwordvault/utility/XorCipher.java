package passwordvault.utility;
import java.security.SecureRandom;
import java.util.Base64;

public class XorCipher implements Cipher {
	private static final int SALT_LENGTH = 8;

    @Override
    public String encrypt(String plaintext, String key) throws Exception {
        if (plaintext == null) return null;

        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);

        byte[] textBytes = plaintext.getBytes("UTF-8");
        byte[] keyBytes = key.getBytes("UTF-8");

        byte[] output = new byte[salt.length + textBytes.length];
        System.arraycopy(salt, 0, output, 0, salt.length);

        for (int i = 0; i < textBytes.length; i++) {
            int keyIndex = i % keyBytes.length;
            int saltIndex = i % salt.length;
            output[salt.length + i] =
                    (byte) (textBytes[i] ^ keyBytes[keyIndex] ^ salt[saltIndex]);
        }

        return Base64.getEncoder().encodeToString(output);
    }

    @Override
    public String decrypt(String ciphertext, String key) throws Exception {
        if (ciphertext == null) return null;

        byte[] allBytes = Base64.getDecoder().decode(ciphertext);
        byte[] salt = new byte[SALT_LENGTH];
        byte[] cipherBytes = new byte[allBytes.length - SALT_LENGTH];

        System.arraycopy(allBytes, 0, salt, 0, SALT_LENGTH);
        System.arraycopy(allBytes, SALT_LENGTH, cipherBytes, 0, cipherBytes.length);

        byte[] keyBytes = key.getBytes("UTF-8");
        byte[] plainBytes = new byte[cipherBytes.length];

        for (int i = 0; i < cipherBytes.length; i++) {
            int keyIndex = i % keyBytes.length;
            int saltIndex = i % salt.length;
            plainBytes[i] =
                    (byte) (cipherBytes[i] ^ keyBytes[keyIndex] ^ salt[saltIndex]);
        }

        return new String(plainBytes, "UTF-8");
    }

}
