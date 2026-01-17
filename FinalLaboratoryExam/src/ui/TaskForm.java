package ui;

import controller.TaskManager;
import model.Task;

import javax.swing.*;
import java.awt.*;

public class TaskForm extends JDialog {

    public TaskForm(MainWindow parent, TaskManager manager) {
        super(parent, "Add Task", true);
        setSize(400, 350);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(5, 2, 5, 5));

        JTextField txtId = new JTextField(
                String.valueOf(manager.generateTaskId())
        );
        txtId.setEditable(false);

        JTextField txtName = new JTextField();
        JTextArea txtDesc = new JTextArea();

        JComboBox<String> cbStatus = new JComboBox<>(
                new String[]{"NOT STARTED", "ONGOING", "DONE"}
        );

        JButton btnSave = new JButton("Save Task");

        btnSave.addActionListener(e -> {
            if (txtName.getText().isEmpty() || txtDesc.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required!");
                return;
            }

            Task task = new Task(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText(),
                    txtDesc.getText(),
                    cbStatus.getSelectedItem().toString()
            );

            manager.addTask(task);
            parent.refreshTable();
            dispose();
        });

        add(new JLabel("Task ID:"));
        add(txtId);
        add(new JLabel("Task Name:"));
        add(txtName);
        add(new JLabel("Task Description:"));
        add(new JScrollPane(txtDesc));
        add(new JLabel("Status:"));
        add(cbStatus);
        add(new JLabel());
        add(btnSave);
    }
}
