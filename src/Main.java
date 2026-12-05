import java.util.Scanner;
import org.bson.Document;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for user input


        // Main program loop
        while (true) {
            // Display menu options
            System.out.println("Dog Shelter Management System");
            System.out.println("1. Add a dog");
            System.out.println("2. List all dogs");
            System.out.println("3. Delete a dog");
            System.out.println("4. Update a dog");
            System.out.println("5. Adopt a dog");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            // Handle the user's choice
            if (choice == 1) {

                    System.out.print("Enter dog name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter dog age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline

                    System.out.print("Enter dog breed: ");
                    String breed = scanner.nextLine();

                    System.out.print("Enter dog color: ");
                    String color = scanner.nextLine();

                    System.out.print("Enter dog gender: ");
                    String gender = scanner.nextLine();

                    System.out.print("Enter dog size: ");
                    String size = scanner.nextLine();

                    System.out.print("Vaccinated: ");
                    boolean vaccinated = scanner.nextBoolean();

                    System.out.print("Microchipped: ");
                    boolean microchipped = scanner.nextBoolean();
                    scanner.nextLine();

                    System.out.print("Enter dog status: ");
                    String status = scanner.nextLine();

                    Dog dog = new Dog(name, age, breed, color, gender, size, vaccinated, microchipped, status);
                    DatabaseConnection.dogs.insertOne(dog.toDocument());

                    System.out.println("Dog added successfully!\n");

            } else if (choice == 2) {
            for (Document dog : DatabaseConnection.dogs.find()) {

                System.out.println("Name: " + dog.getString("name"));
                System.out.println("Age: " + dog.getInteger("age"));
                System.out.println("Breed: " + dog.getString("breed"));
                System.out.println("Color: " + dog.getString("color"));
                System.out.println("Gender: " + dog.getString("gender"));
                System.out.println("Size: " + dog.getString("size"));
                System.out.println("Vaccinated: " + dog.getBoolean("vaccinated"));
                System.out.println("Microchipped: " + dog.getBoolean("microchipped"));
                System.out.println("Status: " + dog.getString("status"));
                System.out.println();
                }
            } else if (choice == 3) {
                System.out.print("Enter dog name: ");
                String name = scanner.nextLine();

                DeleteResult result = DatabaseConnection.dogs.deleteOne(new Document("name", name));

                if (result.getDeletedCount() > 0) {
                    System.out.println("Dog deleted successfully!");
                } else {
                    System.out.println("Dog not found!");
                }
           } else if (choice == 4) {
                System.out.print("Enter current dog name: ");
                String oldName = scanner.nextLine();

                System.out.print("Enter new name: ");
                String name = scanner.nextLine();

                System.out.print("Enter age: ");
                int age = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter breed: ");
                String breed = scanner.nextLine();

                System.out.print("Enter color: ");
                String color = scanner.nextLine();

                System.out.print("Enter gender: ");
                String gender = scanner.nextLine();

                System.out.print("Enter size: ");
                String size = scanner.nextLine();

                System.out.print("Vaccinated: ");
                boolean vaccinated = scanner.nextBoolean();

                System.out.print("Microchipped: ");
                boolean microchipped = scanner.nextBoolean();
                scanner.nextLine();

                System.out.print("Enter status: ");
                String status = scanner.nextLine();

                Dog dog = new Dog(name, age, breed, color, gender, size, vaccinated, microchipped, status);

                UpdateResult result = DatabaseConnection.dogs.updateOne(
                        new Document("name", oldName),
                        new Document("$set", dog.toDocument())
                );

                if (result.getMatchedCount() > 0) {
                    System.out.println("Dog updated successfully!");
                } else {
                    System.out.println("Dog not found!");
                }
            } else if (choice == 5) {
                System.out.print("Enter dog name: ");
                String name = scanner.nextLine();

                UpdateResult result = DatabaseConnection.dogs.updateOne(
                        new Document("name", name),
                        new Document("$set", new Document("status", "Adopted"))
                );

                if (result.getMatchedCount() > 0) {
                    System.out.println("Dog adopted successfully!");
                } else {
                    System.out.println("Dog not found!");
                }

            } else if (choice == 6) {
                // Exit the program
                System.out.println("Exiting the system. Goodbye!");
                break;
            } else {
                // Handle invalid choices
                System.out.println("Invalid option. Please try again.\n");
            }
        }
    }
}
