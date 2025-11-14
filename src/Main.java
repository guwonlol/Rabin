public class Main {

    public static void main(String[] args) {

        String text1 = "hello";
        String pattern1 = "ll";
        runTest("Short example", text1, pattern1);

        String text2 = "the quick brown fox jumps over the lazy dog";
        String pattern2 = "over";
        runTest("Medium example", text2, pattern2);

        String text3 = "abcxabcdabxabcdabcdabcyabcdabcyabababcdabcy";
        String pattern3 = "abcdabcy";
        runTest("Long example", text3, pattern3);
    }

    private static void runTest(String label, String text, String pattern) {
        System.out.println("=== " + label + " ===");
        System.out.println("Text   : " + text);
        System.out.println("Pattern: " + pattern);
        System.out.println("Matches: " +
                RabinKarpPolynomialRolling.rabinKarp(text, pattern));
        System.out.println();
    }
}
