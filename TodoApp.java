package TODO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class TodoApp extends JFrame {
    private DefaultListModel<Task> listModel;
    private JList<Task> taskList;
    private JTextField inputField;
    private List<Task> tasks;

    public TodoApp() {
        setTitle("To-Do List App");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        tasks = new ArrayList<>(TaskManager.loadTasks());
        listModel = new DefaultListModel<>();
        for (Task t : tasks) listModel.addElement(t);

        inputField = new JTextField();
        JButton addBtn = new JButton("Add Task");
        JButton delBtn = new JButton("Delete Task");

        // top panel
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(inputField, BorderLayout.CENTER);
        topPanel.add(addBtn, BorderLayout.EAST);

        // center list
        taskList = new JList<>(listModel);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(taskList);

        // bottom panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(delBtn);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Add task
        addBtn.addActionListener(e -> addTask());
        inputField.addActionListener(e -> addTask());

        // Delete task
        delBtn.addActionListener(e -> deleteTask());

        // Save tasks on close
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                TaskManager.saveTasks(tasks);
            }
        });

        setVisible(true);
    }

    private void addTask() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please type a task first!");
            return;
        }
        Task task = new Task(text);
        tasks.add(task);
        listModel.addElement(task);
        inputField.setText("");
    }

    private void deleteTask() {
        int index = taskList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a task to delete.");
            return;
        }
        tasks.remove(index);
        listModel.remove(index);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TodoApp::new);
    }
}
