package Cau_1;

public class Compression {
    public static String compress(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        // Thêm vào cuối mảng
        compressed.append(s.charAt(s.length() - 1)).append(count);

        String result = compressed.toString();
        return result.length() < s.length() ? result : s;
    }

    public static void main(String[] args) {
        System.out.println(compress("aabcccccaaa")); // Output: a2b1c5a3

        System.out.println(compress("aabbcc"));      // Output: aabbcc
    }
}
