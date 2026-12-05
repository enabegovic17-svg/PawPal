import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class DatabaseConnection {

    static MongoClient client = MongoClients.create("mongodb://localhost:27017");

    static MongoDatabase database = client.getDatabase("PawPal");

    static MongoCollection<Document> dogs = database.getCollection("dogs");
}