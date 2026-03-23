package ui;


import service.StudentService;

import javax.swing.*;
import java.awt.*;

    /**
     * Main GUI window
     */
    public class MainFrame extends JFrame {

        private final StudentService service;

        // Input fields
        private JTextField idField;
        private JTextField nameField;
        private JTextField ageField;
        private JTextField courseField;
        private JTextField marksField;

        // Button
        private JButton addButton;

        public MainFrame(StudentService service) {
            this.service = service;

            setTitle("Student Management System");
            setSize(400, 300);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new GridLayout(6, 2)); // rows, cols

            initComponents();

            setVisible(true);
        }

        private void initComponents() {

            // Labels + Fields
            add(new JLabel("ID:"));
            idField = new JTextField();
            add(idField);

            add(new JLabel("Name:"));
            nameField = new JTextField();
            add(nameField);

            add(new JLabel("Age:"));
            ageField = new JTextField();
            add(ageField);

            add(new JLabel("Course:"));
            courseField = new JTextField();
            add(courseField);

            add(new JLabel("Marks:"));
            marksField = new JTextField();
            add(marksField);

            // Button
            addButton = new JButton("Add Student");
            add(addButton);
            addButton.setBackground(Color.BLUE);
            addButton.setForeground(Color.WHITE);

            // Empty space
            add(new JLabel(""));

            // Button action
            addButton.addActionListener(e -> addStudent());
        }

        /**
         * This method runs when button is clicked
         */
        private void addStudent() {
            try {
                String id = idField.getText();
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String course = courseField.getText();
                double marks = Double.parseDouble(marksField.getText());

                String result = service.addStudent(id, name, age, course, marks);

                JOptionPane.showMessageDialog(this, result);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid number input!");
            }
        }
    }

