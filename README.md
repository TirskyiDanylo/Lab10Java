# Лабораторна робота №10 — Мова програмування Java (Reflection, Logging, i18n)

Тірський Д.С., ІО-45

1. **Рефлексія** — `com.lab10.reflection.StringReflection`: зміна значення рядка через закрите поле `String.value`.
   Потрібен параметр VM: `--add-opens java.base/java.lang=ALL-UNNAMED`
   (в IntelliJ: Run → Edit Configurations → Modify options → Add VM options).
2. **Логування (Log4j2)** — `com.lab10.cipher.CipherApp` (завдання 5.3 з ЛР5 — шифрування).
   Налаштування `src/main/resources/log4j2.xml`: у консоль — тільки WARN і ERROR,
   у файл `logs/app.log` — від DEBUG, повідомлення TRACE відкидаються.
3. **Інтернаціоналізація** — пункт меню «Вибір мови», `ResourceBundle`,
   файли `src/main/resources/location/messages*.properties` (українська, англійська).

Відкрити як Maven-проєкт в IntelliJ IDEA.
