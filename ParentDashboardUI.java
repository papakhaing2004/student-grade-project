package ParentDashboard;

import java.awt.*;
import javax.swing.*;

public class ParentDashboardUI extends JFrame {

    private JTextField nameField;
    private JTextField gradeField;
    private JPanel outputPanel;

    public ParentDashboardUI() {
        setTitle("Parent Dashboard - Student Performance");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Information"));
        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField(12);
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade Level:"));
        gradeField = new JTextField(4);
        inputPanel.add(gradeField);

        JButton fetchBtn = new JButton("Fetch Info");
        fetchBtn.addActionListener(e -> showStudentInfo());
        inputPanel.add(fetchBtn);

        outputPanel = new JPanel();
        outputPanel.setLayout(new GridLayout(5, 1, 10, 10));
        outputPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(outputPanel, BorderLayout.CENTER);
    }

    private void showStudentInfo() {
        outputPanel.removeAll();
        String name = nameField.getText().trim();
        int grade;
        try {
            grade = Integer.parseInt(gradeField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid grade level.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Student student = StudentDataset.findStudent(name, grade);
        if (student == null) {
            JOptionPane.showMessageDialog(this, "Student not found!", "Error", JOptionPane.ERROR_MESSAGE);
            outputPanel.revalidate();
            outputPanel.repaint();
            return;
        }

        // Info Panel
        JPanel infoPanel = new JPanel(new GridLayout(2, 2));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        infoPanel.add(new JLabel("Student Name:"));
        infoPanel.add(new JLabel(student.getName()));
        infoPanel.add(new JLabel("Grade Level:"));
        infoPanel.add(new JLabel(String.valueOf(student.getGrade())));

        // Assignments & Exam Panel
        JPanel detailsPanel = new JPanel(new GridLayout(2, 3));
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Assignments & Exam Scores"));
        detailsPanel.add(new JLabel("Assignment 1:"));
        detailsPanel.add(new JLabel(String.valueOf(student.getAssignment1())));
        detailsPanel.add(new JLabel("Assignment 2:"));
        detailsPanel.add(new JLabel(String.valueOf(student.getAssignment2())));
        detailsPanel.add(new JLabel("Quiz:"));
        detailsPanel.add(new JLabel(String.valueOf(student.getQuizScore())));
        detailsPanel.add(new JLabel("Midterm:"));
        detailsPanel.add(new JLabel(String.valueOf(student.getMidtermScore())));

        // Grades Panel
        JPanel gradePanel = new JPanel(new GridLayout(1, 1));
        gradePanel.setBorder(BorderFactory.createTitledBorder("Latest Grades"));
        JLabel gradeLabel = new JLabel("Final Grade: " + student.getFinalGrade() + "%");
        gradeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gradePanel.add(gradeLabel);

        // Attendance Panel
        JPanel attendancePanel = new JPanel(new GridLayout(1, 1));
        attendancePanel.setBorder(BorderFactory.createTitledBorder("Attendance"));
        JLabel attendLabel = new JLabel("Attendance: " + student.getAttendancePercent() + "%");
        attendLabel.setFont(new Font("Arial", Font.BOLD, 16));
        attendancePanel.add(attendLabel);

        // Prediction (to be computed or shown if available)
        JPanel predictionPanel = new JPanel(new GridLayout(1, 1));
        predictionPanel.setBorder(BorderFactory.createTitledBorder("Performance Prediction"));

        double predictedScore = predictFinalGrade(student); // use ML model result here!
        JLabel predLabel = new JLabel("Predicted Final Score: " + String.format("%.2f", predictedScore) + "%");
        predLabel.setFont(new Font("Arial", Font.BOLD, 20));
        predLabel.setHorizontalAlignment(SwingConstants.CENTER);
        if (predictedScore >= 80) {
            predLabel.setForeground(new Color(0, 153, 0));
        } else if (predictedScore >= 60) {
            predLabel.setForeground(new Color(255, 153, 0));
        } else {
            predLabel.setForeground(Color.RED);
        }
        predictionPanel.add(predLabel);

        outputPanel.add(infoPanel);
        outputPanel.add(detailsPanel);
        outputPanel.add(gradePanel);
        outputPanel.add(attendancePanel);
        outputPanel.add(predictionPanel);

        outputPanel.revalidate();
        outputPanel.repaint();
    }

    // Dummy predictor: Should be replaced by real model results
    private double predictFinalGrade(Student student) {
        // You should integrate with your Python/ML model. Here, simple averaging:
        double prediction = 0.15 * student.getAttendancePercent()
                          + 0.2 * student.getAssignment1()
                          + 0.2 * student.getAssignment2()
                          + 0.15 * student.getQuizScore()
                          + 0.3 * student.getMidtermScore();
        return Math.max(0, Math.min(100, prediction));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ParentDashboard().setVisible(true);
        });
    }
}