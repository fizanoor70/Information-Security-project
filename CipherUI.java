package CipherProject;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;

public class CipherUI extends JFrame {

    private final Color BG = new Color(55, 65, 92);
    private final Color PANEL = new Color(245, 247, 252);
    private final Color WHITE = Color.WHITE;
    private final Color PURPLE = new Color(120, 137, 190);
    private final Color TEXT = new Color(55, 65, 92);
    private final Color SOFT = new Color(231, 236, 247);

    private String selectedCipher = "";
    private String selectedOperation = "";

    private JPanel mainPanel;
    private JPanel inputPanel;
    private JPanel fieldsPanel;

    private JTextField textField;
    private JTextField keyField;
    private JTextField secondKeyField;
    private JTextArea resultArea;

    private JLabel keyLabel;
    private JLabel secondKeyLabel;


    private JButton runButton;

    public CipherUI() {
        setTitle("Cipher Studio");
        setSize(650, 650);
        setMinimumSize(new Dimension(560, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel();
        mainPanel.setBackground(BG);
        mainPanel.setBorder(new EmptyBorder(22, 28, 22, 28));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        add(mainPanel);

        showCipherSelection();
    }

    private void showCipherSelection() {
        mainPanel.removeAll();

        JLabel heading = new JLabel("CIPHER STUDIO");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 25));
        heading.setForeground(WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Choose your encryption method");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(215, 222, 240));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(heading);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(subtitle);
        mainPanel.add(Box.createVerticalStrut(25));

        String[] ciphers = {
            "Bacon's Cipher",
            "Affine Cipher",
            "Bifid Cipher",
            "One-Time Pad"
        };

        for (String cipher : ciphers) {
            JButton button = createButton(cipher, PANEL, TEXT);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setMaximumSize(new Dimension(330, 43));
            button.setPreferredSize(new Dimension(330, 43));

            button.addActionListener(e -> {
                selectedCipher = cipher;
                showOperationSelection();
            });

            mainPanel.add(button);
            mainPanel.add(Box.createVerticalStrut(12));
        }

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void showOperationSelection() {
        mainPanel.removeAll();

        addBackButton();

        JLabel heading = new JLabel(selectedCipher);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 23));
        heading.setForeground(WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Choose what you want to do");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(215, 222, 240));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(heading);
        mainPanel.add(Box.createVerticalStrut(6));
        mainPanel.add(subtitle);
        mainPanel.add(Box.createVerticalStrut(30));

        JPanel operations = new JPanel(new GridLayout(1, 2, 14, 0));
        operations.setBackground(BG);
        operations.setMaximumSize(new Dimension(430, 55));

        JButton encryptButton = createButton("Encryption", PANEL, TEXT);
        JButton decryptButton = createButton("Decryption", SOFT, TEXT);

        encryptButton.addActionListener(e -> {
            selectedOperation = "Encryption";
            showCipherWorkspace();
        });

        decryptButton.addActionListener(e -> {
            selectedOperation = "Decryption";
            showCipherWorkspace();
        });

        operations.add(encryptButton);
        operations.add(decryptButton);

        mainPanel.add(operations);

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void showCipherWorkspace() {
        mainPanel.removeAll();

        addBackButton();

        JLabel heading = new JLabel(selectedCipher);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(selectedOperation);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(215, 222, 240));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(heading);
        mainPanel.add(Box.createVerticalStrut(4));
        mainPanel.add(subtitle);
        mainPanel.add(Box.createVerticalStrut(17));

        inputPanel = new JPanel();
        inputPanel.setBackground(PANEL);
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 225, 238), 1, true),
            new EmptyBorder(15, 17, 15, 17)
        ));
        inputPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        inputPanel.setMaximumSize(new Dimension(540, 390));

        JLabel textLabel = new JLabel(
            selectedOperation.equals("Encryption")
                ? "Enter Plaintext"
                : "Enter Ciphertext"
        );
        styleLabel(textLabel);

        textField = new JTextField();
        styleTextField(textField);

        inputPanel.add(textLabel);
        inputPanel.add(Box.createVerticalStrut(6));
        inputPanel.add(textField);
        inputPanel.add(Box.createVerticalStrut(13));

        fieldsPanel = new JPanel();
        fieldsPanel.setBackground(PANEL);
        fieldsPanel.setLayout(new BoxLayout(fieldsPanel, BoxLayout.Y_AXIS));

        keyLabel = new JLabel("Key");
        styleLabel(keyLabel);

        keyField = new JTextField();
        styleTextField(keyField);

        secondKeyLabel = new JLabel("Second Key");
        styleLabel(secondKeyLabel);

        secondKeyField = new JTextField();
        styleTextField(secondKeyField);

        if (selectedCipher.equals("Affine Cipher")) {
            addKeyField("Key A", keyField, keyLabel);
            fieldsPanel.add(Box.createVerticalStrut(10));
            addKeyField("Key B", secondKeyField, secondKeyLabel);
        } else if (selectedCipher.equals("Bifid Cipher")) {
            addKeyField("Keyword", keyField, keyLabel);
        } else if (selectedCipher.equals("One-Time Pad")) {
            addKeyField("Key (same length as text)", keyField, keyLabel);
        }

        inputPanel.add(fieldsPanel);
        inputPanel.add(Box.createVerticalStrut(13));

        runButton = createButton(
            selectedOperation.equals("Encryption") ? "ENCRYPT NOW" : "DECRYPT NOW",
            PURPLE,
            WHITE
        );
        runButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        runButton.setPreferredSize(new Dimension(150, 35));
        runButton.setMaximumSize(new Dimension(150, 35));
        runButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        runButton.addActionListener(e -> processCipher());

        inputPanel.add(runButton);

        mainPanel.add(inputPanel);
        mainPanel.add(Box.createVerticalStrut(16));

        JLabel outputHeading = new JLabel("RESULT");
        outputHeading.setFont(new Font("Segoe UI", Font.BOLD, 12));
        outputHeading.setForeground(WHITE);
        outputHeading.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(outputHeading);
        mainPanel.add(Box.createVerticalStrut(7));

        JPanel resultPanel = new JPanel(new BorderLayout(7, 0));
        resultPanel.setBackground(PANEL);
        resultPanel.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 225, 238), 1, true),
            new EmptyBorder(7, 9, 7, 7)
        ));
        resultPanel.setMaximumSize(new Dimension(540, 75));
        resultPanel.setPreferredSize(new Dimension(540, 75));

        resultArea = new JTextArea(2, 30);
        resultArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        resultArea.setForeground(TEXT);
        resultArea.setBackground(PANEL);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setEditable(false);
        resultArea.setBorder(null);

        JScrollPane resultScroll = new JScrollPane(resultArea);
        resultScroll.setBorder(null);
        resultScroll.setPreferredSize(new Dimension(460, 55));
        resultScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        resultScroll.getViewport().setBackground(PANEL);

        JButton copyButton = new JButton("▤");
        copyButton.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 18));
        copyButton.setForeground(TEXT);
        copyButton.setBackground(SOFT);
        copyButton.setToolTipText("Copy result");
        copyButton.setFocusPainted(false);
        copyButton.setBorder(new LineBorder(new Color(210, 218, 235), 1, true));
        copyButton.setPreferredSize(new Dimension(33, 30));
        copyButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        copyButton.addActionListener(e -> copyResult());

        resultPanel.add(resultScroll, BorderLayout.CENTER);
        resultPanel.add(copyButton, BorderLayout.EAST);

        mainPanel.add(resultPanel);

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void addBackButton() {
        JButton backButton = new JButton("← Back");
        backButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        backButton.setForeground(WHITE);
        backButton.setBackground(BG);
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);
        backButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backButton.addActionListener(e -> {
            if (selectedOperation.isEmpty()) {
                showCipherSelection();
            } else {
                selectedOperation = "";
                showOperationSelection();
            }
        });

        mainPanel.add(backButton);
        mainPanel.add(Box.createVerticalStrut(12));
    }

    private void addKeyField(String labelText, JTextField field, JLabel label) {
        label.setText(labelText);
        fieldsPanel.add(label);
        fieldsPanel.add(Box.createVerticalStrut(5));
        fieldsPanel.add(field);
    }

    private JButton createButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 225, 238), 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        return button;
    }

    private void styleLabel(JLabel label) {
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setForeground(TEXT);
        field.setBackground(WHITE);
        field.setCaretColor(TEXT);
        field.setBorder(new CompoundBorder(
            new LineBorder(new Color(210, 218, 235), 1, true),
            new EmptyBorder(7, 9, 7, 9)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
    }

    private void processCipher() {
        String text = textField.getText().trim();

        if (text.isEmpty()) {
            showError("Please enter some text.");
            return;
        }

        String key = keyField.getText().trim();
        String secondKey = secondKeyField.getText().trim();

        try {
            String result = "";

            boolean encrypt = selectedOperation.equals("Encryption");

            switch (selectedCipher) {

                case "Bacon's Cipher":
                    result = encrypt
                        ? BaconsCipher.encode(text)
                        : BaconsCipher.decode(text);
                    break;

                case "Affine Cipher":
                    int a = Integer.parseInt(key);
                    int b = Integer.parseInt(secondKey);

                    if (AffineCipher.gcd(a, 26) != 1) {
                        showError("Key A must be coprime to 26.");
                        return;
                    }

                    AffineCipher.a = a;
                    AffineCipher.b = b;

                    result = encrypt
                        ? AffineCipher.encrypt(text)
                        : AffineCipher.decrypt(text);
                    break;

                case "Bifid Cipher":
                    if (key.isEmpty()) {
                        showError("Please enter a keyword.");
                        return;
                    }

                    String cleanKey = key.toUpperCase().replaceAll("[^A-Z]", "");

                    if (cleanKey.isEmpty()) {
                        showError("Keyword must contain letters A-Z.");
                        return;
                    }

                    Bifid bifid = new Bifid(5, cleanKey);

                    result = encrypt
                        ? bifid.encrypt(text)
                        : bifid.decrypt(text);
                    break;

                case "One-Time Pad":
                    String upperText = text.toUpperCase();
                    String upperKey = key.toUpperCase();

                    if (upperKey.isEmpty()) {
                        showError("Please enter a key.");
                        return;
                    }

                    if (!upperText.matches("[A-Z]+") ||
                        !upperKey.matches("[A-Z]+")) {
                        showError("Text and key must contain only letters A-Z.");
                        return;
                    }

                    if (upperText.length() != upperKey.length()) {
                        showError("The key must be the same length as the text.");
                        return;
                    }

                    result = encrypt
                        ? GFG.stringEncryption(upperText, upperKey)
                        : GFG.stringDecryption(upperText, upperKey);
                    break;
            }

            resultArea.setText(result);

        } catch (NumberFormatException ex) {
            showError("Affine keys must be valid integers.");
        } catch (Exception ex) {
            showError("Unable to process. Please check your input and key.");
        }
    }

    private void copyResult() {
        String result = resultArea.getText();

        if (result.isEmpty()) {
            showError("There is no result to copy.");
            return;
        }

        StringSelection selection = new StringSelection(result);
        Toolkit.getDefaultToolkit()
            .getSystemClipboard()
            .setContents(selection, null);

        JOptionPane.showMessageDialog(
            this,
            "Result copied!",
            "Copied",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Input Error",
            JOptionPane.WARNING_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CipherUI().setVisible(true);
        });
    }
}


