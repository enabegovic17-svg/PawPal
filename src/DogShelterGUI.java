import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import org.bson.Document;
import java.io.FileWriter;
import java.io.IOException;
import org.bson.types.ObjectId;
import java.time.LocalDateTime;

public class DogShelterGUI {
    public static void logActivity(String activity) {
        try {
            FileWriter writer = new FileWriter("activity_log.txt", true);
            writer.write(LocalDateTime.now() + " - " + activity + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing activity log.");
        }
    }
    public static void main(String[] args) {
//glavni prozor
        JFrame frame = new JFrame("PawPal");

        frame.setSize(1000, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        JLabel title = new JLabel("PawPal - Dog Shelter Management System");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setHorizontalAlignment(SwingConstants.CENTER);

//panel sa poljima sa unos podataka
        frame.add(title, BorderLayout.NORTH);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 2, 10, 10));
        panel.setPreferredSize(new Dimension(300, 350));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField breed = new JTextField();
        JTextField color = new JTextField();

        JComboBox<String> gender = new JComboBox<>(new String[]{"Male", "Female"});
        JComboBox<String> size = new JComboBox<>(new String[]{"Small", "Medium", "Large"});

        JCheckBox vaccinated = new JCheckBox();
        JCheckBox microchipped = new JCheckBox();

        JComboBox<String> status = new JComboBox<>(new String[]{"Available", "Adopted", "Under treatment"});
        panel.add(new JLabel("Name:"));
        panel.add(name);

        panel.add(new JLabel("Age:"));
        panel.add(age);

        panel.add(new JLabel("Breed:"));
        panel.add(breed);

        panel.add(new JLabel("Color:"));
        panel.add(color);

        panel.add(new JLabel("Gender:"));
        panel.add(gender);

        panel.add(new JLabel("Size:"));
        panel.add(size);

        panel.add(new JLabel("Vaccinated:"));
        panel.add(vaccinated);

        panel.add(new JLabel("Microchipped:"));
        panel.add(microchipped);

        panel.add(new JLabel("Status:"));
        panel.add(status);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(panel, BorderLayout.NORTH);
        frame.add(leftPanel, BorderLayout.WEST);

        JButton addButton = new JButton("Add dog");
        JButton editButton = new JButton("Edit dog");
        JButton deleteButton = new JButton("Delete dog");
        JButton adoptButton = new JButton("Adopt dog");
        JButton exportButton = new JButton("Export to TXT");
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(adoptButton);
        buttonPanel.add(exportButton);

        leftPanel.add(buttonPanel, BorderLayout.CENTER);

        String[] columns = {"Name", "Age", "Breed", "Color", "Gender",
                "Size", "Vaccinated", "Microchipped", "Status", "ID"};
// za prikaz pasa
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.removeColumn(table.getColumnModel().getColumn(9));

        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);
        Runnable refreshTable = () -> {
            model.setRowCount(0);
        for (Document dog : DatabaseConnection.dogs.find()) {
            model.addRow(new Object[]{
                    dog.getString("name"),
                    dog.getInteger("age"),
                    dog.getString("breed"),
                    dog.getString("color"),
                    dog.getString("gender"),
                    dog.getString("size"),
                    dog.getBoolean("vaccinated"),
                    dog.getBoolean("microchipped"),
                    dog.getString("status"),
                    dog.getObjectId("_id")
            });
        }
     };

        refreshTable.run();

