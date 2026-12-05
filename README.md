# Лабораторна робота 1

Виконала: ІО-45 Устілова С. В.

Тема: Сучасні можливості Java та підхід Data-Oriented Programming (DOP).

Мета: Навчитися моделювати незмінні дані за допомогою Records та Sealed Types, розділяти дані й алгоритми, реалізовувати вичерпну бізнес-логіку через Switch Expressions та Pattern Matching, а також використовувати Text Blocks.


## 1. Варіант завдання

Варіант визначається за формулою V = N mod 3, де N — порядковий номер студента у списку групи.

- N = 17
- V = 17 mod 3 = 2

Отже, виконано **варіант 2: Notification (система сповіщень)**.

## 2. Опис проєкту

Змоделювати сповіщення різних типів (текстове, зображення, аудіо) та написати сервіс, який перетворює кожне сповіщення на текстовий рядок. Дані та логіка їх обробки розділені: дані зберігаються в незмінних класах, а вся логіка винесена в окремий клас-обробник.

### 2.1. Класи даних

Усі класи знаходяться в пакеті `ua.kpi.comsys.dop`.

- `Notification` — sealed interface, спільний тип для всіх сповіщень.
- `TextMsg(String sender, String text)` — текстове повідомлення.
- `ImageMsg(String sender, String url, int sizeKb)` — зображення.
- `AudioMsg(String sender, int durationSeconds)` — аудіо.

Перевірка даних виконується в конструкторах records. Якщо дані некоректні, кидається `IllegalArgumentException`:
- `sender`, `text`, `url` не можуть бути `null`, порожніми чи складатися лише з пробілів;
- `sizeKb` та `durationSeconds` мають бути більшими за 0.

### 2.2. Клас-обробник

`NotificationProcessor` має єдиний метод `String process(Notification notification)`.

- Якщо передано `null`, кидається `IllegalArgumentException("Notification cannot be null")`.
- Для кожного типу сповіщення повертається рядок за шаблоном.

Приклади результату:

```
Notification: TEXT
From: Alice
Message: Hello, world!
```

```
Notification: IMAGE
From: Bob
URL: https://example.com/cat.png (512 KB)
```

```
Notification: AUDIO
From: Carol
Duration: 42 seconds
```

### 2.3. Структура проєкту

- `src/main/java/ua/kpi/comsys/dop/` — вихідний код (records, обробник, клас `Main` з прикладом);
- `src/test/java/ua/kpi/comsys/dop/` — юніт-тести;
- `pom.xml` — налаштування Maven (Java 21, JUnit 5).

## 3. Запуск тестів

### 3.1. Інструменти

- JDK 21 або новіша версія
- IntelliJ IDEA
- Maven

### 3.2. Тести

- `NotificationProcessorTest` — перевіряє всі три гілки `switch` та випадок `null`;
- `RecordValidationTest` — перевіряє, що records відхиляють некоректні дані.

### 3.3. Запуск в IntelliJ IDEA

1. Відкрити проект в IntelliJ IDEA.
2. Переконатися, що вибрано JDK 21 або новіший.
3. У дереві проекту клацнути правою кнопкою на папці `src/test/java`.
4. Вибрати Run 'All Tests'.

### 3.4. Запуск з командного рядка

У папці проекту виконати:

```bash
mvn test
```

### 3.5. Очікуваний результат

Усі тести мають пройти успішно. У консолі Maven з'являється повідомлення `BUILD SUCCESS`.

## 4. Запуск програми

```bash
javac -d out src/main/java/ua/kpi/comsys/dop/*.java
java -cp out ua.kpi.comsys.dop.Main
```