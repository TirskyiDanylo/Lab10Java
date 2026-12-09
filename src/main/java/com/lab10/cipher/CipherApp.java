package com.lab10.cipher;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class CipherApp {

    private static final Logger logger = LogManager.getLogger(CipherApp.class);

    private static Scanner scanner = new Scanner(System.in);
    // тексти інтерфейсу беруться з resources/location/messages_*.properties
    private static ResourceBundle messages = ResourceBundle.getBundle("location.messages", Locale.forLanguageTag("uk"));

    public static void main(String[] args) {
        logger.info("Програму запущено");
        boolean running = true;
        while (running) {
            System.out.println("\n===== " + messages.getString("menu.title") + " =====");
            System.out.println("1. " + messages.getString("menu.encrypt"));
            System.out.println("2. " + messages.getString("menu.decrypt"));
            System.out.println("3. " + messages.getString("menu.language"));
            System.out.println("0. " + messages.getString("menu.exit"));
            System.out.print(messages.getString("menu.choose") + " ");
            String choice = scanner.nextLine();
            logger.debug("Вибрано пункт меню: {}", choice);
            switch (choice) {
                case "1":
                    encrypt();
                    break;
                case "2":
                    decrypt();
                    break;
                case "3":
                    chooseLanguage();
                    break;
                case "0":
                    running = false;
                    System.out.println(messages.getString("bye"));
                    break;
                default:
                    logger.warn("Невірний пункт меню: {}", choice);
                    System.out.println(messages.getString("menu.invalid"));
            }
        }
        logger.info("Програму завершено");
    }

    private static void encrypt() {
        try {
            System.out.print(messages.getString("enter.text") + " ");
            String text = scanner.nextLine();
            if (text.isEmpty()) {
                throw new IllegalArgumentException(messages.getString("error.emptyText"));
            }
            char key = readKey();
            System.out.print(messages.getString("enter.path") + " ");
            String path = scanner.nextLine();

            Cipher.encryptToFile(text, key, path);
            System.out.println(messages.getString("result.encrypted") + " " + Cipher.readRaw(path));
        } catch (IllegalArgumentException e) {
            logger.warn("Некоректні дані: {}", e.getMessage());
            System.out.println(messages.getString("error") + " " + e.getMessage());
        } catch (IOException e) {
            logger.error("Помилка запису у файл", e);
            System.out.println(messages.getString("error.file") + " " + e.getMessage());
        }
    }

    private static void decrypt() {
        String path = "";
        try {
            System.out.print(messages.getString("enter.path") + " ");
            path = scanner.nextLine();
            char key = readKey();
            String text = Cipher.decryptFromFile(path, key);
            System.out.println(messages.getString("result.decrypted") + " " + text);
        } catch (IllegalArgumentException e) {
            logger.warn("Некоректні дані: {}", e.getMessage());
            System.out.println(messages.getString("error") + " " + e.getMessage());
        } catch (FileNotFoundException e) {
            logger.error("Файл не знайдено: {}", path);
            System.out.println(messages.getString("error.notFound") + " " + path);
        } catch (IOException e) {
            logger.error("Помилка читання файлу {}", path, e);
            System.out.println(messages.getString("error.file") + " " + e.getMessage());
        }
    }

    private static char readKey() {
        System.out.print(messages.getString("enter.key") + " ");
        String key = scanner.nextLine();
        if (key.length() != 1) {
            throw new IllegalArgumentException(messages.getString("error.key"));
        }
        return key.charAt(0);
    }

    private static void chooseLanguage() {
        System.out.println("1. Українська");
        System.out.println("2. English");
        System.out.print(messages.getString("menu.choose") + " ");
        String choice = scanner.nextLine();
        Locale locale;
        if (choice.equals("1")) {
            locale = Locale.forLanguageTag("uk");
        } else if (choice.equals("2")) {
            locale = Locale.ENGLISH;
        } else {
            logger.warn("Невірний вибір мови: {}", choice);
            System.out.println(messages.getString("menu.invalid"));
            return;
        }
        messages = ResourceBundle.getBundle("location.messages", locale);
        logger.info("Мову інтерфейсу змінено на {}", locale.getLanguage());
        System.out.println(messages.getString("language.changed"));
    }
}
