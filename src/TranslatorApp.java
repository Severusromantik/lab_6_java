import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Клас, що реалізує перекладач з англійської на українську.
 */
class Translator {
    private final Map<String, String> dictionary;

    /**
     * Конструктор, що ініціалізує словник.
     */
    public Translator() {
        // Використання HashMap<String, String> для словника.
        this.dictionary = new HashMap<>();
    }

    /**
     * Метод для додавання пари слів до словника.
     * Обидва слова зберігаються в нижньому регістрі для нечутливого пошуку.
     */
    public void addWord(String englishWord, String ukrainianWord) {
        if (englishWord != null && ukrainianWord != null && !englishWord.trim().isEmpty()) {
            dictionary.put(englishWord.toLowerCase(), ukrainianWord.toLowerCase());
        }
    }

    /**
     * Метод для перекладу англійської фрази.
     * @param englishPhrase Фраза англійською мовою.
     * @return Перекладена фраза українською мовою.
     */
    public String translatePhrase(String englishPhrase) {
        if (englishPhrase == null || englishPhrase.trim().isEmpty()) {
            return "Фраза для перекладу порожня.";
        }

        // Розбиваємо фразу на окремі слова (за пробілами)
        String[] words = englishPhrase.trim().split("\\s+");
        StringBuilder translation = new StringBuilder();

        for (String word : words) {
            // Очищуємо слово від знаків пунктуації (залишаємо тільки літери) 
            // та переводимо у нижній регістр для пошуку.
            String cleanWord = word.replaceAll("[^a-zA-Z]", "").toLowerCase();

            // Отримуємо переклад зі словника, використовуючи властивості O(1) пошуку HashMap
            String translatedWord = dictionary.get(cleanWord);

            if (translatedWord != null && !translatedWord.isEmpty()) {
                // Додаємо перекладене слово
                translation.append(translatedWord);
            } else if (!word.trim().isEmpty()) {
                // Якщо слова немає у словнику або воно є артиклем/службовим словом,
                // додаємо його оригінальний вигляд у дужках як невідомий переклад.
                translation.append("(").append(word).append(")");
            }

            // Додаємо пробіл між словами
            translation.append(" ");
        }

        return translation.toString().trim();
    }
}

/**
 * Основний клас для запуску консольного додатка.
 */
public class TranslatorApp {

    public static void main(String[] args) {
        Translator translator = new Translator();
        Scanner scanner = new Scanner(System.in);


        // Попередньо визначені слова
        System.out.println("=== Початкове наповнення словника ===");
        translator.addWord("Hello", "Привіт");
        translator.addWord("world", "світ");
        translator.addWord("Java", "Джава");
        translator.addWord("is", "є");
        translator.addWord("a", ""); 
        translator.addWord("great", "чудовий");
        translator.addWord("programming", "програмування");
        translator.addWord("language", "мова");
        translator.addWord("this", "це");
        translator.addWord("task", "завдання");
        translator.addWord("simple", "простий");
        System.out.println("Словник заповнено базовими словами.");

        System.out.println("\n=== Додавання слів з клавіатури ===");
        String continueAdding = "так";
        while (continueAdding.equalsIgnoreCase("так")) {
            System.out.print("Введіть англійське слово: ");
            String enWord = scanner.nextLine();
            System.out.print("Введіть український переклад: ");
            String uaWord = scanner.nextLine();

            if (!enWord.trim().isEmpty() && !uaWord.trim().isEmpty()) {
                translator.addWord(enWord, uaWord);
                System.out.println("Пара слів додана: " + enWord + " -> " + uaWord);
            }

            System.out.print("Продовжити додавати слова? (так/ні): ");
            continueAdding = scanner.nextLine();
        }

        System.out.println("\n==================================");
        System.out.println("=== Введення фрази для перекладу ===");
        System.out.print("Введіть фразу англійською мовою (наприклад, 'Java is a great language'): ");
        String englishPhrase = scanner.nextLine();

        String translation = translator.translatePhrase(englishPhrase);

        System.out.println("\nОригінальна фраза: **" + englishPhrase + "**");
        System.out.println("Переклад: **" + translation + "**");
        System.out.println("==================================");

        scanner.close();
    }
}