package Cau_1;

public class ReverseString {
    public static String reverseString(String s) {
        String[] words = s.split(" ", -1);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            // Đảo ngược chuỗi
            result.append(new StringBuilder(words[i]).reverse());
            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseString("Lap trinh Java"));
        // Output: "paL hnirt avaJ"

        System.out.println(reverseString("Rikkei Education"));
        // Output: "iekkiR noitacudE"
    }
}
