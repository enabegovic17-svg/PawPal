import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class DatabaseConnection {

    static MongoClient client = MongoClients.create("mongodb://localhost:27017");

    static MongoDatabase database = client.getDatabase("PawPal");

    static MongoCollection<Document> dogs = database.getCollection("dogs");
    static {
        if (dogs.countDocuments() == 0) {

            dogs.insertOne(new Dog("Rex", 3, "Mixed breed",
                    "Brown", "Male", "Medium",
                    true, true, "Available").toDocument());

            dogs.insertOne(new Dog("Luna", 2, "Labrador",
                    "Beige", "Female", "Large",
                    true, true, "Available").toDocument());

            dogs.insertOne(new Dog("Boris", 7, "Mixed breed",
                    "Black", "Male", "Medium",
                    true, true, "Available").toDocument());

            dogs.insertOne(new Dog("Zara", 1, "Husky",
                    "White", "Female", "Large",
                    true, false, "Available").toDocument());
        }
    }
}