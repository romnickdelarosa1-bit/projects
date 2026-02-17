import java.util.*;

public class unggoyansobrangfinal {
    private static final String[] SUITS = {"C", "S", "H", "D"};
    private static final String[] RANKS = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
    private static final int DECK_SIZE = 52;

    private static String[] deck = new String[DECK_SIZE];
    private static String[][] playersHands;
    private static boolean[] isComputer;
    private static int numPlayers;
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        String logo = 
            "                                                           ░░░░░   ░▒░       ░▓▓▒░                                                                 \n" +
            "                                                    ░░▒▒▒░░▒███░   ▒░         ▒██▓     ▒██▓░                                                           \n" +
            "                                               ░▓███    ▒░  ▒███░ ░▒         ░▒▓██░   ░▓██▒   ░▒██▓▒░                                                  \n" +
            "                                           ▒▓░   ▓██░        ░███▒▒          ░░░██▓  ░▒▓██▒ ░███░   ░█▒                                                \n" +
            "                                     ░▓▒   ░░    ░███░ ▒▒     ░███▒    ▒▓▓▓▒ ░░ ▓██░▒░░▓██░░███░    ░██░  ░█▒░                                 \n" +
            "                                 ░ ░▒███  ░▒     ░▓██▒  ░░     ▒██▓          ▒░ ▒██▓▒ ░███░███▒     ▓██▒  ░███                                 \n" +
            "                               ░▒▒   ▒██▓░█▒░     ▒██▓░    ▒   ░██▓          ▒  ░██▒  ▒██▓░███░    ░███░ ░▒███    ▒▒░                                 \n" +
            "                                  ▓   ▓███████░    ███░   ░▓░ ░▒▓▓▒░░            ▒▒  ░▓██▒ ▒█▓░    ▓██▓ ░▒ ░██▒   ▒░  ░░                               \n" +
            "                        ░▒███▓░░  ░▒░ ░███░░▓███▓▒░▓██▒░░░                                  ░▓░   ▓██▒ ░▒  ░███  ▓░  ░███░                             \n" +
            "                          ▓███████▒░▓   ███   ░██░                                             ░▒▒░   ░▒   ░███░▓   ░███░                              \n" +
            "                    ░░░░   ▒▒░▒▓██████░ ░██▓░                                                        ░▓░    ▒██▓░ ░▓██▓   ░░▒▓░                        \n" +
            "                 ░▒░░▓███▓░ ░░    ░▒███░░░                                                                  ▒██░ ░██████▒░░░                           \n" +
            "                ▒▒    ░▓███▒ ░▒                                                                             ░▓░░▒███░▒██░       ░█▒                    \n" +
            "               ░█▓      ░███▒ ░▒░                                                                              ░▓█▓░ ▒██░     ░▓███▒░                  \n" +
            "            ░  ░███░      ▓█▓  ▒░                                                                                 ░  ▒██░   ░▓███▒  ░▒░                \n" +
            "          ░██▒  ▒███▒      █▓                                   ░▒▒▓▓▓▓▓▓▓▓▓▓▒▒░░                                  ░▓██░  ▒███▓░    ▒▓░               \n" +
            "          ▒████▒ ░████▒   ░▒                               ░▒███████▓▒▒░░░░▒▓▓██████▓░                                 ░▒▒███▓░ ░█▒  ░  ▒▒            \n" +
            "           ▒▒▓███▓░░▓▓██▓▒░                             ░▓███▓░                   ░▒▓███▒░                               ▒██░   ░░     ░██▓░          \n" +
            "            ░▒░▒████░                                 ▒███░░                          ░▓██▓░                               ▒░         ░███▒░          \n" +
            "    ░███▒░░  ░▒  ▒███░                              ▒██▓░                                ▒██▓░                               ▒▒▓▒    ░███░            \n" +
            "   ░▒▓███████▓▓▓   ▒░                         ▒▓██▓██▓░                                    ▒██▓▓██▓░                                ░███▒░░░░░▒▒▒░      \n" +
            "       ▒░ ░▓████▓░                          ░██▓░▒██▒      ░░░░░░                ░░░░░      ░███░░██▒                           ░░▓████▒               \n" +
            "        ░▒▒░   ░▒░                         ░▓█▒ ░██▒    ░▓███████████▓▓▒▒▒▒▓▓███████████▒░   ░██▒ ░██▒                           ░██▓░                 \n" +
            "           ░▓░                             ▒█▓  ▓█▓    ███░░     ░░░░▒▓███▓▓▒░░░░     ░▓██▒   ░██░ ▒██                            ░▒                   \n" +
            "             ▒░                            ██░ ░██░  ░▓█▓                               ░██░   ▓█▒ ░██▒                                                \n" +
            "                                           ██░ ▒██   ▒██░                                ▒██   ░██  ██▒                                                \n" +
            "                                           ██░ ▒█▓  ░▓█▒                                 ░██░  ░██  ▓█▓                                                \n" +
            "                                           ██░ ▓█▓  ░▓█░                                 ░▓█░  ░██  ▓█▓                                                \n" +
            "                                           ██░ ▒█▓   ▓█▒                                 ░██░  ░██  ██▒                                                \n" +
            "                                           ██░ ▒██   ▒██░     ░███▓           ▒███▒      ▒██   ░██ ░██▒                                                \n" +
            "                                           ▒█▓ ░██░  ░██▒     ▓████▒         ░█████░     ██░   ▒█▒ ▒██░                                                \n" +
            "                                           ░██░ ██▒   ▒█▓░    ░▓██▒           ░▓█▓░     ▒█▓░   ██░░▓█▒                                                 \n" +
            "                                            ░█████▓░   ██▒                             ░██▒   ▒██▓██▒                                                  \n" +
            "                                              ░▓███▒   ▒█▓                             ▒██░  ░████▒                                                    \n" +
            "                                   ░░            ░██░  ▒█▓         ▓▓▓░    ▒▓▓░        ▒██░  ▓█▓                                                       \n" +
            "                                  ░▒▓░            ▒██░▓██░         ▒███░  ▓██▓░         ▓██░░██                                                        \n" +
            "                                  ▒▓▓▓░            ▓███▓                                 ░████░           ░█▒                                          \n" +
            "                                ░▓▓▓▓▓▓▒            ██▒                                   ▒██▒           ▒████                                 \n" +
            "                               ░▓▓▓▓▓▓▓▓▓░          ▓█▒    ░███▓░░             ░░▒███▒    ░██░         ░███████▒░                                      \n" +
            "                             ░▓▓▓▓▓▓▓▓▓▓▓▓▒         ░██░     ░▒▓█████▓▓▓▓▓▓▓██████▒░░     ▓█▓        ░▓██████████░                                 \n" +
            "                            ▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓░        ▒██░            ░▒▓▓▓▒▒░            ▒██       ░▓██████████████░                                 \n" +
            "                         ░▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓░       ▒██▓░                            ▒██▓░      ▒█████████████████▓                                 \n" +
            "                         ▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓░        ▒███▒                       ░████░       ▓███████████████████▓░                                \n" +
            "                           ▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓░            ░▓████▓▒▒░░░░    ░░░▒▒▒████▓▒         ▒█████████████████████▒                                \n" +
            "                            ░▒▓▓▓▓▓▓▓▓▓▓▓▓▓░            ▒█░   ░░▒███████████████▓▒░░           ░▓██████████████████████                                \n" +
            "                              ░▓▓▓▓▓▓▓▓▓▓▒            ░█████░               ░░         ░░       ▓█████████████████████▓                                \n" +
            "                               ░▒▓▓▓▓▓▓▓░           ░████████▓░          ░▓▓▓▓▓▓▒░  ▒▓▓▓▓▓▓▒    ░▓███████████████████▓░                                \n" +
            "                                 ░▓▓▓▓▒░          ░█████████████        ▒▓▓▓▓▓▓▓▓▓░▓▓▓▓▓▓▓▓▓▓░    ░▓████▓░▓█▓░░█████░                                 \n" +
            "                                  ░▓▓▓░         ░▓███████████████▓░    ░▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓░           ▒███▓                                 \n" +
            "                                   ░▒          ░███████████████████     ▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓░         ░███████▒                                       \n" +
            "                                              ░▓███████████████████▓     ▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓░                                                          \n" +
            "                                              ░▓████████████████████      ▒▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓░                                                           \n" +
            "                                               ▓███████████████████▒       ░▓▓▓▓▓▓▓▓▓▓▓▓▓▒                                                             \n" +
            "                                               ░▓█████████████████▒          ▒▓▓▓▓▓▓▓▓▓▓░                                                              \n" +
            "                                                  ░▒▒░ ░███░░░▒░░             ░▓▓▓▓▓▓▓▒                                                                \n" +
            "                                                       ▓███▓                    ▒▓▓▓▓░                                                                 \n" +
            "                                                      ▒█████░                   ░▒▓▓░                                                                 \n" +
            "                                                                                 ░▓░                                                                 \n";
        
