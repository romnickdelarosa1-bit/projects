import java.util.*;

public class cnscmap {
    static final int WIDTH = 107;
    static final int HEIGHT = 32;
    static char[] map1D;
    static int[] locations1D;
    static int playerIndex;

    static String[] locationNames = { "CBPA", "STUD PARK", "COENG", "CAS", "CCMS", "HM BLDG", "S.A.C", "ADMIN", "CC" };
    static int[] locationsFlat = { 10, 41, 15, 69, 20, 22, 26, 50, 27, 68, 26, 17, 10, 20, 19, 85, 4, 20 };

    
    public static void main(String[] args) {
        convertMapTo1D();
        locations1D = locationsFlat.clone();
        
        // Place player at a random empty space
        Random random = new Random();
        do {
            playerIndex = random.nextInt(WIDTH * HEIGHT);
        } while (map1D[playerIndex] != ' ');

        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMap();
            displayCurrentLocation();

            System.out.println("\nMenu:");
            System.out.println("1. Move (W A S D)");
            System.out.println("2. Choose Destination");
            System.out.println("3. Quit");
            System.out.print("Enter choice: ");

            char option = scanner.next().charAt(0);

            if (option == '3') break;
            else if (option == '2') chooseDestination();
            else movePlayer(Character.toUpperCase(option));
        }

