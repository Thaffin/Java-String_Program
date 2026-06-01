public class DuplicateWords {
    public static void main(String[] args) {
        String str = "hello world hello java world hello";
        String[] words = str.split(" ");

        for (int i = 0; i < words.length; i++) {
            int count = 0;
            boolean alreadyPrinted = false;

            // Count occurrences ahead
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                }
            }

            // Check if already printed
            for (int k = 0; k < i; k++) {
                if (words[i].equals(words[k])) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                System.out.println(words[i] + " = " + count);
            }
        }
    }
}