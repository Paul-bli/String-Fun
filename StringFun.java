import java.util.*;

class StringFun {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String original = scn.nextLine();

        // Cleaned version (no spaces, letters only)
        String cleaned = original.replaceAll("[^A-Za-z0-9]", "").toLowerCase();

        // Reversed string
        String reversed = new StringBuilder(original).reverse().toString();

        // Reverse by words
        String wordReverse = reverseWords(original);

        // Count vowels and consonants
        int vowels = countVowels(original);
        int consonants = countConsonants(original);

        // Character frequency
        Map<Character, Integer> freq = charFrequency(original);

        System.out.println("\n========== STRING ANALYSIS REPORT ==========\n");

        System.out.println("Original String       : " + original);
        System.out.println("Length                : " + original.length());
        System.out.println("Uppercase             : " + original.toUpperCase());
        System.out.println("Lowercase             : " + original.toLowerCase());
        System.out.println("Reversed              : " + reversed);
        System.out.println("Words Reversed        : " + wordReverse);
        System.out.println("Cleaned (A-Z,0-9)     : " + cleaned);
        System.out.println("Vowel Count           : " + vowels);
        System.out.println("Consonant Count       : " + consonants);

        System.out.println("\nCharacter Frequency:");
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            System.out.println("  " + entry.getKey() + " → " + entry.getValue());
        }

        System.out.println("\n============================================");
    }

    // Reverse words individually
    public static String reverseWords(String str) {
        String[] words = str.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(new StringBuilder(w).reverse()).append(" ");
        }
        return sb.toString().trim();
    }

    // Count vowels
    public static int countVowels(String str) {
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (char c : str.toCharArray()) {
            if (vowels.indexOf(c) != -1) count++;
        }
        return count;
    }

    // Count consonants
    public static int countConsonants(String str) {
        int count = 0;
        for (char c : str.toCharArray()) {
            if (Character.isLetter(c) && "aeiouAEIOU".indexOf(c) == -1) count++;
        }
        return count;
    }

    // Character frequency (Counts letters/digits only)
    public static Map<Character, Integer> charFrequency(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                char key = Character.toLowerCase(c);
                map.put(key, map.getOrDefault(key, 0) + 1);
            }
        }
        return map;
    }
}
