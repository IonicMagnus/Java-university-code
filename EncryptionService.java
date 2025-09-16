import java.util.Base64;

// EncryptionStrategy interface
interface EncryptionStrategy {
    String encrypt(String text);
}

// CaesarCipherEncryption strategy
class CaesarCipherEncryption implements EncryptionStrategy {
    private final int shift;

    public CaesarCipherEncryption(int shift) {
        this.shift = shift % 26; // Normalize shift to 0-25
    }

    @Override
    public String encrypt(String text) {
        if (text == null) return null;
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                result.append((char) (base + ((c - base + shift) % 26)));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}

// Base64Encryption strategy
class Base64Encryption implements EncryptionStrategy {
    @Override
    public String encrypt(String text) {
        if (text == null) return null;
        return Base64.getEncoder().encodeToString(text.getBytes());
    }
}

// XOREncryption strategy
class XOREncryption implements EncryptionStrategy {
    private final char key;

    public XOREncryption(char key) {
        this.key = key;
    }

    @Override
    public String encrypt(String text) {
        if (text == null) return null;
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            result.append((char) (c ^ key));
        }
        return result.toString();
    }
}

// ReverseStringEncryption strategy
class ReverseStringEncryption implements EncryptionStrategy {
    @Override
    public String encrypt(String text) {
        if (text == null) return null;
        return new StringBuilder(text).reverse().toString();
    }
}

// DuplicateCharacterEncryption strategy
class DuplicateCharacterEncryption implements EncryptionStrategy {
    @Override
    public String encrypt(String text) {
        if (text == null) return null;
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            result.append(c).append(c);
        }
        return result.toString();
    }
}

// EncryptionService context class
public class EncryptionService {
    private EncryptionStrategy strategy;

    public void setEncryptionStrategy(EncryptionStrategy strategy) {
        this.strategy = strategy;
    }

    public String encrypt(String text) {
        if (strategy == null) {
            throw new IllegalStateException("Encryption strategy not set");
        }
        return strategy.encrypt(text);
    }
}