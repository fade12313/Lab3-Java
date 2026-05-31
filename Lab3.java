/**
 * Лабораторна робота №3 — Рядки в Java
 *
 * Залікова книжка: 5601
 *   C3  = 5601 % 3  = 0  → тип: StringBuilder
 *   C17 = 5601 % 17 = 8  → відсортувати слова тексту за зростанням
 *                           кількості заданої літери в них
 *
 * Примітка: перетворення StringBuilder -> String дозволяється
 * тільки для введення та виведення даних.
 */
public class Lab3 {

    /**
     * Підраховує кількість входжень символу ch у StringBuilder s.
     * Використовує лише методи StringBuilder — без перетворення в String.
     *
     * @param s  StringBuilder для перевірки
     * @param ch символ для підрахунку
     * @return   кількість входжень
     */
    static int countChar(StringBuilder s, char ch) {
        int count = 0;
        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) == ch) count++;
        return count;
    }

    /**
     * Повертає слово з тексту за його індексом (0-based).
     * Слова розділені пробілами. Повертає StringBuilder.
     *
     * @param text вхідний текст
     * @param idx  індекс слова
     * @return     слово як StringBuilder
     */
    static StringBuilder getWord(StringBuilder text, int idx) {
        int count = 0;
        int start = 0;
        for (int i = 0; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) == ' ') {
                if (count == idx)
                    return new StringBuilder(text.substring(start, i)); // substring лише для виділення слова
                count++;
                start = i + 1;
            }
        }
        return new StringBuilder();
    }

    /**
     * Підраховує кількість слів у тексті.
     *
     * @param text вхідний текст
     * @return     кількість слів
     */
    static int wordCount(StringBuilder text) {
        if (text.length() == 0) return 0;
        int count = 1;
        for (int i = 0; i < text.length(); i++)
            if (text.charAt(i) == ' ') count++;
        return count;
    }

    /**
     * Замінює слово з індексом idx у тексті на нове слово newWord.
     *
     * @param text    вхідний текст
     * @param idx     індекс слова для заміни
     * @param newWord нове слово
     */
    static void setWord(StringBuilder text, int idx, StringBuilder newWord) {
        int count = 0;
        int start = 0;
        for (int i = 0; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) == ' ') {
                if (count == idx) {
                    text.replace(start, i, newWord.toString()); // toString лише для replace
                    return;
                }
                count++;
                start = i + 1;
            }
        }
    }

    /**
     * Головний виконавчий метод.
     * Всі змінні описані та значення їх задані тут.
     *
     * Дія (C17=8): відсортувати слова заданого тексту за зростанням
     * кількості входжень визначеного символу в них.
     */
    public static void execute() {
        // Тип даних — StringBuilder (C3 = 0)
        final char TARGET = 'a'; // задана літера для підрахунку

        // Введення даних (перетворення в StringBuilder дозволене для введення)
        StringBuilder text = new StringBuilder(
            "Java is a popular and powerful programming language that has amazing advantages"
        );

        // Виведення вхідних даних
        System.out.println("Лабораторна робота №3 | Залікова: 5601");
        System.out.println("C3=0 (StringBuilder), C17=8");
        System.out.println("Задана літера: '" + TARGET + "'");
        System.out.println("Вхідний текст: " + text); // toString для виведення
        System.out.println();

        int n = wordCount(text);

        // Сортування методом бульбашки — працюємо лише з StringBuilder
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                StringBuilder w1 = getWord(text, j);
                StringBuilder w2 = getWord(text, j + 1);
                if (countChar(w1, TARGET) > countChar(w2, TARGET)) {
                    setWord(text, j, w2);
                    setWord(text, j + 1, w1);
                }
            }
        }

        // Виведення результату (toString лише для виведення)
        System.out.println("Результат (відсортовано за кількістю '" + TARGET + "'):");
        System.out.println(text);
        System.out.println();

        // Перевірка
        System.out.println("Перевірка (слово -> кількість '" + TARGET + "'):");
        for (int i = 0; i < n; i++) {
            StringBuilder w = getWord(text, i);
            System.out.println("  " + w + " -> " + countChar(w, TARGET));
        }
    }

    public static void main(String[] args) {
        try {
            execute();
        } catch (Exception e) {
            System.err.println("Помилка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
