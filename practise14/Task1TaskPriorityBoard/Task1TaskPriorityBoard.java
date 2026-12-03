package semestr1.practise14.Task1TaskPriorityBoard;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

public class Task1TaskPriorityBoard {

    public enum Priority {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    private static final EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);

    public static void addTask(Priority priority, String task) {
        board.putIfAbsent(priority, new ArrayList<>());
        board.get(priority).add(task);
    }

    public static int getTasksCount(Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int removedCount = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Priority priority = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();

            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    System.out.printf("  🗑️ %-10s Видалено через Iterator.remove(): %s%n",
                            "[" + priority + "]", task);
                    it.remove();
                    removedCount++;
                }
            }
        }

        System.out.println("  Всього очищено виконаних задач: " + removedCount);
        System.out.println("\n[4. АКТУАЛЬНИЙ СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ]:");
        printBoard(board, "Залишилось активних задач");

        return removedCount;
    }

    private static void printBoard(EnumMap<Priority, ArrayList<String>> targetBoard, String totalLabel) {
        int totalTasks = 0;
        for (Priority priority : Priority.values()) {
            ArrayList<String> tasks = targetBoard.getOrDefault(priority, new ArrayList<>());
            int count = tasks.size();
            totalTasks += count;
            System.out.printf("  %-10s (%d шт.): %s%n", "[" + priority + "]", count, tasks);
        }
        System.out.println("  " + totalLabel + ": " + totalTasks);
    }

    public static void main(String[] args) {
        addTask(Priority.LOW, "Оновити README проєкту");
        addTask(Priority.LOW, "Очистити старі логи [DONE]");

        addTask(Priority.MEDIUM, "Додати unit-тести для сервісу");
        addTask(Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");

        addTask(Priority.HIGH, "Оптимізувати SQL-запит");
        addTask(Priority.HIGH, "Виправити баг авторизації [DONE]");

        addTask(Priority.CRITICAL, "Усунути витік пам'яті на проді");
        addTask(Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        System.out.println("============= ДОШКА ПРІОРИТЕТІВ ЗАДАЧ (ENUMMAP + ITERATOR) =============");
        System.out.println("[1. ПОЧАТКОВИЙ СТАН ДОШКИ (ПОРЯДОК ENUM: LOW → CRITICAL)]:");
        printBoard(board, "Загальна кількість задач на дошці");

        System.out.println("\n[2. ПЕРЕВІРКА ЗАБОРОНИ NULL-КЛЮЧА В ENUMMAP]:");
        System.out.println("  ❌ Спроба виконати board.put(null, ...):");
        try {
            board.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("  ⚡ Перехоплено NullPointerException! EnumMap не дозволяє null-ключі (індексація за enum.ordinal()).");
        }

        System.out.println("\n[3. БЕЗПЕЧНЕ ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ЧЕРЕЗ ITERATOR.REMOVE()]:");
        removeCompletedTasks(board);
        System.out.println("========================================================================");
    }
}