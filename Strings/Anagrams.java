import java.util.Arrays;
import java.util.Scanner;

public class AnagramCheck {

    public static void main(String[] args) {
        // Use try-with-resources to automatically close the Scanner
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the first string: ");
            String str1 = scanner.nextLine();
            
            System.out.print("Enter the second string: ");
            String str2 = scanner.nextLine();

            String result = areAnagrams(str1, str2) ? " are Anagrams. 🎉" : " are NOT Anagrams. 😢";
            System.out.println("\"" + str1 + "\" and \"" + str2 + "\"" + result);
        }
    }

    static boolean areAnagrams(String s1, String s2) {
        // 1. Process strings to remove spaces and convert to lowercase
        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();
        
        // 2. Initial length check (shortest way to return false)
        if (s1.length() != s2.length()) return false;

        // 3. Sort and Compare: Convert to char array, sort, and compare the results
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }
}