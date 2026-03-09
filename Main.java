import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Document document = new Document();
        CommandManager manager = new CommandManager();

        while(true) {

            System.out.println("\nCurrent Text: " + document.getText());
            System.out.println("1. Add Word");
            System.out.println("2. Delete All");
            System.out.println("3. Update Text");
            System.out.println("4. Undo");
            System.out.println("5. Redo");
            System.out.println("6. Exit");

            int choice = input.nextInt();
            input.nextLine();

            switch(choice) {

                case 1:
                    System.out.print("Enter word: ");
                    String word = input.nextLine();
                    manager.executeCommand(new AddCommand(document, word));
                    break;

                case 2:
                    manager.executeCommand(new DeleteCommand(document));
                    break;

                case 3:
                    System.out.print("Enter new text: ");
                    String newText = input.nextLine();
                    manager.executeCommand(new UpdateCommand(document, newText));
                    break;

                case 4:
                    manager.undo();
                    break;

                case 5:
                    manager.redo();
                    break;

                case 6:
                    return;
            }
        }
    }
}