package ciphers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.net.URI;

import java.io.IOException;
import java.util.List;

public class CipherTest {
    private byte[] plainText = { (byte)0xA6, (byte)0xE1, (byte)0xFD };
    private byte key = (byte)0xAA;
    private byte[] cipherText = { (byte)0xAA, 0x0C, 0x4B, 0x57 };
    
    @Test
    public void testEncrypt() throws IOException {
        ByteArrayInputStream input = new ByteArrayInputStream(plainText);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Cipher.encrypt(key, input, output);
        byte[] outputData = output.toByteArray();
        assertEquals(4, outputData.length);
        for(int i = 0; i < outputData.length; ++i){
            assertEquals(cipherText[i], outputData[i]);
        }
    }

    @Test
    public void testDecrypt() throws IOException {
        ByteArrayInputStream input = new ByteArrayInputStream(cipherText);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Cipher.decrypt(input, output);
        byte[] outputData = output.toByteArray();
        assertEquals(3, outputData.length);
        for(int i = 0; i < outputData.length; ++i){
            assertEquals(plainText[i], outputData[i]);
        }
    }

    @Test
    public void testDecryptFile() throws Exception {
        Cipher.decryptFile("C:\\Users\\nbarsch\\Desktop\\coded", "C:\\Users\\nbarsch\\Desktop\\story.txt");
        Path codedPath = Paths.get(new URI("file:///C:/Users/nbarsch/Desktop/coded"));
        Path storyPath = Paths.get(new URI("file:///Users/nbarsch/Desktop/story.txt"));
        assertTrue(Files.exists(storyPath));
        assertEquals(Files.size(storyPath), Files.size(codedPath) - 1);
    }

    @Test
    public void testEncryptFile() throws Exception {
        Path codedPath = Paths.get(new URI("file:///C:/Users/nbarsch/Desktop/coded"));
        Path obfuscatedPath = Paths.get(new URI("file:///C:/Users/nbarsch/Desktop/obfuscated"));
        byte[] fileContents = Files.readAllBytes(codedPath);
        byte key = fileContents[0];
        Cipher.encryptFile(key, "/Users/nbarsch/Desktop/story.txt", "/Users/nbarsch/Desktop/obfuscated");
        byte[] obfuscatedContents = Files.readAllBytes(obfuscatedPath);
        assertEquals(fileContents.length, obfuscatedContents.length);
        for(int i = 0; i < fileContents.length; ++i){
            assertEquals(fileContents[i], obfuscatedContents[i]);
        }
    }

    @Test
    public void testVocabulary() throws IOException {
        List<String> vocabulary = Cipher.buildVocabulary( "/Users/nbarsch/Desktop/story.txt");
        assertEquals(64, vocabulary.size());
        assertEquals(vocabulary.get(0), "a");
        assertEquals(vocabulary.get(63), "worst");
    }
}
