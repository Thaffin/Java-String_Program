public class DuplicateLetters {
    public static void main(String[] args) {
        String str = "banana";
        for (int i = 0; i < str.length(); i++) {
            int count = 0;
            boolean alreadyPrinted = false;
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }
            for (int k = 0; k < i; k++) {
                if (str.charAt(i) == str.charAt(k)) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if (!alreadyPrinted && count > 0) {
                System.out.println(str.charAt(i) + " = " + count);
            }
        }
    }
}