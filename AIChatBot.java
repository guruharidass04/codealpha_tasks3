import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class AIChatBot extends JFrame implements ActionListener {

    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    HashMap<String, String> knowledgeBase;

    public AIChatBot() {

        setTitle("Artificial Intelligence Chatbot");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();

        sendButton = new JButton("Send");

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        sendButton.addActionListener(this);
        inputField.addActionListener(this);

        initializeKnowledgeBase();

        chatArea.append("Bot : Hello! I am an AI Chatbot.\n");
        chatArea.append("Bot : Ask me anything.\n\n");

        setVisible(true);
    }

    private void initializeKnowledgeBase() {

        knowledgeBase = new HashMap<>();

        knowledgeBase.put("hello",
                "Hello! How can I help you?");

        knowledgeBase.put("hi",
                "Hi! Nice to meet you.");

        knowledgeBase.put("how are you",
                "I am doing great. Thank you!");

        knowledgeBase.put("your name",
                "I am a Java AI Chatbot.");

        knowledgeBase.put("java",
                "Java is an object-oriented programming language.");

        knowledgeBase.put("oop",
                "OOP stands for Object-Oriented Programming.");

        knowledgeBase.put("ai",
                "Artificial Intelligence enables machines to simulate human intelligence.");

        knowledgeBase.put("nlp",
                "Natural Language Processing helps computers understand human language.");

        knowledgeBase.put("machine learning",
                "Machine Learning allows computers to learn from data.");

        knowledgeBase.put("college",
                "Study regularly and practice coding every day.");

        knowledgeBase.put("bye",
                "Goodbye! Have a great day.");

        knowledgeBase.put("thank you",
                "You're welcome!");

        knowledgeBase.put("who created you",
                "I was created using Java programming.");

        knowledgeBase.put("help",
                "You can ask about Java, AI, NLP, OOP, Machine Learning and more.");
    }

    private String getResponse(String userInput) {

        userInput = userInput.toLowerCase();

        for (String key : knowledgeBase.keySet()) {

            if (userInput.contains(key)) {
                return knowledgeBase.get(key);
            }
        }

        return "Sorry, I don't understand that. Please ask another question.";
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userText = inputField.getText().trim();

        if (userText.isEmpty())
            return;

        chatArea.append("You : " + userText + "\n");

        String response = getResponse(userText);

        chatArea.append("Bot : " + response + "\n\n");

        inputField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new AIChatBot());
    }
}