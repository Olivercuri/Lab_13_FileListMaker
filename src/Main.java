import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    private static Scanner console = new Scanner(System.in);

    private static ArrayList<String> list = new ArrayList<>();

    private static boolean needsToBeSaved = false;

    private static Path currentFile = null;

    public static void main(String[] args) {

        boolean quit = false;

        while (!quit) {

            displayMenu();

            String choice = SafeInput.getRegExString(
                    console,
                    "Enter your choice: ",
                    "[AaDdIiMmVvOoSsCcQq]"
            ).toUpperCase();

            try {

                switch (choice) {

                    case "A":
                        addItem();
                        break;

                    case "D":
                        deleteItem();
                        break;

                    case "I":
                        insertItem();
                        break;

                    case "M":
                        moveItem();
                        break;

                    case "V":
                        viewList();
                        break;

                    case "O":
                        openList();
                        break;

                    case "S":
                        saveList();
                        break;

                    case "C":
                        clearList();
                        break;

                    case "Q":
                        quit = quitProgram();
                        break;
                }

            } catch (IOException e) {

                System.out.println("File error: " + e.getMessage());
            }
        }

        System.out.println("Goodbye!");
    }

    // Display menu
    private static void displayMenu() {

        System.out.println("\n========== FILE LIST MAKER ==========");

        System.out.println("Current File: " +
                (currentFile == null ? "New List" : currentFile.getFileName()));

        System.out.println("Unsaved Changes: " + needsToBeSaved);

        System.out.println("\nA - Add Item");
        System.out.println("D - Delete Item");
        System.out.println("I - Insert Item");
        System.out.println("M - Move Item");
        System.out.println("V - View List");
        System.out.println("O - Open List");
        System.out.println("S - Save List");
        System.out.println("C - Clear List");
        System.out.println("Q - Quit");

        System.out.println("=====================================");
    }

    // Add item
    private static void addItem() {

        String item = SafeInput.getNonZeroLenString(
                console,
                "Enter item to add: "
        );

        list.add(item);

        needsToBeSaved = true;

        System.out.println("Item added!");
    }

    // Delete item
    private static void deleteItem() {

        if (list.isEmpty()) {

            System.out.println("The list is empty.");
            return;
        }

        viewList();

        int position = SafeInput.getRangedInt(
                console,
                "Enter item number to delete: ",
                1,
                list.size()
        );

        String removed = list.remove(position - 1);

        needsToBeSaved = true;

        System.out.println("Removed: " + removed);
    }

    // Insert item
    private static void insertItem() {

        viewList();

        int position = SafeInput.getRangedInt(
                console,
                "Enter insertion position: ",
                1,
                list.size() + 1
        );

        String item = SafeInput.getNonZeroLenString(
                console,
                "Enter item to insert: "
        );

        list.add(position - 1, item);

        needsToBeSaved = true;

        System.out.println("Item inserted!");
    }

    // Move item
    private static void moveItem() {

        if (list.isEmpty()) {

            System.out.println("The list is empty.");
            return;
        }

        viewList();

        int oldPosition = SafeInput.getRangedInt(
                console,
                "Enter item number to move: ",
                1,
                list.size()
        );

        int newPosition = SafeInput.getRangedInt(
                console,
                "Enter new position: ",
                1,
                list.size()
        );

        if (oldPosition != newPosition) {

            String item = list.remove(oldPosition - 1);

            list.add(newPosition - 1, item);

            needsToBeSaved = true;

            System.out.println("Item moved!");
        } else {

            System.out.println("Item is already in that position.");
        }
    }

    // View list
    private static void viewList() {

        System.out.println("\nCURRENT LIST");

        if (list.isEmpty()) {

            System.out.println("The list is empty.");

        } else {

            for (int i = 0; i < list.size(); i++) {

                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }

    // Open list from disk
    private static void openList() throws IOException {

        if (needsToBeSaved) {

            System.out.println("You have unsaved changes.");

            boolean save = SafeInput.getYNConfirm(
                    console,
                    "Would you like to save before opening another file?"
            );

            if (save) {
                saveList();

                if (needsToBeSaved) {
                    return;
                }
            } else {

                boolean discard = SafeInput.getYNConfirm(
                        console,
                        "Discard your unsaved changes?"
                );

                if (!discard) {
                    return;
                }
            }
        }

        String fileName = SafeInput.getNonZeroLenString(
                console,
                "Enter filename to open (without .txt): "
        );

        if (!fileName.toLowerCase().endsWith(".txt")) {
            fileName += ".txt";
        }

        Path file = Paths.get("src", fileName);

        if (!Files.exists(file)) {

            System.out.println("File does not exist.");
            return;
        }

        list = new ArrayList<>(Files.readAllLines(file));

        currentFile = file;

        needsToBeSaved = false;

        System.out.println("File loaded successfully!");
    }

    // Save list to disk
    private static void saveList() throws IOException {

        if (currentFile == null) {

            String fileName = SafeInput.getNonZeroLenString(
                    console,
                    "Enter filename to save (without .txt): "
            );

            if (!fileName.toLowerCase().endsWith(".txt")) {
                fileName += ".txt";
            }

            currentFile = Paths.get("src", fileName);
        }

        Files.write(currentFile, list);

        needsToBeSaved = false;

        System.out.println("File saved successfully!");
        System.out.println("Saved to: " + currentFile.toAbsolutePath());
    }

    // Clear list
    private static void clearList() {

        if (!list.isEmpty()) {

            list.clear();

            needsToBeSaved = true;

            System.out.println("List cleared!");
        } else {

            System.out.println("The list is already empty.");
        }
    }

    // Quit program
    private static boolean quitProgram() throws IOException {

        if (needsToBeSaved) {

            System.out.println("You have unsaved changes!");

            boolean save = SafeInput.getYNConfirm(
                    console,
                    "Would you like to save before quitting?"
            );

            if (save) {

                saveList();

                if (needsToBeSaved) {
                    return false;
                }
            } else {

                boolean discard = SafeInput.getYNConfirm(
                        console,
                        "Are you sure you want to discard your changes?"
                );

                if (!discard) {
                    return false;
                }
            }
        }

        return true;
    }
}
