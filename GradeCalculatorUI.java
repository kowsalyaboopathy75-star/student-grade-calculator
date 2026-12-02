import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class GradeCalculatorUI extends JFrame {
    private static final Color NAVY = new Color(17, 35, 67);
    private static final Color BLUE = new Color(45, 99, 190);
    private static final Color TEXT = new Color(36, 49, 69);
    private static final Color MUTED = new Color(112, 126, 148);
    private static final Color BACKGROUND = new Color(242, 246, 251);
    private static final Color GREEN = new Color(31, 145, 94);
    private static final Color RED = new Color(205, 64, 75);

    private final JTextField nameField = new JTextField();
    private final JTextField registerField = new JTextField();
    private final JTextField departmentField = new JTextField();
    private final JTextField semesterField = new JTextField();
    private final JTextField[] markFields = new JTextField[GradeCalculator.SUBJECT_COUNT];
    private final JLabel totalValue = new JLabel("-- / 500");
    private final JLabel averageValue = new JLabel("--");
    private final JLabel percentageValue = new JLabel("--%");
    private final JLabel gradeValue = new JLabel("--");
    private final JLabel statusValue = new JLabel("Enter marks to see your result");

    public GradeCalculatorUI() {
        super("Student Grade Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(760, 700));
        setSize(1020, 800);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(25, 34, 24, 34));

        JLabel title = new JLabel("STUDENT GRADE CALCULATOR");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 25));

        JLabel subtitle = new JLabel("Enter student details and subject marks to calculate the final result.");
        subtitle.setForeground(new Color(195, 210, 232));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(title);
        text.add(Box.createVerticalStrut(8));
        text.add(subtitle);
        header.add(text, BorderLayout.CENTER);
        return header;
    }

    private JScrollPane createMainContent() {
        JPanel content = new JPanel();
        content.setBackground(BACKGROUND);
        content.setBorder(new EmptyBorder(22, 28, 24, 28));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JPanel formRow = new JPanel(new GridLayout(1, 2, 18, 0));
        formRow.setOpaque(false);
        formRow.add(createStudentCard());
        formRow.add(createMarksCard());
        formRow.setAlignmentX(LEFT_ALIGNMENT);
        content.add(formRow);
        content.add(Box.createVerticalStrut(18));

        JPanel resultsCard = createResultsCard();
        resultsCard.setAlignmentX(LEFT_ALIGNMENT);
        content.add(resultsCard);
        content.add(Box.createVerticalStrut(16));

        JPanel buttons = createButtons();
        buttons.setAlignmentX(LEFT_ALIGNMENT);
        content.add(buttons);

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getViewport().setBackground(BACKGROUND);
        return scrollPane;
    }

    private JPanel createStudentCard() {
        JPanel card = createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.add(sectionTitle("STUDENT INFORMATION"));
        card.add(Box.createVerticalStrut(18));

        JPanel fields = new JPanel(new GridLayout(2, 2, 12, 14));
        fields.setOpaque(false);
        fields.add(createLabeledField("Student name *", nameField));
        fields.add(createLabeledField("Register number *", registerField));
        fields.add(createLabeledField("Department", departmentField));
        fields.add(createLabeledField("Semester", semesterField));
        card.add(fields);
        return card;
    }

    private JPanel createMarksCard() {
        JPanel card = createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.add(sectionTitle("SUBJECT MARKS"));
        card.add(Box.createVerticalStrut(8));

        String[] subjects = {
            "Subject 1", "Subject 2", "Subject 3", "Subject 4", "Subject 5"
        };
        for (int i = 0; i < subjects.length; i++) {
            JPanel row = new JPanel(new BorderLayout(12, 0));
            row.setOpaque(false);
            JLabel subjectLabel = new JLabel(subjects[i]);
            subjectLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
            subjectLabel.setForeground(TEXT);
            JTextField field = new JTextField();
            styleInput(field);
            markFields[i] = field;
            row.add(subjectLabel, BorderLayout.WEST);
            row.add(field, BorderLayout.CENTER);
            row.add(label(" / 100"), BorderLayout.EAST);
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            card.add(row);
            if (i < subjects.length - 1) {
                card.add(Box.createVerticalStrut(7));
            }
        }
        return card;
    }

    private JPanel createResultsCard() {
        JPanel card = createCard();
        card.setLayout(new BorderLayout(0, 16));
        card.add(sectionTitle("CALCULATION RESULTS"), BorderLayout.NORTH);

        JPanel metrics = new JPanel(new GridLayout(1, 5, 10, 0));
        metrics.setOpaque(false);
        metrics.setBorder(new EmptyBorder(2, 0, 0, 0));
        metrics.add(createMetric("TOTAL MARKS", totalValue));
        metrics.add(createMetric("AVERAGE", averageValue));
        metrics.add(createMetric("PERCENTAGE", percentageValue));
        metrics.add(createMetric("FINAL GRADE", gradeValue));

        JPanel statusPanel = new JPanel();
        statusPanel.setOpaque(false);
        statusPanel.setLayout(new BoxLayout(statusPanel, BoxLayout.Y_AXIS));
        JLabel statusCaption = label("RESULT");
        statusCaption.setFont(new Font("SansSerif", Font.BOLD, 10));
        statusCaption.setForeground(MUTED);
        statusValue.setFont(new Font("SansSerif", Font.BOLD, 14));
        statusValue.setForeground(MUTED);
        statusPanel.add(statusCaption);
        statusPanel.add(Box.createVerticalStrut(7));
        statusPanel.add(statusValue);
        metrics.add(statusPanel);
        card.add(metrics, BorderLayout.CENTER);
        return card;
    }

    private JPanel createMetric(String caption, JLabel value) {
        JPanel metric = new JPanel();
        metric.setOpaque(false);
        metric.setLayout(new BoxLayout(metric, BoxLayout.Y_AXIS));
        JLabel heading = label(caption);
        heading.setFont(new Font("SansSerif", Font.BOLD, 10));
        heading.setForeground(MUTED);
        value.setFont(new Font("SansSerif", Font.BOLD, 19));
        value.setForeground(NAVY);
        metric.add(heading);
        metric.add(Box.createVerticalStrut(7));
        metric.add(value);
        return metric;
    }

    private JPanel createButtons() {
        JPanel buttons = new JPanel(new GridLayout(1, 4, 12, 0));
        buttons.setOpaque(false);
        buttons.add(createButton("CALCULATE", BLUE, Color.WHITE, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                calculateResult();
            }
        }));
        buttons.add(createButton("CLEAR", new Color(225, 232, 241), NAVY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                clearForm();
            }
        }));
        buttons.add(createButton("RESET", new Color(225, 232, 241), NAVY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                clearForm();
                nameField.requestFocusInWindow();
            }
        }));
        buttons.add(createButton("EXIT", NAVY, Color.WHITE, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                dispose();
            }
        }));
        buttons.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        return buttons;
    }

    private JButton createButton(String text, Color background, Color foreground, ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(background, 1, true),
            new EmptyBorder(11, 12, 11, 12)
        ));
        button.addActionListener(action);
        return button;
    }

    private JPanel createLabeledField(String caption, JTextField field) {
        JPanel wrapper = new JPanel();
        wrapper.setOpaque(false);
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        JLabel fieldLabel = label(caption);
        fieldLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        wrapper.add(fieldLabel);
        wrapper.add(Box.createVerticalStrut(6));
        styleInput(field);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        wrapper.add(field);
        return wrapper;
    }

    private void styleInput(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);
        field.setCaretColor(BLUE);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(213, 222, 234), 1, true),
            new EmptyBorder(8, 10, 8, 10)
        ));
        field.setPreferredSize(new Dimension(100, 36));
    }

    private JPanel createCard() {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240), 1, true),
            new EmptyBorder(18, 18, 18, 18)
        ));
        return card;
    }

    private JLabel sectionTitle(String text) {
        JLabel title = label(text);
        title.setFont(new Font("SansSerif", Font.BOLD, 13));
        title.setForeground(NAVY);
        return title;
    }

    private JLabel label(String text) {
        return new JLabel(text);
    }

    private void calculateResult() {
        String name = nameField.getText().trim();
        String registerNumber = registerField.getText().trim();
        if (name.isEmpty()) {
            showValidationError("Please enter the student's name.", nameField);
            return;
        }
        if (registerNumber.isEmpty()) {
            showValidationError("Please enter the register number.", registerField);
            return;
        }

        int[] marks = new int[markFields.length];
        for (int i = 0; i < markFields.length; i++) {
            String value = markFields[i].getText().trim();
            if (value.isEmpty()) {
                showValidationError("Please enter marks for Subject " + (i + 1) + ".", markFields[i]);
                return;
            }

            try {
                marks[i] = Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                showValidationError("Marks for Subject " + (i + 1) + " must be a whole number.", markFields[i]);
                return;
            }
            if (marks[i] < 0 || marks[i] > GradeCalculator.MAX_MARK) {
                showValidationError("Marks for Subject " + (i + 1) + " must be between 0 and 100.", markFields[i]);
                return;
            }
        }

        Student student = new Student(
            name,
            registerNumber,
            departmentField.getText().trim(),
            semesterField.getText().trim(),
            marks
        );
        GradeCalculator.Result result = new GradeCalculator().calculate(student);
        DecimalFormat format = new DecimalFormat("0.##");
        totalValue.setText(result.getTotal() + " / 500");
        averageValue.setText(format.format(result.getAverage()));
        percentageValue.setText(format.format(result.getPercentage()) + "%");
        gradeValue.setText(result.getGrade());
        statusValue.setText(result.hasPassed() ? "PASS" : "FAIL");
        statusValue.setForeground(result.hasPassed() ? GREEN : RED);
    }

    private void showValidationError(String message, JTextField field) {
        JOptionPane.showMessageDialog(this, message, "Invalid input", JOptionPane.ERROR_MESSAGE);
        field.requestFocusInWindow();
        field.selectAll();
    }

    private void clearForm() {
        nameField.setText("");
        registerField.setText("");
        departmentField.setText("");
        semesterField.setText("");
        for (JTextField field : markFields) {
            field.setText("");
        }
        totalValue.setText("-- / 500");
        averageValue.setText("--");
        percentageValue.setText("--%");
        gradeValue.setText("--");
        statusValue.setText("Enter marks to see your result");
        statusValue.setForeground(MUTED);
    }
}