        // Additional text
        String additionalText = 
                "                           ██████╗ ██████╗ ███████╗███████╗███████╗    ███████╗███╗   ██╗████████╗███████╗██████╗ \n" +
                "                           ██╔══██╗██╔══██╗██╔════╝██╔════╝██╔════╝    ██╔════╝████╗  ██║╚══██╔══╝██╔════╝██╔══██╗\n" +
                "                           ██████╔╝██████╔╝█████╗  ███████╗███████╗    █████╗  ██╔██╗ ██║   ██║   █████╗  ██████╔╝\n" +
                "                           ██╔═══╝ ██╔══██╗██╔══╝  ╚════██║╚════██║    ██╔══╝  ██║╚██╗██║   ██║   ██╔══╝  ██╔══██╗\n" +
                "                           ██║     ██║  ██║███████╗███████║███████║    ███████╗██║ ╚████║   ██║   ███████╗██║  ██║\n" +
                "                           ╚═╝     ╚═╝  ╚═╝╚══════╝╚══════╝╚══════╝    ╚══════╝╚═╝  ╚═══╝   ╚═╝   ╚══════╝╚═╝  ╚═╝\n";
        // Welcome message
        System.out.println(logo);
        System.out.println(additionalText);
        
        while (true) {
            System.out.println("Press 'Enter' to continue...");
            scan.nextLine();  // Wait for the user to press Enter
            System.out.flush();
            String optionArt = 
" ██╗       ██████╗ ██╗      █████╗ ██╗   ██╗███████╗██████╗     ██╗   ██╗███████╗       ██████╗ ██╗      █████╗ ██╗   ██╗███████╗██████╗                          \n" +
"███║       ██╔══██╗██║     ██╔══██╗╚██╗ ██╔╝██╔════╝██╔══██╗    ██║   ██║██╔════╝       ██╔══██╗██║     ██╔══██╗╚██╗ ██╔╝██╔════╝██╔══██╗                         \n" +
"╚██║       ██████╔╝██║     ███████║ ╚████╔╝ █████╗  ██████╔╝    ██║   ██║███████╗       ██████╔╝██║     ███████║ ╚████╔╝ █████╗  ██████╔╝                         \n" +
" ██║       ██╔═══╝ ██║     ██╔══██║  ╚██╔╝  ██╔══╝  ██╔══██╗    ╚██╗ ██╔╝╚════██║       ██╔═══╝ ██║     ██╔══██║  ╚██╔╝  ██╔══╝  ██╔══██╗                         \n" +
" ██║██╗    ██║     ███████╗██║  ██║   ██║   ███████╗██║  ██║     ╚████╔╝ ███████║██╗    ██║     ███████╗██║  ██║   ██║   ███████╗██║  ██║                         \n" +
" ╚═╝╚═╝    ╚═╝     ╚══════╝╚═╝  ╚═╝   ╚═╝   ╚══════╝╚═╝  ╚═╝      ╚═══╝  ╚══════╝╚═╝    ╚═╝     ╚══════╝╚═╝  ╚═╝   ╚═╝   ╚══════╝╚═╝  ╚═╝                         \n" +
"                                                                                                                                                                  \n" +
"██████╗        ██████╗ ██╗      █████╗ ██╗   ██╗███████╗██████╗     ██╗   ██╗███████╗        ██████╗ ██████╗ ███╗   ███╗██████╗ ██╗   ██╗████████╗███████╗██████╗ \n" +
"╚════██╗       ██╔══██╗██║     ██╔══██╗╚██╗ ██╔╝██╔════╝██╔══██╗    ██║   ██║██╔════╝       ██╔════╝██╔═══██╗████╗ ████║██╔══██╗██║   ██║╚══██╔══╝██╔════╝██╔══██╗\n" +
" █████╔╝       ██████╔╝██║     ███████║ ╚████╔╝ █████╗  ██████╔╝    ██║   ██║███████╗       ██║     ██║   ██║██╔████╔██║██████╔╝██║   ██║   ██║   █████╗  ██████╔╝\n" +
"██╔═══╝        ██╔═══╝ ██║     ██╔══██║  ╚██╔╝  ██╔══╝  ██╔══██╗    ╚██╗ ██╔╝╚════██║       ██║     ██║   ██║██║╚██╔╝██║██╔═══╝ ██║   ██║   ██║   ██╔══╝  ██╔══██╗\n" +
"███████╗██╗    ██║     ███████╗██║  ██║   ██║   ███████╗██║  ██║     ╚████╔╝ ███████║██╗    ╚██████╗╚██████╔╝██║ ╚═╝ ██║██║     ╚██████╔╝   ██║   ███████╗██║  ██║\n" +
"╚══════╝╚═╝    ╚═╝     ╚══════╝╚═╝  ╚═╝   ╚═╝   ╚══════╝╚═╝  ╚═╝      ╚═══╝  ╚══════╝╚═╝     ╚═════╝ ╚═════╝ ╚═╝     ╚═╝╚═╝      ╚═════╝    ╚═╝   ╚══════╝╚═╝  ╚═╝\n" +
"                                                                                                                                                                  \n" +
"██████╗        ██╗   ██╗██╗███████╗██╗    ██╗    ██████╗ ██╗   ██╗██╗     ███████╗███████╗                                                                        \n" +
"╚════██╗       ██║   ██║██║██╔════╝██║    ██║    ██╔══██╗██║   ██║██║     ██╔════╝██╔════╝                                                                        \n" +
" █████╔╝       ██║   ██║██║█████╗  ██║ █╗ ██║    ██████╔╝██║   ██║██║     █████╗  ███████╗                                                                        \n" +
" ╚═══██╗       ╚██╗ ██╔╝██║██╔══╝  ██║███╗██║    ██╔══██╗██║   ██║██║     ██╔══╝  ╚════██║                                                                        \n" +
"██████╔╝██╗     ╚████╔╝ ██║███████╗╚███╔███╔╝    ██║  ██║╚██████╔╝███████╗███████╗███████║                                                                        \n" +
"╚═════╝ ╚═╝      ╚═══╝  ╚═╝╚══════╝ ╚══╝╚══╝     ╚═╝  ╚═╝ ╚═════╝ ╚══════╝╚══════╝╚══════╝                                                                        \n" +
"                                                                                                                                                                  \n" +
"██╗  ██╗       ███████╗██╗  ██╗██╗████████╗                                                                                                                       \n" +
"██║  ██║       ██╔════╝╚██╗██╔╝██║╚══██╔══╝                                                                                                                       \n" +
"███████║       █████╗   ╚███╔╝ ██║   ██║                                                                                                                          \n" +
"╚════██║       ██╔══╝   ██╔██╗ ██║   ██║                                                                                                                          \n" +
"     ██║██╗    ███████╗██╔╝ ██╗██║   ██║                                                                                                                          \n" +
"     ╚═╝╚═╝    ╚══════╝╚═╝  ╚═╝╚═╝   ╚═╝                                                                                                                          \n";

Scanner scanner = new Scanner(System.in);
             System.out.println(optionArt);
           /*  System.out.println("Welcome to the Monkey-Monkey Card Game!");
            System.out.println("=========================================");
            System.out.println("1. Player vs. Player");
            System.out.println("2. Player vs. Computer");
            System.out.println("3. View Rules");
            System.out.println("4. Exit");*/

            //System.out.print("Choose an option (1-4): ");
            
        
            
            int innerchoice = scanner.nextInt();
            scanner.nextLine();  // Consume the newline

            while (true) {
               // showMainMenu();
                System.out.print("Enter your choice: ");
                String innerChoice = scanner.nextLine().trim();

                switch (innerChoice) {
                    case "1":
                        setupPlayers(scanner);
                        startGame(scanner);
                        break;
                    case "2":
                        setupPlayers(scanner);
                        startGame(scanner);
                        break;
                    case "3":
                        showRules();
                        break;
                    case "4":
                        System.out.println("\nThanks for playing! Goodbye.");
                        return;
                    default:
                        System.out.println("\nInvalid choice. Please enter 1, 2, 3, or 4.");
                        break;
                }
            }
            
        }
    }

    /*private static void showMainMenu() {
        System.out.println("\n================================");
        System.out.println("   WELCOME TO MONKEY MONKEY GAME");
        System.out.println("================================");
        System.out.println("1. Player vs. Player");
        System.out.println("2. Player vs. Computer");
        System.out.println("3. View Rules");
        System.out.println("4. Exit");
    }*/

    private static void showRules() {
        System.out.println("\n================================");
        System.out.println("            GAME RULES          ");
        System.out.println("================================");
        System.out.println("1. The game is played with a standard 52-card deck.");
        System.out.println("2. Players take turns drawing cards from each other's hands.");
        System.out.println("3. If a player forms a pair, the pair is removed from their hand.");
        System.out.println("4. The game continues until one player has no cards left.");
        System.out.println("5. The player with no cards left is the winner.");
        System.out.println("================================\n");
    }

    private static void setupPlayers(Scanner scanner) {
        System.out.print("\nEnter the number of players (1-4): ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter a number between 1 and 4.");
            scanner.next();
        }
        numPlayers = scanner.nextInt();
        scanner.nextLine();
    
        playersHands = new String[numPlayers][DECK_SIZE / numPlayers];
        isComputer = new boolean[numPlayers];
    
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Is Player " + (i + 1) + " a computer? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            while (!response.equals("y") && !response.equals("n")) {
                System.out.print("Invalid input. Is Player " + (i + 1) + " a computer? (y/n): ");
                response = scanner.nextLine().trim().toLowerCase();
            }
            isComputer[i] = response.equals("y");
        }
    }

    private static void startGame(Scanner scanner) {
        initializeDeck();
        shuffleDeck();
        dealCards();
        determineStartingPlayer(scanner);
        playGame(scanner);
    }

    private static void initializeDeck() {
        int index = 0;
        for (String suit : SUITS) {
            for (String rank : RANKS) {
                deck[index++] = rank + " " + suit;
            }
        }
        System.out.println("\nDeck initialized.");
    }

    private static void shuffleDeck() {
        List<String> deckList = Arrays.asList(deck);
        Collections.shuffle(deckList);
        deckList.toArray(deck);
        System.out.println("Deck shuffled.");
    }

    private static void dealCards() {
        int numCards = DECK_SIZE / numPlayers;
        int deckIndex = 0;
        for (int i = 0; i < numCards; i++) {
            for (int j = 0; j < numPlayers; j++) {
                playersHands[j][i] = deck[deckIndex++];
            }
        }
        System.out.println("Cards dealt.");
    }

    private static void determineStartingPlayer(Scanner scanner) {
        if (numPlayers == 2) {
            Random rand = new Random();
            System.out.print("\nHeads or Tails? (h/t): ");
            String choice = scanner.nextLine().trim().toLowerCase();
            while (!choice.equals("h") && !choice.equals("t")) {
                System.out.print("Invalid input. Heads or Tails? (h/t): ");
                choice = scanner.nextLine().trim().toLowerCase();
            }
    
            boolean heads = rand.nextBoolean();
            System.out.println("Coin toss result: " + (heads ? "Heads" : "Tails"));
    
            int startingPlayer = (choice.equals("h") == heads) ? 0 : 1;
            System.out.println("\nPlayer " + (startingPlayer + 1) + " starts first!");
        } else {
            System.out.println("\nNo coin toss needed for " + numPlayers + " players.");
        }
    }
    private static void playGame(Scanner scanner) {
        Random rand = new Random();
        int currentPlayer = rand.nextInt(numPlayers);

        while (!gameOver()) {
            takeTurn(scanner, currentPlayer);
            currentPlayer = (currentPlayer + 1) % numPlayers;
        }

        System.out.println("\nPLAYER " + (findWinner() + 1) + " WINS!");
    }

    private static void takeTurn(Scanner scanner, int playerIndex) {
        System.out.println("\nPlayer " + (playerIndex + 1) + "'s Turn!");
        
        // Show only the current player's hand
        displayHand(playersHands[playerIndex]);
    
        // Show hidden hands for other players
        for (int i = 0; i < numPlayers; i++) {
            if (i != playerIndex) {
                System.out.println("\nPlayer " + (i + 1) + "'s Hand:");
                displayHiddenHand(getHandSize(playersHands[i]));
            }
        }
    
        int targetPlayer;
        do {
            System.out.print("Pick a player to draw from (1-" + numPlayers + "): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number!");
                scanner.next();
            }
            targetPlayer = scanner.nextInt() - 1;
        } while (targetPlayer == playerIndex || targetPlayer < 0 || targetPlayer >= numPlayers || isHandEmpty(playersHands[targetPlayer]));
    
        int choice;
        do {
            choice = isComputer[playerIndex] 
                ? new Random().nextInt(getHandSize(playersHands[targetPlayer])) 
                : getUserChoice(scanner, getHandSize(playersHands[targetPlayer]));
        } while (playersHands[targetPlayer][choice] == null); // Ensure the card is not null
    
        String chosenCard = removeCard(playersHands[targetPlayer], choice);
    
        if (chosenCard != null) {
            System.out.println("Picked:");
            displayCard(chosenCard);
            checkAndPair(playersHands[playerIndex], chosenCard);
        } else {
            System.out.println("Error: Chosen card is null.");
        }
    }

    private static int getUserChoice(Scanner scanner, int size) {
        int choice;
        do {
            System.out.print("Pick a card (1-" + size + "): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number!");
                scanner.next();
            }
            choice = scanner.nextInt() - 1;
        } while (choice < 0 || choice >= size);
        return choice;
    }

    private static boolean gameOver() {
        for (String[] handArray : playersHands) {
            List<String> hand = Arrays.asList(handArray);
            if (hand.isEmpty()) return true;
        }
        return false;
    }

    private static int findWinner() {
        for (int i = 0; i < playersHands.length; i++) {
            if (isHandEmpty(playersHands[i])) return i;
        }
        return -1;
    }

    private static void checkAndPair(String[] hand, String chosenCard) {
        String rank = chosenCard.split(" ")[0];
        boolean pairFound = false;
    
        for (int i = 0; i < hand.length; i++) {
            if (hand[i] != null && hand[i].startsWith(rank)) {
                System.out.println("Pair found! Removing:");
                displayCard(hand[i]);
                displayCard(chosenCard);
                hand[i] = null;
                pairFound = true;
                break;
            }
        }
    
        if (!pairFound) {
            for (int i = 0; i < hand.length; i++) {
                if (hand[i] == null) {
                    hand[i] = chosenCard;
                    break;
                }
            }
        }
    }

    private static boolean isHandEmpty(String[] hand) {
        for (String card : hand) {
            if (card != null) return false;
        }
        return true;
    }

    private static int getHandSize(String[] hand) {
        int size = 0;
        for (String card : hand) {
            if (card != null) size++;
        }
        return size;
    }

    private static String removeCard(String[] hand, int index) {
        if (index < 0 || index >= hand.length || hand[index] == null) {
            throw new IllegalArgumentException("Invalid card index or card is already null.");
        }
        String card = hand[index];
        hand[index] = null;
        return card;
    }

    private static void displayHand(String[] hand) {
        int handSize = 0;
        for (String card : hand) {
            if (card != null) handSize++;
        }
    
        if (handSize == 0) {
            System.out.println("(Empty Hand)");
            return;
        }
    
        int cardsPerRow = 9;
        int rows = (int) Math.ceil((double) handSize / cardsPerRow);
    
        for (int row = 0; row < rows; row++) {
            StringBuilder top = new StringBuilder();
            StringBuilder upperMiddle = new StringBuilder();
            StringBuilder middle = new StringBuilder();
            StringBuilder lowerMiddle = new StringBuilder();
            StringBuilder bottom = new StringBuilder();
    
            int cardsInRow = 0;
            for (int col = 0; col < cardsPerRow; col++) {
                int index = row * cardsPerRow + cardsInRow;
                if (index >= hand.length) break;
    
                while (index < hand.length && hand[index] == null) {
                    index++;
                }
    
                if (index >= hand.length) break;
    
                String[] parts = hand[index].split(" ");
                String rank = parts[0];
                String suit = parts[1];
    
                top.append("┌───────┐ ");
                upperMiddle.append(String.format("│ %-2s    │ ", rank));
                middle.append("│       │ ");
                lowerMiddle.append(String.format("│   %s   │ ", suit));
                bottom.append("└───────┘ ");
    
                cardsInRow++;
            }
    
            System.out.println(top.toString());
            System.out.println(upperMiddle.toString());
            System.out.println(middle.toString());
            System.out.println(lowerMiddle.toString());
            System.out.println(middle.toString());
            System.out.println(upperMiddle.toString());
            System.out.println(bottom.toString());
        }
    }
    
    private static void displayHiddenHand(int size) {
        int cardsPerRow = 9;
        int rows = (int) Math.ceil((double) size / cardsPerRow);
    
        for (int row = 0; row < rows; row++) {
            StringBuilder top = new StringBuilder();
            StringBuilder middle = new StringBuilder();
            StringBuilder bottom = new StringBuilder();
            StringBuilder indexRow = new StringBuilder();
    
            for (int col = 0; col < cardsPerRow; col++) {
                int index = row * cardsPerRow + col;
                if (index >= size) break;
    
                top.append("┌───────┐ ");
                middle.append("│░░░░░░░│ ");
                bottom.append("└───────┘ ");
                indexRow.append(String.format("   (%d)   ", index + 1));
            }
    
            System.out.println(top.toString());
            System.out.println(middle.toString());
            System.out.println(middle.toString());
            System.out.println(middle.toString());
            System.out.println(middle.toString());
            System.out.println(middle.toString());
            System.out.println(bottom.toString());
            System.out.println(indexRow.toString());
        }
    }

    private static void displayCard(String card) {
        String[] parts = card.split(" ");
        String rank = parts[0];
        String suit = parts[1];
    
        System.out.printf(
            "┌───────┐\n" +
            "│ %-2s    │\n" +
            "│       │\n" +
            "│   %s   │\n" +
            "│       │\n" +
            "│    %-2s │\n" +
            "└───────┘\n",
            rank, suit, rank
        );
    }
}