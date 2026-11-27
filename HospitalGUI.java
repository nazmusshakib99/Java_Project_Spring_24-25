import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class HospitalGUI extends JFrame {
    private JTextField nameField, ageField, idField, infoField;
    private JTextArea outputArea;
    private JComboBox<String> roleBox;
    private ArrayList<Person> people = new ArrayList<>();

    public HospitalGUI() {
        setTitle("Hospital Management System");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2));

        roleBox = new JComboBox<>(new String[]{"Patient", "Doctor"});
        add(new JLabel("Role:")); add(roleBox);

        add(new JLabel("Name:")); nameField = new JTextField(); add(nameField);
        add(new JLabel("Age:")); ageField = new JTextField(); add(ageField);
        add(new JLabel("ID:")); idField = new JTextField(); add(idField);
        add(new JLabel("Condition/Specialty:")); infoField = new JTextField(); add(infoField);

        JButton addBtn = new JButton("Add");
        outputArea = new JTextArea(); outputArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(outputArea);

        add(addBtn); add(new JLabel(""));
        add(new JLabel("Details:")); add(scroll);

        addBtn.addActionListener(e -> {
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String id = idField.getText();
            String info = infoField.getText();
            String role = (String) roleBox.getSelectedItem();

            if (role.equals("Patient")) {
                Patient p = new Patient(name, age, id, info);
                people.add(p);
                outputArea.append(p.getDetails() + "\n");
            } else {
                Doctor d = new Doctor(name, age, id, info);
                people.add(d);
                outputArea.append(d.getDetails() + "\n");
            }

            nameField.setText(""); ageField.setText("");
            idField.setText(""); infoField.setText("");
        });
    }
}