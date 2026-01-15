import java.util.Scanner;

public class TextEditor {
    private static String[] lines = new String[50];
    private static int lineCount = 0;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Console Text Editor ---");
            System.out.println("1. Add Line\n2. Display Content\n3. Insert Line\n4. Delete Line\n5. Search Word\n6. Replace Word\n7. Convert Case\n8. Statistics\n9. Exit");
            System.out.print("Choose option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter line to add: ");
                    lines[lineCount++] = sc.nextLine();
                    System.out.println("Line added successfully!");
                    break;
                case 2:
                    displayText();
                    break;
                case 3:
                    System.out.print("Enter position to insert (1 to " + (lineCount + 1) + "): ");
                    int insPos = Integer.parseInt(sc.nextLine()) - 1;
                    System.out.print("Enter line: ");
                    String insLine = sc.nextLine();
                    for (int i = lineCount; i > insPos; i--) {
                        lines[i] = lines[i - 1];
                    }
                    lines[insPos] = insLine;
                    lineCount++;
                    System.out.println("Line inserted successfully!");
                    break;
                case 4:
                    System.out.print("Enter position to delete: ");
                    int delPos = Integer.parseInt(sc.nextLine()) - 1;
                    for (int i = delPos; i < lineCount - 1; i++) {
                        lines[i] = lines[i + 1];
                    }
                    lines[--lineCount] = null;
                    System.out.println("Line deleted successfully!");
                    break;
                case 5:
                    System.out.print("Enter word to search: ");
                    String search = sc.nextLine().toLowerCase();
                    for (int i = 0; i < lineCount; i++) {
                        if (lines[i].toLowerCase().contains(search)) {
                            System.out.println("Found in line " + (i + 1) + ": " + lines[i]);
                        }
                    }
                    break;
                case 6:
                    System.out.print("Enter word to replace: ");
                    String oldWord = sc.nextLine();
                    System.out.print("Enter new word: ");
                    String newWord = sc.nextLine();
                    for (int i = 0; i < lineCount; i++) {
                        lines[i] = lines[i].replace(oldWord, newWord);
                    }
                    System.out.println("Replacement done.");
                    break;
                case 7:
                    System.out.print("Convert to (1) Uppercase or (2) Lowercase: ");
                    int caseChoice = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < lineCount; i++) {
                        lines[i] = (caseChoice == 1) ? lines[i].toUpperCase() : lines[i].toLowerCase();
                    }
                    System.out.println("Text converted.");
                    break;
                case 8:
                    int totalWords = 0;
                    int totalChars = 0;
                    for (int i = 0; i < lineCount; i++) {
                        totalChars += lines[i].length();
                        String[] words = lines[i].trim().split("\\s+");
                        if (!lines[i].trim().isEmpty()) totalWords += words.length;
                    }
                    System.out.println("Total words: " + totalWords);
                    System.out.println("Total characters: " + totalChars);
                    break;
                case 9:
                    System.exit(0);
            }
        }
    }

    private static void displayText() {
        System.out.println("\n--- Text Editor Content ---");
        for (int i = 0; i < lineCount; i++) {
            System.out.println((i + 1) + ": " + lines[i]);
        }
    }
}
