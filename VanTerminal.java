import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class VanTerminal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<String> vanQueue = new ArrayDeque<>();
        List<String> departedHistory = new ArrayList<>(); // Initialize departed history
        int choice;
        int departedCounter = 0; // Counter to track the number of vans departed

        // Display the van start ASCII art
        displayVanStart();
        scanner.nextLine(); // Wait for user input to start

        while (true) {
            // Display the map interface
            displayMap(vanQueue);

            // Display menu
            System.out.println("\n=== VAN TERMINAL MENU ===");
            System.out.println("1. Add a van to the queue");
            System.out.println("2. Depart the first van");
            System.out.println("3. Joker van Alert!");
            System.out.println("4. Display van queue");
            System.out.println("5. Display departure history");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            try {
                choice = scanner.nextInt(); // Attempt to read user input
                scanner.nextLine(); // Consume newline

                // Generate the path for van movement
                int[] path = generatePath();

                switch (choice) {
                  case 1:
                    // Define the maximum queue capacity
                    int maxQueueCapacity = 11;

                    if (vanQueue.size() >= maxQueueCapacity) {
                        System.out.println("The queue has reached its maximum capacity of " + maxQueueCapacity + " vans. No more vans can be added.");
                    } else {
                        System.out.print("Enter van name to add: ");
                        String vanName = scanner.nextLine();

                      // Check if the name already exists in the queue or departed history
                     if (vanQueue.contains(vanName) || departedHistory.contains(vanName)) {
                        System.out.println("The van name \"" + vanName + "\" already exists. Please enter a unique name.");
                     } else {
                           vanQueue.offer(vanName);
                           System.out.println(vanName + " has been added to the queue.");
                        }
                        }
                        break;

                case 2:
                     if (!vanQueue.isEmpty()) {
        String departedVan = vanQueue.peek(); // Peek at the first van without removing it
        System.out.println(departedVan + " is departing...");
        moveVanToDestination(vanQueue, path); // Move the van along the path
        departedHistory.add(departedVan); // Add the van to the departed history
        departedCounter++; // Increment the departed counter

        // Check if the counter reaches 3 for joker logic
        if (departedCounter == 3 && !departedHistory.isEmpty()) {
            String firstDepartedVan = departedHistory.remove(0); // Remove the first departed van from history
            ((ArrayDeque<String>) vanQueue).addFirst(firstDepartedVan); // Add the first departed van to the front of the queue
            System.out.println(firstDepartedVan + " has automatically skipped the line!");
            System.out.println(" THERE'S A JOKER AT THE FRONT OF THE QUEUE");
            departedCounter = 0; // Reset the counter
        }
    } else if (!departedHistory.isEmpty()) {
        // If queue is empty but there are vans in departed history, return the first departed van to the END of the queue
        String returningVan = departedHistory.remove(0);
        vanQueue.offer(returningVan);
        System.out.println("No vans in the queue. " + returningVan + " has returned to the line.");
    } else {
        System.out.println("No vans in the queue.");
    }
    break;

                    case 3:
                        System.out.println("Joker Van Alert in every 3 Vans has been Departed!");
                        break;

                    case 4:
                        System.out.println("\n=== Current Queue ===");
                        if (vanQueue.isEmpty()) {
                            System.out.println("The queue is empty.");
                        } else {
                            System.out.printf("%-10s | %-20s\n", "Position", "Van Name");
                            System.out.println("-------------------------------");
                            int position = 1;
                            for (String van : vanQueue) {
                                System.out.printf("%-10d | %-20s\n", position++, van);
                            }
                        }
                        break;

                    case 5:
                        displayDepartedHistory(departedHistory); // Display the departed history
                        break;

                    case 6:
                        System.out.println("Exiting... Thank you!");
                        return;

                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
    }

    public static void displayDepartedHistory(List<String> departedHistory) {
        System.out.println("\n=== Departed History ===");
        if (departedHistory.isEmpty()) {
            System.out.println("No vans have departed yet.");
        } else {
            for (int i = 0; i < departedHistory.size(); i++) {
                System.out.println((i + 1) + ". " + departedHistory.get(i));
            }
        }
    }

    public static void displayVanStart() {
        String[] vanStartArt = vanstart.getVanStartArt(); // Call the method from vanstart
        for (String line : vanStartArt) {
            System.out.println(line);
        }
    }

   public static void displayMap(Queue<String> vanQueue) {
    String[] asciiArt = {
        "████████████████████████████████████████████████████████",
        "█                                                      █",
        "█                                                      █",
        "█       ╔═══════════════════▄══════════════════╗       █",
        "█       ║ » » » » » » » » » ¡ destination » » »║       █",
        "█       ║                                      ║       █",
        "█       ║                                      ║       █",
        "█       ║                                      ║       █",
        "█       ║                                      ║       █",
        "█       ║                                      ║       █",
        "█       ║                                      ║       █", 
        "█       ║                                      ║       █",
        "█       ║                                      ║       █",
        "█       ║ « « « « « « « « « ! terminal « « « « ║       █",
        "█       ╚═══════════════════▀══════════════════╝       █",
        "█                                                      █",
        "█                                                      █",
        "████████████████████████████████████████████████████████"
    };

    // Add van representations (■) dynamically based on the queue size
    if (!vanQueue.isEmpty()) {
        char[] vanLine = asciiArt[15].toCharArray(); // Line 15 corresponds to index 15
        char[] numberLine = asciiArt[16].toCharArray(); // Line 16 corresponds to index 16
        int startColumn = 31; // Starting column for the first van (index 31)
        int maxColumns = 60; // Limit to prevent overflow

        int currentColumn = startColumn;
        int position = 1; // Queue position
        for (String van : vanQueue) {
            if (currentColumn < maxColumns) {
                // Check if the van is the one that skipped the line
                boolean isSkippedVan = position == 1; // Assuming the skipped van is at the front of the queue

                // Add the van symbol (red if skipped, default otherwise)
                if (isSkippedVan) {
                    vanLine[currentColumn] = '■'; // Add the van symbol
                    System.out.print("\033[31m"); // Set color to red
                } else {
                    vanLine[currentColumn] = '■'; // Add the van symbol
                }

                // Add the queue number below the van symbol
                String vanNumber = String.valueOf(position);
                for (int i = 0; i < vanNumber.length() && currentColumn + i < maxColumns; i++) {
                    numberLine[currentColumn + i] = vanNumber.charAt(i);
                }

                // Reset color after skipped van
                if (isSkippedVan) {
                    System.out.print("\033[0m"); // Reset color to default
                }

                currentColumn += 2; // Move to the next position (2 spaces apart)
                position++;
            }
        }
        asciiArt[15] = new String(vanLine);
        asciiArt[16] = new String(numberLine);
    }

    // Print the updated ASCII art
    for (String line : asciiArt) {
        System.out.println(line);
    }
}

    public static void moveVanToDestination(Queue<String> vanQueue, int[] path) {
        if (vanQueue.isEmpty()) {
            System.out.println("No vans to move.");
            return;
        }

        String vanName = vanQueue.poll(); // Remove the first van from the queue
        System.out.println(vanName + " is departing...");

        for (int position : path) {
            // Clear the console for animation
            System.out.print("\033[H\033[2J");
            System.out.flush();

            // Update the map with the van's current position
            String[] asciiArt = {
                "   ████████████████████████████████████████████████████████",
                "   █                                                      █",
                "   █                                                      █",
                "   █       ╔═══════════════════▄══════════════════╗       █",
                "   █       ║ » » » » » » » » » ¡ destination » » »║       █",
                "   █       ║                                      ║       █",
                "   █       ║                                      ║       █",
                "   █       ║                                      ║       █",
                "   █       ║                                      ║       █",
                "   █       ║                                      ║       █",
                "   █       ║                                      ║       █", 
                "   █       ║                                      ║       █",
                "   █       ║                                      ║       █",
                "   █       ║ « « « « « « « « « ! terminal « « « « ║       █",
                "   █       ╚═══════════════════▀══════════════════╝       █",
                "   █                                                      █",
                "   █                                                      █",
                "   ████████████████████████████████████████████████████████"
            };

            // Convert the 1D position to row and column
            int row = position / asciiArt[0].length();
            int col = position % asciiArt[0].length();

            // Update the map with the van's position
            char[] lineWithVan = asciiArt[row].toCharArray();
            lineWithVan[col] = '■';
            asciiArt[row] = new String(lineWithVan);

            // Print the updated map
            for (String line : asciiArt) {
                System.out.println(line);
            }

            // Delay for animation
            try {
                Thread.sleep(50); // Adjust the delay as needed
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(vanName + " has arrived at its destination!");
    }

    public static int[] generatePath() {
        // Define the ASCII map for reference
        String[] asciiArt = {
            "████████████████████████████████████████████████████████",
            "█                                                      █",
            "█                                                      █",
            "█       ╔═══════════════════▄══════════════════╗       █",
            "█       ║ » » » » » » » » » ¡ destination » » »║       █",
            "█       ║                                      ║       █",
            "█       ║                                      ║       █",
            "█       ║                                      ║       █",
            "█       ║                                      ║       █",
            "█       ║                                      ║       █",
            "█       ║                                      ║       █", 
            "█       ║                                      ║       █",
            "█       ║                                      ║       █",
            "█       ║ « « « « « « « « « ! terminal « « « « ║       █",
            "█       ╚═══════════════════▀══════════════════╝       █",
            "█                                                      █",
            "█                                                      █",
            "████████████████████████████████████████████████████████"
        };

       java.util.List<Integer> pathList = new java.util.ArrayList<>();

    // 1. Move LEFT along row 15 from column 16 to column 3
    for (int col = 17; col >= 10; col--) {
        pathList.add(15 * 60 + col);
    }

    // 2. Move UP along column 0 from row 15 to row 5
    for (int row = 15; row >= 5; row--) {
        pathList.add(row * 60 + 0);
    }

    // 3. Move RIGHT along row 4 from column 0 to column 39 (destination)
    for (int col = 5; col <= 30; col++) {
        pathList.add(2 * 60 + col);
    }

    // Filter the path to ensure all positions are passable
    return pathList.stream()
        .mapToInt(i -> i)
        .toArray();
    }

    public static boolean isPassable(String[] asciiArt, int row, int col) {
        // Ensure the row and column are within bounds
        if (row < 0 || row >= asciiArt.length || col < 0 || col >= asciiArt[row].length()) {
            return false; // Out of bounds
        }

        // Check if the character at the position is passable
        char cell = asciiArt[row].charAt(col);
        return cell != '█'; // Passable if it's not a wall
    }
}