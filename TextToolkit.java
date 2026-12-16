import java.util.Scanner;

public class TextToolkit {

    
    static String reverse(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return reversed;
    }

    
    static boolean isPalindrome(String text) {
        String cleaned = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                cleaned += Character.toLowerCase(c);
            }
        }
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    
    static int countVowels(String text) {
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (int i = 0; i < text.length(); i++) {
            if (vowels.indexOf(text.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }

    
    static String longestWord(String text) {
        String[] words = text.trim().split("\\s+");
        String longest = "";
        for (String word : words) {
            String cleanWord = word.replaceAll("[^A-Za-z0-9']", "");
            if (cleanWord.length() > longest.length()) {
                longest = cleanWord;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Text Toolkit ===");
        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        if (sentence.trim().isEmpty()) {
            System.out.println("You didn't enter anything. Please run the program again.");
        } else {
            System.out.println();
            System.out.println("----- Results -----");
            System.out.println("Original      : " + sentence);
            System.out.println("Reversed      : " + reverse(sentence));
            System.out.println("Palindrome?   : " + (isPalindrome(sentence) ? "Yes" : "No"));
            System.out.println("Vowel count   : " + countVowels(sentence));
            System.out.println("Longest word  : " + longestWord(sentence));
        }

        scanner.close();
    }
}