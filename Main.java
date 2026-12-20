import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Task 1: создаем шкафчики
        int n = readPositiveInt(scanner, "");
        LockerRoom room = new LockerRoom(n);

        String[] sizesInput = scanner.nextLine().trim().split("\\s+");
        for (int i = 0; i < n; i++) {
            if (i >= sizesInput.length) {
                System.out.println("Error: not enough locker sizes provided");
                break;
            }
            try {
                int size = Integer.parseInt(sizesInput[i]);
                String err = room.addLocker(size);
                if (err != null) {
                    System.out.println(err);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid locker size '" + sizesInput[i] + "'");
            }
        }

        System.out.println(room.getStatus());

        // Tasks 2-3: цикл команд
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] words = line.split("\\s+");
            String command = words[0].toLowerCase();

            if (command.equals("exit")) {
                break;
            } else if (command.equals("put")) {
                if (words.length < 3) {
                    System.out.println("Error: usage is put <name> <bagSize>");
                    continue;
                }
                String name = words[1];
                try {
                    int bagSize = Integer.parseInt(words[2]);
                    Student student = new Student(name, bagSize);
                    System.out.println(room.put(student));
                } catch (NumberFormatException e) {
                    System.out.println("Error: bag size must be an integer");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else if (command.equals("take")) {
                if (words.length < 2) {
                    System.out.println("Error: usage is take <name>");
                    continue;
                }
                System.out.println(room.take(words[1]));
            } else if (command.equals("where")) {
                if (words.length < 2) {
                    System.out.println("Error: usage is where <name>");
                    continue;
                }
                System.out.println(room.where(words[1]));
            } else if (command.equals("status")) {
                System.out.println(room.getStatus());
            } else if (command.equals("report")) {
                System.out.println(room.getReport());
            } else {
                System.out.println("Error: unknown command '" + command + "'");
            }
        }

        scanner.close();
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (scanner.hasNextLine()) {
            if (!prompt.isEmpty()) {
                System.out.print(prompt);
            }
            String line = scanner.nextLine().trim();
            try {
                int val = Integer.parseInt(line);
                if (val > 0) {
                    return val;
                }
                System.out.println("Error: number must be positive");
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a valid integer");
            }
        }
        return 1;
    }
}