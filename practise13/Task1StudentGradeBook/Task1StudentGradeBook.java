package semestr1.practise13.Task1StudentGradeBook;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class Task1StudentGradeBook{
    public static void main(String[] args) {
        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");
        System.out.println("============== ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ==============");
        System.out.println("Студент: " + book.getStudentName());
        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);
        if (!book.setGrade("Java", 120)) {
            System.out.println("Відхилено некоректну оцінку: Java -> 120");
        }
        HashMap<String, Integer> beforeCleanup = book.getGradesCopy();
        String bestSubject = book.getBestSubject();
        int bestScore = book.getGrade(bestSubject);
        System.out.println("\n--- Стан до відсіву (" + beforeCleanup.size() + " предметів) ---");
        System.out.printf("• Середній бал:     %.2f%n", book.getAverageGrade());
        System.out.println("• Найкращий предмет: " + bestSubject + " (" + bestScore + ")");
        System.out.println("• Оцінка з \"Англійська\" (getOrDefault): " + book.getGrade("Англійська"));
        int minPass = 60;
        int removedCount = book.removeFailingSubjects(minPass);
        HashMap<String, Integer> afterCleanup = book.getGradesCopy();
        List<String> removedNames = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : beforeCleanup.entrySet()) {
            if (!afterCleanup.containsKey(entry.getKey())) {
                removedNames.add(entry.getKey());
            }
        }
        System.out.println("\n--- Очищення нескладених предметів (< " + minPass + ") через Iterator ---");
        System.out.println("🗑️ Видалено предметів: " + removedCount + " (" + String.join(", ", removedNames) + ")");
        System.out.println("• Залишилось предметів: " + afterCleanup.size());
        System.out.printf("• Новий середній бал:   %.2f%n", book.getAverageGrade());
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println("\n--- Перевірка захисної копії ---");
        System.out.println("Розмір сору після clear(): " + copy.size() + " | Розмір у журналі: " + book.getGradesCopy().size());
        System.out.println("============================================================");
    }
}