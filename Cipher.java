package ciphers;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Cipher {

    public static void encrypt(byte aKey, InputStream input, OutputStream output) throws IOException {
        byte nextByte;
        output.write(aKey);
        while ((nextByte = (byte) input.read()) != -1) {
            output.write(aKey ^ nextByte);
        }
    }

    public static void decrypt(InputStream input, OutputStream output) throws IOException {
        byte nextByte;
        byte key = (byte) input.read();
        while ((nextByte = (byte) input.read()) != -1) {
            output.write(key ^ nextByte);
        }
    }

    public static void decryptFile(String inputPath, String outputPath) throws IOException {
        FileInputStream input = null;
        FileOutputStream output = null;

        try {
            input = new FileInputStream(inputPath);
            output = new FileOutputStream(outputPath);
            decrypt(input, output);
        } finally {
            if (input != null && output != null) {
                input.close();
                output.close();
            }
        }
    }

    public static void encryptFile(byte key, String inputPath, String outputPath) throws IOException {
        FileInputStream input = null;
        FileOutputStream output = null;

        try {
            input = new FileInputStream(inputPath);
            output = new FileOutputStream(outputPath);
            encrypt(key, input, output);
        } finally {
            if (input != null && output != null) {
                input.close();
                output.close();
            }
        }
    }

    public static List<String> buildVocabulary(String path) throws IOException {
        List<String> vocab = new ArrayList<String>();

        File file = new File(path);
        Scanner input = new Scanner(file);

        input.useDelimiter("[ \r\n\t\\-\\.,]+");
        while (input.hasNext()) {
            vocab.add(input.next().toLowerCase());
        }

        Set<String> uniqueWords = new HashSet<String>(vocab);

        vocab.clear();
        for (String word : uniqueWords) {
            vocab.add(word);
        }

        Collections.sort(vocab);

        input.close();
        return new ArrayList<String>(vocab);
    }

}