        addButton.addActionListener(e -> {

            Dog dog = new Dog(
                    name.getText(),
                    Integer.parseInt(age.getText()),
                    breed.getText(),
                    color.getText(),
                    gender.getSelectedItem().toString(),
                    size.getSelectedItem().toString(),
                    vaccinated.isSelected(),
                    microchipped.isSelected(),
                    status.getSelectedItem().toString()
            );

            DatabaseConnection.dogs.insertOne(dog.toDocument());
            logActivity("Dog added: " + name.getText());
            refreshTable.run();

            JOptionPane.showMessageDialog(frame, "Dog added successfully!");
        });

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {
                name.setText(model.getValueAt(row, 0).toString());
                age.setText(model.getValueAt(row, 1).toString());
                breed.setText(model.getValueAt(row, 2).toString());
                color.setText(model.getValueAt(row, 3).toString());

                gender.setSelectedItem(model.getValueAt(row, 4));
                size.setSelectedItem(model.getValueAt(row, 5));

                vaccinated.setSelected((Boolean) model.getValueAt(row, 6));
                microchipped.setSelected((Boolean) model.getValueAt(row, 7));

                status.setSelectedItem(model.getValueAt(row, 8));
            }
        });

        editButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {

                ObjectId id = (ObjectId) model.getValueAt(row, 9);

                Dog dog = new Dog(
                        name.getText(),
                        Integer.parseInt(age.getText()),
                        breed.getText(),
                        color.getText(),
                        gender.getSelectedItem().toString(),
                        size.getSelectedItem().toString(),
                        vaccinated.isSelected(),
                        microchipped.isSelected(),
                        status.getSelectedItem().toString()
                );

                DatabaseConnection.dogs.updateOne(
                        new Document("_id", id),
                        new Document("$set", dog.toDocument())
                );

                logActivity("Dog updated: " + name.getText());

                refreshTable.run();

                JOptionPane.showMessageDialog(frame, "Dog updated successfully!");

            } else {
                JOptionPane.showMessageDialog(frame, "Select a dog first!");
            }
        });

        deleteButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {
                int answer = JOptionPane.showConfirmDialog(
                        frame,
                        "Are you sure you want to delete this dog?",
                        "Confirm deletion",
                        JOptionPane.YES_NO_OPTION
                );

                if (answer != JOptionPane.YES_OPTION) {
                    return;
                }
                ObjectId id = (ObjectId) model.getValueAt(row, 9);
                DatabaseConnection.dogs.deleteOne(
                        new Document("_id", id)
                );

                logActivity("Dog deleted: " + model.getValueAt(row, 0));

                refreshTable.run();

                JOptionPane.showMessageDialog(frame, "Dog deleted successfully!");

            } else {
                JOptionPane.showMessageDialog(frame, "Select a dog first!");
            }
        });

        adoptButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {
                int answer = JOptionPane.showConfirmDialog(
                        frame,
                        "Are you sure you want to adopt this dog?",
                        "Confirm adoption",
                        JOptionPane.YES_NO_OPTION
                );

                if (answer != JOptionPane.YES_OPTION) {
                    return;
                }
           ObjectId id = (ObjectId) model.getValueAt(row, 9);

           DatabaseConnection.dogs.updateOne(
                        new Document("_id", id),
                        new Document("$set", new Document("status", "Adopted"))
           );

                logActivity("Dog adopted: " + model.getValueAt(row, 0));

                refreshTable.run();

                JOptionPane.showMessageDialog(frame, "Dog adopted successfully!");

            } else {
                JOptionPane.showMessageDialog(frame, "Select a dog first!");
            }
        });
        exportButton.addActionListener(e -> {
//izvoz podataka u tekstualnu dadtoeku-pomocu filerwriter upise podatke
            //countdocuments racuna statistiku prema statusu i velicini
            try {
                FileWriter writer = new FileWriter("dogs.txt");
                writer.write("Total dogs: " + DatabaseConnection.dogs.countDocuments() + "\n");

                writer.write("Available: " + DatabaseConnection.dogs.countDocuments(new Document("status", "Available")) + "\n");

                writer.write("Adopted: " + DatabaseConnection.dogs.countDocuments(new Document("status", "Adopted")) + "\n");

                writer.write("Under treatment: " + DatabaseConnection.dogs.countDocuments(new Document("status", "Under treatment")) + "\n");

                writer.write("\nBy size:\n");

                writer.write("Small: " + DatabaseConnection.dogs.countDocuments(new Document("size", "Small")) + "\n");

                writer.write("Medium: " + DatabaseConnection.dogs.countDocuments(new Document("size", "Medium")) + "\n");

                writer.write("Large: " + DatabaseConnection.dogs.countDocuments(new Document("size", "Large")) + "\n\n");

                for (Document dog : DatabaseConnection.dogs.find()) {

                    writer.write("Name: " + dog.getString("name") + "\n");
                    writer.write("Age: " + dog.getInteger("age") + "\n");
                    writer.write("Breed: " + dog.getString("breed") + "\n");
                    writer.write("Color: " + dog.getString("color") + "\n");
                    writer.write("Gender: " + dog.getString("gender") + "\n");
                    writer.write("Size: " + dog.getString("size") + "\n");
                    writer.write("Vaccinated: " + dog.getBoolean("vaccinated") + "\n");
                    writer.write("Microchipped: " + dog.getBoolean("microchipped") + "\n");
                    writer.write("Status: " + dog.getString("status") + "\n");
                    writer.write("--------------------\n");
                }

                writer.close();

                JOptionPane.showMessageDialog(frame, "Export successful!");

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Export failed!");
            }
        });

        frame.setVisible(true);

    }
}
