package com.lab10.reflection;

import java.lang.reflect.Field;
import java.lang.reflect.InaccessibleObjectException;
import java.util.Scanner;

// Для запуску потрібен параметр VM: --add-opens java.base/java.lang=ALL-UNNAMED
// (інакше Java не дає доступ до закритих полів класу String)
public class StringReflection {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            // 1) рядок як літерал, значення для заміни задане програмно
            String literal = "Hello";
            System.out.println("=== 1. Рядок-літерал ===");
            System.out.println("До зміни:    " + literal);
            changeString(literal, "World");
            System.out.println("Після зміни: " + literal);
            // літерали зберігаються в пулі рядків, тому змінилась і інша змінна з тим самим літералом
            String another = "Hello";
            System.out.println("Інша змінна з літералом \"Hello\": " + another);

            // 2) рядок введений з клавіатури, значення для заміни теж з клавіатури
            System.out.println("\n=== 2. Рядок, введений з клавіатури ===");
            System.out.print("Введіть рядок: ");
            String input = scanner.nextLine();
            System.out.print("Введіть нове значення: ");
            String replacement = scanner.nextLine();
            System.out.println("До зміни:    " + input);
            changeString(input, replacement);
            System.out.println("Після зміни: " + input);
        } catch (InaccessibleObjectException e) {
            System.out.println("Немає доступу до поля String.value. Додайте параметр VM:");
            System.out.println("--add-opens java.base/java.lang=ALL-UNNAMED");
        } catch (ReflectiveOperationException | IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    // змінює вміст рядка через закрите поле value
    public static void changeString(String target, String newValue) throws ReflectiveOperationException {
        Field valueField = String.class.getDeclaredField("value");
        valueField.setAccessible(true);
        Object value = valueField.get(target);

        if (value instanceof char[]) {
            // Java 8 і старіші: private final char[] value
            char[] chars = (char[]) value;
            String fitted = fit(newValue, chars.length);
            fitted.getChars(0, chars.length, chars, 0);
        } else {
            // Java 9+: private final byte[] value + поле coder (0 - LATIN1, 1 - UTF16)
            Field coderField = String.class.getDeclaredField("coder");
            coderField.setAccessible(true);
            byte[] bytes = (byte[]) value;
            byte coder = coderField.getByte(target);
            int length = coder == 0 ? bytes.length : bytes.length / 2;

            // беремо байти нового значення такої ж довжини і з тим самим кодуванням
            String fitted = fit(newValue, length);
            byte[] newBytes = (byte[]) valueField.get(fitted);
            if (coderField.getByte(fitted) != coder || newBytes.length != bytes.length) {
                throw new IllegalArgumentException("нове значення має бути в тому ж кодуванні, що й рядок "
                        + "(латиниця на латиницю, кирилиця на кирилицю)");
            }
            // поле value final, тому саме поле не змінюємо, а переписуємо вміст масиву
            System.arraycopy(newBytes, 0, bytes, 0, bytes.length);
        }
    }

    // довжину масиву змінити не можна, тому нове значення обрізаємо або доповнюємо пробілами
    private static String fit(String s, int length) {
        if (s.length() > length) {
            return s.substring(0, length);
        }
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < length) {
            sb.append(' ');
        }
        return sb.toString();
    }
}
