import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Topic");
            System.out.println("2. Display Topics");
            System.out.println("3. Mark as Revised");
            System.out.println("4. Delete Topic");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter topic title: ");
                String title = scanner.nextLine();
                TopicStore.addTopic(title);
                System.out.println("Added!");
            } else if (choice == 2) {
                printTopics();
            } else if (choice == 3) {
                printTopics();
                System.out.print("Enter ID to mark revised: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                TopicStore.markRevised(id, true);
                System.out.println("Marked revised!");
            } else if (choice == 4) {
                printTopics();
                System.out.print("Enter ID to delete: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                TopicStore.deleteTopic(id);
                System.out.println("Deleted!");
            } else if (choice == 5) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }

    static void printTopics() {
        ArrayList<Topic> list = TopicStore.loadAll();
        if (list.isEmpty()) {
            System.out.println("No topics available.");
            return;
        }
        for (Topic t : list) {
            String tag = t.isRevised ? "[DONE]" : "[PENDING]";
            System.out.println("ID " + t.id + " | " + tag + " " + t.title);
        }
    }
}