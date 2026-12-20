/*
 * Daily Java DSA Practice - 2026-12-20
 * Problem: Check whether a string is a palindrome.
 * Approach: Compare characters using two pointers from opposite ends.
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
import java.util.Scanner;

public class PalindromeString {
    public static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        System.out.println(isPalindrome(input) ? "Palindrome" : "Not a palindrome");
        scanner.close();
    }
}
