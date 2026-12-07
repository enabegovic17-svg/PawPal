import org.bson.Document;

class Dog {
    String name;
    int age;
    String breed;
    String color;
    String gender;
    String size;
    Boolean vaccinated;
    Boolean microchipped;
    String status;

    // Constructor to initialize a dog with name, age, and breed
    public Dog(String name, int age, String breed, String color, String gender, String size, Boolean vaccinated, Boolean microchipped, String status) {
        this.name = name;
        this.age = age;
        this.breed = breed;
        this.color = color;
        this.gender = gender;
        this.size = size;
        this.vaccinated = vaccinated;
        this.microchipped = microchipped;
        this.status = status;
    }

    // Method to print the dog's details
    public void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
        System.out.println("Breed: " + breed);
        System.out.println("Color: " + color);
        System.out.println("Gender: " + gender);
        System.out.println("Size: " + size);
        System.out.println("Vaccinated: " + vaccinated);
        System.out.println("Microchipped: " + microchipped);
        System.out.println("Status: " + status); }

    //todocument pretvara objekat u mongodb dokument kako bi ga spremili u bazu
    public Document toDocument() {
        return new Document("name", name)
                .append("age", age)
                .append("breed", breed)
                .append("color", color)
                .append("gender", gender)
                .append("size", size)
                .append("vaccinated", vaccinated)
                .append("microchipped", microchipped)
                .append("status", status);
    }
}
