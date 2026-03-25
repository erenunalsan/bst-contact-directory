import java.util.Scanner;

public class App{
    public static void main(String[] args){
        PersonDirectory directory = new PersonDirectory();
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("\nEnter a command (ADD, SEARCH, DELETE, SHOW, EXIT):");
            String command = scanner.next().toUpperCase();

            switch (command){
                case "ADD":
                    System.out.print("Name: ");
                    String name = scanner.next();
                    System.out.print("Phone Number: ");
                    String phoneNumber = scanner.next();
                    directory.addPerson(name, phoneNumber);
                    System.out.println("Person added");
                    break;

                case "SEARCH":
                    System.out.print("Search name: ");
                    name = scanner.next();
                    String result = directory.searchPerson(name);
                    if (result != null){
                        System.out.println("Phone number: " + result);
                    } else{
                        System.out.println("Person not found");
                    }
                    break;

                case "DELETE":
                    System.out.print("Delete name: ");
                    name = scanner.next();
                    directory.deletePerson(name);
                    System.out.println("Perrson deleted.");
                    break;

                case "SHOW":
                    System.out.println("All persons:");
                    directory.displayPersons();
                    break;

                case "EXIT":
                    System.out.println("quiting");
                    scanner.close();
                    return;

                default:
                    System.out.println("İnvalid command");
            }
        }
    }
}
