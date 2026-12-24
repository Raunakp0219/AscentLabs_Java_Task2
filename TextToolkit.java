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
        if (cleaned.isEmpty()) {
            return false;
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

    static int countWords(String text) {
        int count = 0;
        String[] words = text.trim().split("\\s+");
        for (String word : words) {
            if (!word.replaceAll("[^A-Za-z0-9']", "").isEmpty()) {
                count++;
            }
        }
        return count;
    }

    static void printMenu(String sentence) {
        System.out.println();
        System.out.println("=== Text Toolkit ===");
        System.out.println("Current sentence: " + (sentence == null ? "(none yet)" : sentence));
        System.out.println("1. Enter a new sentence");
        System.out.println("2. Reverse the sentence");
        System.out.println("3. Check if it is a palindrome");
        System.out.println("4. Count the vowels");
        System.out.println("5. Find the longest word");
        System.out.println("6. Count the words");
        System.out.println("7. Show the full analysis");
        System.out.println("0. Quit");
        System.out.print("Choose an option: ");
    }

    static void runOption(String choice, String sentence) {
        switch (choice) {
            case "2":
                System.out.println("Reversed      : " + reverse(sentence));
                break;
            case "3":
                System.out.println("Palindrome?   : " + (isPalindrome(sentence) ? "Yes" : "No"));
                break;
            case "4":
                System.out.println("Vowel count   : " + countVowels(sentence));
                break;
            case "5":
                System.out.println("Longest word  : " + longestWord(sentence));
                break;
            case "6":
                System.out.println("Word count    : " + countWords(sentence));
                break;
            case "7":
                System.out.println("----- Full Analysis -----");
                System.out.println("Original      : " + sentence);
                System.out.println("Reversed      : " + reverse(sentence));
                System.out.println("Palindrome?   : " + (isPalindrome(sentence) ? "Yes" : "No"));
                System.out.println("Vowel count   : " + countVowels(sentence));
                System.out.println("Longest word  : " + longestWord(sentence));
                System.out.println("Word count    : " + countWords(sentence));
                break;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String sentence = null;
        boolean running = true;

        while (running) {
            printMenu(sentence);
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "0":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                case "1":
                    System.out.print("Enter a sentence: ");
                    String input = scanner.hasNextLine() ? scanner.nextLine() : "";
                    if (input.trim().isEmpty()) {
                        System.out.println("You didn't enter anything. The sentence was not changed.");
                    } else {
                        sentence = input;
                        System.out.println("Sentence saved.");
                    }
                    break;
                case "2":
                case "3":
                case "4":
                case "5":
                case "6":
                case "7":
                    if (sentence == null) {
                        System.out.println("Please enter a sentence first (option 1).");
                    } else {
                        runOption(choice, sentence);
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from the menu.");
            }
        }

        scanner.close();
    }
}