        System.out.println("Simulation Over!");
    }

    public static void convertMapTo1D() {
        String[] rawMap = {
            "███████████████████████████████████████████████████████████████████████████████████████████████████████████",
            "█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒│▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█",
            "█▒██████████████████    │▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█",
            "█▒██████████████████    │▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█",
            "█▒████████████████CC    │▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█",
            "█▒██████████████████    │▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒█",
            "█▒██████████████████┐   │▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒███████▒▒▒█",
            "█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒│   │██████████████████████████████ ██████████████ ███████████████████████▒▒███████▒▒▒█",
            "█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒│   │██████████████████████████████ ██████████████ ███████████████████████▒▒███████▒▒▒█",
            "█▒▒▒▒▒██████████████┘   └─────┘        CBPA      └───── ──────────────────┘   └────────┘   └─────┘   └────┘",
            "█▒▒▒▒▒█████████S.A.C                                                                                      o",
            "█▒▒▒▒▒██████████████  ─────────┐   ┌──────────────────────────┐               ┌─────┐           ┌─────────┐",
            "█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒│   │▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒│                     └─┐   ┌─────┘▒▒▒▒▒▒▒▒▒█",
            "█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒████████│   │████████████████████  █████████████████████████   │   │▒▒▒▒▒▒▒▒▒████  █",
            "█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒████████│   │████████████████████  █████████████████████████   │   │▒▒▒▒▒▒▒▒▒████  █",
            "█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒████████│   │██████▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒ ████                            │▒▒▒▒▒▒▒▒▒████  █",
            "█▒▒▒▒▒▒▒▒████████████████ ▒▒▒▒ │   │██████▒▒▒▒▒▒▒▒▒█████▒ ████     STUD     ███ █████ │   │▒▒▒▒▒▒▒▒▒████  █",
            "█▒▒▒▒▒▒▒▒████████████████▄▄▄▄▄▄▄▄ ▄▄██████▒▒▒▒▒▒▒▒▒█████▒ ████      PARK    ███ █████ │   │▒▒▒▒▒▒███████  █",
            "█▒▒▒▒▒▒▒▒█████       ░░░ ──────┘             ▒▒▒▒▒▒█████▒ ████  ██     ██   ███ █████─┘   └───── ███████  █",
            "█▒█████▒▒█████       ░░░           │ ██████  ▒▒▒▒▒▒█████▒ ████     ███      ███ ADMIN            ███████  █",
            "█▒█████▒▒█████ COENG               │ ██████  ▒▒▒▒▒▒█████  ████  ██     ██   ███ █████─┐   ┌───── ███████  █",
            "█▒█████▒▒█████       ░░░           └─██████               ████              ▀▀▀ █████ │   │▒▒▒▒▒▒███████  █",
            "█▒█████▒▒█████       ░░░             ██████  ▒▒▒▒▒▒▒▒▒▒▒▒ ████                            │▒▒▒▒▒▒▒▒▒████  █",
            "█▒█████▒▒████████████████┐         ┌─██████▒▒██████████████████████████████████████   │   │▒▒▒▒▒████████  █",
            "█▒▒▒▒▒▒▒│████████████████│           ██████▒▒██████████████████████████████████████   │   │▒▒▒▒▒████████  █",
            "█▒▒▒▒▒▒▒└────────────────┘         └─────────┘   CAS   └──────────┘         └─────────┘   └────────────── └",
            "█▒▒▒▒▒▒▒▒                                                                                                 o",
            "█───────────┐ HM BLDG ┌──── ───┐   ┌── ──────┐   CAS   ┌────── ───┐   CCMS  ┌──────────────────────────── ┌",
            "█▒▒▒▒▒▒████████████████████▒▒█████████▒███████████████████████▒█████████████████▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒ █",
            "█▒▒▒▒▒▒████████████████████▒▒█████████▒███████████████████████▒█████████████████▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒ █",
            "█▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒ █",
            "███████████████████████████████████████████████████████████████████████████████████████████████████████████"
        };

        map1D = new char[WIDTH * HEIGHT];
        Arrays.fill(map1D, ' '); // Default to empty spaces

        for (int row = 0; row < rawMap.length; row++) {
            for (int col = 0; col < Math.min(WIDTH, rawMap[row].length()); col++) { 
                map1D[row * WIDTH + col] = rawMap[row].charAt(col);
            }
        }
    }

    public static void printMap() {
        System.out.print("\033[H\033[2J");
        System.out.flush();

        char[] tempMap = map1D.clone();
        tempMap[playerIndex] = '╬';

        for (int i = 0; i < tempMap.length; i++) {
            System.out.print(tempMap[i]);
            if ((i + 1) % WIDTH == 0) System.out.println();
        }
        
    }

    public static void displayCurrentLocation() {
        int playerX = playerIndex / WIDTH;
        int playerY = playerIndex % WIDTH;
        System.out.println("Current Location: (" + playerX + ", " + playerY + ")");
        
        if (playerX == 10 && playerY == 20) { // Example: Entering "S.A.C"
            System.out.print("Do you want to enter S.A.C and play a card game? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered S.A.C.");
            
            } else {
                System.out.println("You have not entered S.A.C.");
            }
        }

        if (playerX == 10 && playerY == 41) {
            System.out.print("Do you want to enter CBPA bldg? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered CBPA bldg.");
                System.out.print("Do you want to know more about CBPA? (yes/no): ");
                String response2 = scanner.next();
                if (response2.equalsIgnoreCase("yes")) {
                    System.out.println("College of Business and Public Administration (CBPA)\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Accountancy: Prepares students for careers in accounting, auditing, and financial management, emphasizing accuracy and ethical practices.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Entrepreneurship: Equips students with the skills to start and manage their own businesses, focusing on innovation, risk management, and business planning.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Hospitality Management: Focuses on the hospitality industry, including hotel and restaurant management, tourism, and event planning.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Office Administration: Prepares students for administrative roles in various organizations, emphasizing office management, communication, and organizational skills.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Public Administration: Centers on the management of public sector organizations, public policy, and governance, preparing students for careers in government and non-profit organizations.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Business Administration, with majors in:\r\n" + //
                                                "\r\n" + //
                                                "Business Economics: Studies economic theories and their application in business decision-making and strategy.\r\n" + //
                                                "\r\n" + //
                                                "Financial Management: Focuses on financial planning, analysis, and control within organizations.\r\n" + //
                                                "\r\n" + //
                                                "Human Resource Management: Deals with recruitment, training, and management of an organization's workforce.\r\n" + //
                                                "\r\n" + //
                                                "Marketing Management: Covers strategies for promoting and selling products or services, including market research and consumer behavior.");
                }
            }else {
                System.out.println("You have not entered CBPA bldg.");
            }
        } else if (playerX == 15 && playerY == 69) {
            System.out.print("Do you want to enter STUD PARK? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered STUD PARK.");
                System.out.print("Do you want to know more about STUD PARK? (yes/no): ");
                String response2 = scanner.next();
                if (response2.equalsIgnoreCase("yes")) {
                    System.out.println("Student Park\r\n" + //"\r\n" + //
                                                "Student Park is a recreational area for students to relax, socialize, and engage in various activities. It features:\r\n" + //
                                                "\r\n" + //
                                                "Outdoor Seating: Benches and tables are available for students to sit, study, or enjoy their meals.\r\n" + //
                                                "\r\n" + //
                                                "Green Spaces: Lawns and gardens provide a peaceful environment for students to unwind and appreciate nature.\r\n" + //
                                                "\r\n" + //
                                                "Sports Facilities: Basketball courts, volleyball courts, and other sports amenities are available for students to exercise and play.\r\n" + //
                                                "\r\n" + //
                                                "Food Stalls: Food stalls offer a variety of snacks and refreshments for students to enjoy during their break times.\r\n" + //
                                                "\r\n" + //
                                                "Events Area: An open space is designated for hosting events, performances, and gatherings, creating a vibrant campus atmosphere.");
                }
            }else {
                System.out.println("You have not entered STUD PARK.");
            }
        } else if (playerX == 20 && playerY == 22) {
            System.out.print("Do you want to enter COENG bldg? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered COENG bldg.");
                System.out.print("Do you want to know more about COENG? (yes/no): ");
                String response2 = scanner.next();
                if (response2.equalsIgnoreCase("yes")) {
                    System.out.println("College of Engineering (COENG)\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Civil Engineering: Involves the planning, design, and construction of infrastructure projects such as roads, bridges, and buildings, emphasizing structural integrity and sustainability.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Mechanical Engineering: Deals with the design, analysis, and manufacturing of mechanical systems, preparing students for roles in industries like automotive, aerospace, and energy.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Electrical Engineering: Covers the study of electrical systems, including power generation, transmission, and distribution, as well as electronics and control systems.");
                                                
                }
            }else {
                System.out.println("You have not entered COENG bldg.");
            }
        } else if (playerX == 26 && playerY == 50) {
            System.out.print("Do you want to enter CAS bldg? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered CAS bldg.");
                System.out.print("Do you want to know more about CAS? (yes/no): ");
                String response2 = scanner.next();
                if (response2.equalsIgnoreCase("yes")) {
                    System.out.println("College of Arts and Sciences (CAS)\r\n" + //
                                                "\r\n" + //"Bachelor of Arts in Communication: Focuses on the study of human communication, including media, journalism, public relations, and interpersonal communication.\r\n" + //
                                                "\r\n" + //
                                                
                                                "Bachelor of Science in Biology: Studies living organisms and their interactions, covering areas such as genetics, ecology, and physiology.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Mathematics: Involves the study of numbers, quantities, and shapes, with applications in various fields such as finance, engineering, and computer science.");
                }
            }
        } else if (playerX == 27 && playerY == 68) {
            System.out.print("Do you want to enter CCMS bldg? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered CCMS bldg.");
                System.out.print("Do you want to know more about CCMS? (yes/no): ");
                String response2 = scanner.next();
                if (response2.equalsIgnoreCase("yes")) {
                    System.out.println("College of Computer Studies (CCMS)\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Computer Science: Focuses on the study of algorithms, programming languages, and software development, preparing students for careers in software engineering, data science, and cybersecurity.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Information Technology: Covers the use of technology to store, retrieve, and transmit information, with a focus on network administration, database management, and web development.\r\n" + //
                                                "\r\n" + //
                                                "Bachelor of Science in Information Systems: Combines business and technology concepts to manage information systems within organizations, emphasizing systems analysis, project management, and enterprise architecture.");
                }
            }
        } else if (playerX == 26 && playerY == 17) {
            System.out.print("Do you want to enter HM BLDG? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered HM BLDG.");
                System.out.print("Do you want to know more about HM BLDG? (yes/no): ");
                String response2 = scanner.next();
                if (response2.equalsIgnoreCase("yes")) {
                    System.out.println("HM BLDG\r\n" + //
                                                "\r\n" + //
                                                "The HM Building houses the College of Hospitality Management (HM) and features various facilities for students to gain hands-on experience in the hospitality industry.\r\n" + //
                                                "\r\n" + //
                                                "Facilities include:\r\n" + //
                                                "\r\n" + //
                                                "Training Kitchens: Equipped with cooking stations and appliances for culinary arts students to practice cooking techniques and food preparation.");
                }
            }
        } else if (playerX == 10 && playerY == 20) {System.out.print("Do you want to enter S.A.C? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered S.A.C.");
                System.out.print("Do you want to know more about S.A.C? (yes/no): ");
                String response2 = scanner.next();
                if (response2.equalsIgnoreCase("yes")) {
                    System.out.println("Student Activity Center (S.A.C)\r\n" + //
                                                "\r\n" + //
                                                "The Student Activity Center (S.A.C) is a hub for student organizations, events, and recreational activities on campus. It offers various amenities and spaces for students to engage in extracurricular activities and socialize with their peers.\r\n" + //
                                                "\r\n" + //
                                                "Facilities include:\r\n" + //
                                                "\r\n" + //
                                                "Meeting Rooms: Spaces for student organizations to hold meetings, workshops, and events.\r\n" + //
                                                "\r\n" + //
                                                "Game Room: Area with gaming consoles, board games, and recreational activities for students to relax and have fun.\r\n" + //
                                                "\r\n" + //
                                                "Lounge Areas: Comfortable seating areas for students to study, socialize, or unwind between classes.\r\n" + //
                                                "\r\n" + //
                                                "Cafeteria: Dining facility offering a variety of food options for students to enjoy during their break times.");
                }
            }
        } else if (playerX == 19 && playerY == 85) {
            System.out.print("Do you want to enter ADMIN bldg? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered ADMIN bldg.");
                System.out.print("Do you want to know more about ADMIN? (yes/no): ");
                String response2 = scanner.next();
                if (response2.equalsIgnoreCase("yes")) {
                    System.out.println("Administration Building (ADMIN)\r\n" + //
                                                "\r\n" + //
                                                "The Administration Building houses the university's administrative offices and provides services to students, faculty, and staff. It serves as the central hub for campus operations and support functions.");
                }
            }
        } else if (playerX == 4 && playerY == 20) {
            System.out.print("Do you want to enter CC bldg? (yes/no): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.next();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println("You have entered CC bldg.");
                System.out.print("Do you want to know more about CC? (yes/no): ");
                String response2 = scanner.next();
                if (response2.equalsIgnoreCase("yes")) {
                    System.out.println("Cafeteria (CC)\r\n" + //
                                                "\r\n" + //
                                                "The Cafeteria (CC) is a dining facility that offers a variety of food options for students, faculty, and staff. It serves as a central gathering place for the university community to enjoy meals, socialize, and relax.");
                }
            }
        }
    }

    public static void chooseDestination() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nSelect a destination:");
        for (int i = 0; i < locationNames.length; i++) {
            System.out.println((i + 1) + ". " + locationNames[i]);
        }

        int choice = scanner.nextInt();
        int destX = locations1D[(choice - 1) * 2];
        int destY = locations1D[(choice - 1) * 2 + 1];
        int destIndex = destX * WIDTH + destY;

        int distance = Math.abs(destX - (playerIndex / WIDTH)) + Math.abs(destY - (playerIndex % WIDTH));
        System.out.println("Distance: " + distance + " meters");
        System.out.printf("Estimated Travel Time: %.2f minutes%n", distance / 6.0);
        System.out.print("Do you want to start moving? (yes/no): ");
        String response = scanner.next();

        if (response.equalsIgnoreCase("yes")) {
            moveToDestination(destIndex);
        } else {
            System.out.println("Navigation cancelled.");
        }
    }

    public static List<Integer> findPath(int start, int goal) {
        Queue<Integer> queue = new LinkedList<>();
        Map<Integer, Integer> cameFrom = new HashMap<>();
        queue.add(start);
        cameFrom.put(start, null);
    
        int[] directions = {-WIDTH, WIDTH, -1, 1}; // Up, Down, Left, Right
    
        while (!queue.isEmpty()) {
            int current = queue.poll();
            if (current == goal) break;
    
            for (int dir : directions) {
                int next = current + dir;
    
                // Check if within bounds, is a space, and hasn't been visited
                if (next >= 0 && next < map1D.length && map1D[next] == ' ' && !cameFrom.containsKey(next)) {
                    queue.add(next);
                    cameFrom.put(next, current);
                }
            }
        }
    
        // Reconstruct path if goal was reached
        if (!cameFrom.containsKey(goal)) return null; // No path found
    
        List<Integer> path = new ArrayList<>();
        for (Integer step = goal; step != null; step = cameFrom.get(step)) {
            path.add(step);
        }
        Collections.reverse(path);
        return path;
    }
    
    public static void moveToDestination(int destIndex) {
        List<Integer> path = findPath(playerIndex, destIndex);
        if (path == null) {
            System.out.println("No valid path found!");
            return;
        }
    
        for (int index : path) {
            playerIndex = index;
            printMap();
            try {
                Thread.sleep(100); // Delay for animation effect
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    
        System.out.println("You have arrived at your destination!");
    }

    public static void movePlayer(char direction) {
        int newIndex = playerIndex;
        switch (direction) {
            case 'W': newIndex -= WIDTH; break;  // Move up
            case 'S': newIndex += WIDTH; break;  // Move down
            case 'A': newIndex -= 1; break;      // Move left
            case 'D': newIndex += 1; break;      // Move right
        }

        if (newIndex >= 0 && newIndex < map1D.length && map1D[newIndex] == ' ') {
            playerIndex = newIndex;
        }
    }
}