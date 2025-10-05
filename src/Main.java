import java.util.*;

public class Main {
    static Scanner input = new Scanner(System.in);
    static HashMap<String, ArrayList<String>> characterLog = new HashMap<>();

    public static void main(String[] args) {
        createCharacters();
        printCharacterLogs();
        waitForUser();
        promptMenu();
    }

    private static void promptMenu() {
        while (true) {
            printToConsole("""
                    ---------- MENU ----------
                    1... Add quest
                    2... Remove quest
                    3... Quest log
                    ....
                    0... Quit
                    --------------------------
                    """);
            int userInput = input.nextInt();
            input.nextLine();
            switch (userInput) {
                case 1:
                    addQuest();
                    break;
                case 2:
                    removeQuest();
                    break;
                case 3:
                    printCharacterLogs();
                    waitForUser();
                    break;
                default:
                    return;
            }
        }
    }

    private static void removeQuest() {
        printToConsole("Which characters questlog would you like to edit?\n");
        for (Map.Entry<String, ArrayList<String>> entry : characterLog.entrySet()) {
            printToConsole(" - " + entry.getKey(), false);
        }
        System.out.print("I would like to edit: ");
        String character = input.nextLine();

        printCharacterLogs(character);
        printToConsole("Which quest would you like to remove?", false);
        System.out.print("I would like to remove: ");

        int questToRemove = input.nextInt();
        input.nextLine();

        ArrayList<String> quests = characterLog.get(character);
        quests.remove((questToRemove - 1));
    }

    private static void addQuest() {
        printToConsole("Which characters questlog would you like to edit?\n");
        for (Map.Entry<String, ArrayList<String>> entry : characterLog.entrySet()) {
            printToConsole(" - " + entry.getKey(), false);
        }
        System.out.print("I would like to edit: ");
        String character = input.nextLine();

        printCharacterLogs(character);
        printToConsole("Please enter the new quest.", false);
        System.out.print("New quest: ");

        String newQuest = input.nextLine();
        ArrayList<String> quests = characterLog.get(character);
        quests.add(newQuest);
    }

    private static void printCharacterLogs() {
        clearConsole();
        for (Map.Entry<String, ArrayList<String>> entry : characterLog.entrySet()) {
            printToConsole("\n\n---------- " + entry.getKey() + " ----------", false);

            ArrayList<String> quests = entry.getValue();

            for (int n = 0; n < quests.size(); n++) {
                printToConsole("Quest " + (n + 1) + ": " + quests.get(n), false);
            }
        }
        System.out.println();
    }

    private static void printCharacterLogs(String character) {
        clearConsole();
        printToConsole("\n\n---------- " + character + " ----------", false);

        ArrayList<String> quests = characterLog.get(character);

        if (quests == null) {
            printToConsole("No character found with name: " + character, false);
            return;
        }

        for (int n = 0; n < quests.size(); n++) {
            printToConsole("Quest " + (n + 1) + ": " + quests.get(n), false);
        }

        System.out.println();
    }


    private static void createCharacters() {
        printToConsole("""
                --------- CHARACTER CREATION ----------
                How many characters do you wish to add?
                """);
        int amountCharacters = input.nextInt();
        input.nextLine();
        String name;
        String quest1;
        String quest2;
        String quest3;

        for (int n = 0; n < amountCharacters; n++) {
            printToConsole("Enter the name of player " + (n + 1) + ":");
            System.out.print("Name: ");
            name = input.nextLine();

            printToConsole("Welcome, " + name + "!");
            printToConsole("Please enter your first quest (1/3)", false);
            System.out.print("Quest: ");
            quest1 = input.nextLine();

            printToConsole("Please enter your second quest (2/3)");
            System.out.print("Quest: ");
            quest2 = input.nextLine();


            printToConsole("Please enter your third quest (3/3)");
            System.out.print("Quest: ");
            quest3 = input.nextLine();

            characterLog.put(name, new ArrayList<>(List.of(quest1, quest2, quest3)));

        }
    }

    public static void clearConsole() {
        for (int n = 0; n < 20; n++) {
            System.out.println();
        }
    }

    public static void waitForUser() {
        System.out.println("Press enter to continue...");
        input.nextLine();
    }

    public static void printToConsole(String text, boolean clear) {
        if (clear) {
            clearConsole();
        }
        System.out.println(text);
    }

    public static void printToConsole(String text) {
        printToConsole(text, true);
    }

}