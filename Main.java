import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Foydalanuvchidan matn va n sonini olish
        System.out.println("Matn kiriting:");
        String input = scanner.nextLine();

        System.out.println("Necha marta uchragan so‘zlarni chiqaramiz? (n):");
        int n = scanner.nextInt();

        // So‘zlarni bo‘lish
        String[] words = input.split("\\s+");

        // Har bir so‘zning necha marta uchraganini hisoblash
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        // Natijani chiqarish
        System.out.println("Natija:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() == n) {
                System.out.println(entry.getKey());
            }
        }
    }
}
