public class PalindromeCheckerApp {

    public static void main(String[] args) {

        // USE CASE 2 : Handcoded Palindrome Result

        String word = "MADAM";

        System.out.println("Handcoded Word: " + word);

        if (isPalindrome(word)) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
    }

    // Method to check palindrome
    public static boolean isPalindrome(String str) {

        str = str.toLowerCase();

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}