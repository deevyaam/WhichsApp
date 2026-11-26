import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * The WhichsApp class represents a simple messaging application.
 * It provides functionalities to manage contacts and messages, and toggle between light and dark themes.
 */
public class WhichsApp implements Operations {
    private static ArrayList<Contact> phonebook = new ArrayList<>();
    private static ArrayList<Message> msglist = new ArrayList<>();
    private static boolean isDarkMode = false;
    private static JButton themeButton;

    /**
     * The main method initializes the application and sets up the main frame and components.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Main frame
        JFrame frame = new JFrame("WhichsApp");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("Welcome to WhichsApp!", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        frame.add(titleLabel, BorderLayout.NORTH);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(4, 1, 10, 10));

        JButton contactButton = new JButton("Manage Contacts");
        JButton messagingButton = new JButton("Manage Messages");
        themeButton = new JButton("Toggle Theme");
        JButton exitButton = new JButton("Exit");

        mainPanel.add(contactButton);
        mainPanel.add(messagingButton);
        mainPanel.add(themeButton);
        mainPanel.add(exitButton);

        frame.add(mainPanel, BorderLayout.CENTER);

        // Action listeners for buttons
        contactButton.addActionListener(e -> manageContacts());
        messagingButton.addActionListener(e -> manageMessages());
        themeButton.addActionListener(e -> toggleTheme(frame));
        exitButton.addActionListener(e -> System.exit(0));

        applyRoundedCorners(mainPanel);
        toggleTheme(frame); // Apply the initial theme
        frame.setVisible(true);
    }

    /**
     * Applies rounded corners to the buttons in the specified panel.
     *
     * @param panel the panel containing the buttons
     */
    private static void applyRoundedCorners(JPanel panel) {
        Component[] components = panel.getComponents();
        for (Component component : components) {
            if (component instanceof JButton) {
                JButton button = (JButton) component;
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1, true));
                button.setFocusPainted(false);
                button.setContentAreaFilled(false);
                button.setOpaque(true);
                button.setBackground(Color.LIGHT_GRAY);
                button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
                button.setFont(new Font("Arial", Font.PLAIN, 14));
            }
        }
    }

    /**
     * Toggles the theme between light and dark mode.
     *
     * @param frame the main frame of the application
     */
    private static void toggleTheme(JFrame frame) {
        isDarkMode = !isDarkMode;
        Color bgColor = isDarkMode ? Color.DARK_GRAY : Color.WHITE;
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;

        frame.getContentPane().setBackground(bgColor);
        updateComponentColors(frame.getContentPane(), bgColor, textColor);
    }

    /**
     * Updates the background and foreground colors of the components in the specified container.
     *
     * @param container the container whose components' colors will be updated
     * @param bgColor the background color
     * @param textColor the foreground color
     */
    private static void updateComponentColors(Container container, Color bgColor, Color textColor) {
        for (Component component : container.getComponents()) {
            if (component instanceof JPanel) {
                component.setBackground(bgColor);
                updateComponentColors((Container) component, bgColor, textColor);
            } else if (component instanceof JButton) {
                JButton button = (JButton) component;
                button.setBackground(bgColor);
                button.setForeground(textColor);
            } else if (component instanceof JLabel) {
                JLabel label = (JLabel) component;
                label.setForeground(textColor);
            } else if (component instanceof JTextArea || component instanceof JTextField) {
                component.setBackground(bgColor);
                component.setForeground(textColor);
            }
        }
    }

    /**
     * Applies the current theme to the specified frame.
     *
     * @param frame the frame to which the theme will be applied
     */
    private static void applyThemeToFrame(JFrame frame) {
        Color bgColor = isDarkMode ? Color.DARK_GRAY : Color.WHITE;
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;

        frame.getContentPane().setBackground(bgColor);
        updateComponentColors(frame.getContentPane(), bgColor, textColor);
    }

    /**
     * Opens the contact management window.
     */
    private static void manageContacts() {
        JFrame contactFrame = new JFrame("Manage Contacts");
        contactFrame.setSize(500, 400);
        contactFrame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Contact Management", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        contactFrame.add(titleLabel, BorderLayout.NORTH);

        JPanel contactPanel = new JPanel();
        contactPanel.setLayout(new GridLayout(4, 1, 10, 10));

        JButton addContactButton = new JButton("Add Contact");
        JButton viewContactsButton = new JButton("View Contacts");
        JButton searchContactButton = new JButton("Search Contact");
        JButton backButton = new JButton("Back");

        contactPanel.add(addContactButton);
        contactPanel.add(viewContactsButton);
        contactPanel.add(searchContactButton);
        contactPanel.add(backButton);

        contactFrame.add(contactPanel, BorderLayout.CENTER);

        addContactButton.addActionListener(e -> addContact());
        viewContactsButton.addActionListener(e -> viewContacts());
        searchContactButton.addActionListener(e -> searchContact());
        backButton.addActionListener(e -> contactFrame.dispose());

        applyRoundedCorners(contactPanel);
        applyThemeToFrame(contactFrame);
        contactFrame.setVisible(true);
    }

    /**
     * Opens the add contact window.
     */
    private static void addContact() {
        JFrame addContactFrame = new JFrame("Add Contact");
        addContactFrame.setSize(400, 300);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

        JTextField fNameField = new JTextField();
        JTextField lNameField = new JTextField();
        JTextField mobileField = new JTextField();

        panel.add(new JLabel("First Name:"));
        panel.add(fNameField);
        panel.add(new JLabel("Last Name:"));
        panel.add(lNameField);
        panel.add(new JLabel("Mobile:"));
        panel.add(mobileField);

        JButton saveButton = new JButton("Save");
        panel.add(saveButton);

        addContactFrame.add(panel);
        applyThemeToFrame(addContactFrame);
        addContactFrame.setVisible(true);

        saveButton.addActionListener(e -> {
            String fName = fNameField.getText();
            String lName = lNameField.getText();
            String mobile = mobileField.getText();

            if (!fName.isEmpty() && !lName.isEmpty() && !mobile.isEmpty()) {
                Contact newContact = new Contact("N/A", fName, lName, new Date(1, 1, 2000), 1.75, 70, "Home", mobile, "email@example.com", "Street", "City", "Country", "0000");
                phonebook.add(newContact);
                JOptionPane.showMessageDialog(addContactFrame, "Contact added successfully!");
                addContactFrame.dispose();
            } else {
                JOptionPane.showMessageDialog(addContactFrame, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * Opens the view contacts window.
     */
    private static void viewContacts() {
        JFrame viewFrame = new JFrame("View Contacts");
        viewFrame.setSize(400, 300);

        JTextArea contactList = new JTextArea();
        contactList.setEditable(false);

        if (phonebook.isEmpty()) {
            contactList.setText("No contacts available.");
        } else {
            for (Contact contact : phonebook) {
                contactList.append(contact + "\n");
            }
        }

        JScrollPane scrollPane = new JScrollPane(contactList);
        viewFrame.add(scrollPane);
        applyThemeToFrame(viewFrame);
        viewFrame.setVisible(true);
    }

    /**
     * Opens the search contact window.
     */
    private static void searchContact() {
        JFrame searchFrame = new JFrame("Search Contact");
        searchFrame.setSize(400, 200);

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

        JTextField searchField = new JTextField();
        JButton searchButton = new JButton("Search");

        panel.add(new JLabel("Enter First Name:"));
        panel.add(searchField);
        panel.add(searchButton);

        searchFrame.add(panel);
        applyThemeToFrame(searchFrame);
        searchFrame.setVisible(true);

        searchButton.addActionListener(e -> {
            String searchName = searchField.getText();
            boolean found = false;

            for (Contact contact : phonebook) {
                if (contact.getfName().equalsIgnoreCase(searchName)) {
                    JOptionPane.showMessageDialog(searchFrame, contact.toString(), "Contact Found", JOptionPane.INFORMATION_MESSAGE);
                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(searchFrame, "Contact not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * Opens the message management window.
     */
    private static void manageMessages() {
        JFrame messageFrame = new JFrame("Manage Messages");
        messageFrame.setSize(500, 400);
        messageFrame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Message Management", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        messageFrame.add(titleLabel, BorderLayout.NORTH);

        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new GridLayout(3, 1, 10, 10));

        JButton sendMsgButton = new JButton("Send Message");
        JButton viewMsgButton = new JButton("View Messages");
        JButton backButton = new JButton("Back");

        messagePanel.add(sendMsgButton);
        messagePanel.add(viewMsgButton);
        messagePanel.add(backButton);

        messageFrame.add(messagePanel, BorderLayout.CENTER);

        sendMsgButton.addActionListener(e -> sendMessage());
        viewMsgButton.addActionListener(e -> viewMessages());
        backButton.addActionListener(e -> messageFrame.dispose());

        applyRoundedCorners(messagePanel);
        applyThemeToFrame(messageFrame);
        messageFrame.setVisible(true);
    }

    /**
     * Opens the send message window.
     */
    private static void sendMessage() {
        JFrame sendFrame = new JFrame("Send Message");
        sendFrame.setSize(400, 300);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

        JTextField senderField = new JTextField();
        JTextField receiverField = new JTextField();
        JTextField msgField = new JTextField();
        JTextField urlField = new JTextField();
        JTextField imageUrlField = new JTextField();

        panel.add(new JLabel("Sender Name:"));
        panel.add(senderField);
        panel.add(new JLabel("Receiver Name:"));
        panel.add(receiverField);
        panel.add(new JLabel("Message:"));
        panel.add(msgField);
        panel.add(new JLabel("URL (for Link):"));
        panel.add(urlField);
        panel.add(new JLabel("Image URL (for Image):"));
        panel.add(imageUrlField);

        JButton sendButton = new JButton("Send");
        panel.add(sendButton);

        sendFrame.add(panel);
        applyThemeToFrame(sendFrame);
        sendFrame.setVisible(true);

        sendButton.addActionListener(e -> {
            String senderName = senderField.getText();
            String receiverName = receiverField.getText();
            String messageContent = msgField.getText();
            String url = urlField.getText();
            String imageUrl = imageUrlField.getText();

            Contact sender = phonebook.stream().filter(c -> c.getfName().equalsIgnoreCase(senderName)).findFirst().orElse(null);
            Contact receiver = phonebook.stream().filter(c -> c.getfName().equalsIgnoreCase(receiverName)).findFirst().orElse(null);

            if (sender != null && receiver != null) {
                Message message;
                if (!url.isEmpty()) {
                    message = new Link(sender, receiver, messageContent, url);
                } else if (!imageUrl.isEmpty()) {
                    message = new Image(sender, receiver, messageContent, imageUrl);
                } else {
                    message = new Text(sender, receiver, messageContent);
                }
                new WhichsApp().send(message);
                JOptionPane.showMessageDialog(sendFrame, "Message sent successfully!");
                sendFrame.dispose();
            } else {
                JOptionPane.showMessageDialog(sendFrame, "Invalid input or contact not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * Opens the view messages window.
     */
    private static void viewMessages() {
        JFrame viewFrame = new JFrame("View Messages");
        viewFrame.setSize(400, 300);

        JTextArea messageList = new JTextArea();
        messageList.setEditable(false);

        if (msglist.isEmpty()) {
            messageList.setText("No messages available.");
        } else {
            for (Message msg : msglist) {
                messageList.append(msg + "\n");
            }
        }

        JScrollPane scrollPane = new JScrollPane(messageList);
        viewFrame.add(scrollPane);
        applyThemeToFrame(viewFrame);
        viewFrame.setVisible(true);
    }

    /**
     * Sends a message and adds it to the message list.
     *
     * @param message the message to be sent
     */
    @Override
    public void send(Message message) {
        msglist.add(message);
    }
}
