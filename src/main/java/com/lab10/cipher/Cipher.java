package com.lab10.cipher;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Cipher {

    private static final Logger logger = LogManager.getLogger(Cipher.class);

    // шифрування: текст записується у файл через EncryptWriter
    public static void encryptToFile(String text, char key, String path) throws IOException {
        logger.debug("Шифрування: довжина тексту {}, ключ '{}' (код {}), файл {}", text.length(), key, (int) key, path);
        try (Writer writer = new EncryptWriter(
                new OutputStreamWriter(new FileOutputStream(path), StandardCharsets.UTF_8), key)) {
            for (int i = 0; i < text.length(); i++) {
                writer.write(text.charAt(i));
                // TRACE нижче рівня логера (DEBUG), тому ці повідомлення нікуди не потраплять
                logger.trace("Символ '{}' -> код {}", text.charAt(i), text.charAt(i) + key);
            }
        }
        logger.info("Текст зашифровано і записано у файл {}", path);
    }

    // дешифрування: файл читається через DecryptReader
    public static String decryptFromFile(String path, char key) throws IOException {
        logger.debug("Дешифрування файлу {} з ключем '{}'", path, key);
        StringBuilder sb = new StringBuilder();
        try (Reader reader = new DecryptReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8), key)) {
            int c;
            while ((c = reader.read()) != -1) {
                sb.append((char) c);
            }
        }
        logger.info("Файл {} розшифровано, символів: {}", path, sb.length());
        return sb.toString();
    }

    public static String readRaw(String path) throws IOException {
        return new String(Files.readAllBytes(Paths.get(path)), StandardCharsets.UTF_8);
    }
}
