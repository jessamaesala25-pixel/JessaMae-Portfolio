import javax.swing.*; // Swing components for GUI
import java.awt.*; // AWT components for layout and design
import java.awt.event.*; // AWT event handling
import java.io.*; // For file input/output
import java.util.*; // For List and ArrayList usage

public class LibrarySystemGUI extends JFrame {
    private java.util.List<String> books = new ArrayList<>();
    private java.util.List<String> members = new ArrayList<>();
    private final String BOOK_FILE = "books.txt";
    private final String MEMBER_FILE = "members.txt";

    private JTextPane displayArea;
    private JLabel header;

    public LibrarySystemGUI() {
        setTitle("Library System");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        header = new JLabel("Home", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        add(header, BorderLayout.NORTH);

        displayArea = new JTextPane();
        displayArea.setContentType("text/html");
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Arial", Font.PLAIN, 14));
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 3));
        String[] buttons = {
            "Home",
            "Register Member",
            "Update Member",
            "Delete Member",
            "View Members",
            "Search Book",
            "Add Book",
            "Update Book",
            "View Books",
            "Borrow Book",
            "Return Book",
            "Delete Book"
        };

        for (String btnText : buttons) {
            JButton btn = new JButton(btnText);
            btn.addActionListener(e -> handleAction(btnText));
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.SOUTH);

        loadBooks();
        loadMembers();
        showHome();
    }

    private void handleAction(String action) {
        switch (action) {
            case "Home" -> showHome();
            case "Register Member" -> registerMember();
            case "Update Member" -> updateMember();
            case "Delete Member" -> deleteMember();
            case "View Members" -> viewMembers();
            case "Search Book" -> searchBook();
            case "Add Book" -> addBook();
            case "Update Book" -> updateBook();
            case "View Books" -> viewBooks();
            case "Borrow Book" -> borrowBook();
            case "Return Book" -> returnBook();
            case "Delete Book" -> deleteBook();
        }
    }

    private void updateMember() {
    header.setText("Update Member");
    String input = JOptionPane.showInputDialog(this, "Enter the Member ID Number or Name to update:");
    if (input == null || input.trim().isEmpty()) return;

    for (int i = 0; i < members.size(); i++) {
        String[] parts = members.get(i).split(" - ", 2);
        if ((parts.length == 2 && (parts[0].equalsIgnoreCase(input.trim()) || parts[1].equalsIgnoreCase(input.trim())))
            || members.get(i).toLowerCase().contains(input.trim().toLowerCase())) {
            String newName = JOptionPane.showInputDialog(this, "Update the member's name:", parts.length == 2 ? parts[1] : "");
            if (newName != null && !newName.trim().isEmpty()) {
                members.set(i, parts[0] + " - " + newName.trim());
                saveMembers();
                displayArea.setText("Member updated to: " + parts[0] + " - " + newName.trim());
            } else {
                displayArea.setText("Name cannot be empty.");
            }
            return;
        }
    }
    displayArea.setText("Member not found.");
}

  private void deleteMember() {
    header.setText("Delete Member");
    String input = JOptionPane.showInputDialog(this, "Enter Member ID Number or Name to Delete:");
    if (input == null || input.trim().isEmpty()) {
        displayArea.setText("Deletion cancelled or input cannot be empty.");
        return;
    }
    Iterator<String> it = members.iterator();
    while (it.hasNext()) {
        String member = it.next();
        // Match if input matches ID or name (case-insensitive, partial match allowed)
        String[] parts = member.split(" - ", 2);
        if ((parts.length == 2 && (parts[0].equalsIgnoreCase(input.trim()) || parts[1].equalsIgnoreCase(input.trim())))
            || member.toLowerCase().contains(input.trim().toLowerCase())) {
            it.remove();
            saveMembers();
            displayArea.setText("Member deleted: " + member);
            return;
        }
    }
    displayArea.setText("Member not found.");
}

    private void showHome() {
        header.setText("Home");
        displayArea.setText("<html><body style='font-size:16px; font-family:Arial;'><div style='text-align:center;'><h2>Welcome to the Library System!</h2><p>Select a feature below.</p></body></html>");
    }

    private void viewBooks() {
        header.setText("View Books");
        StringBuilder sb = new StringBuilder("<html><body><h2>Available Books:</h2><ul>");
        for (String book : books) {
            String[] parts = book.split(",");
            sb.append("<li>").append(parts[0]).append(" by ").append(parts[1]).append(" - ").append(statusColor(parts[2])).append("</li>");
        }
        sb.append("</ul></body></html>");
        displayArea.setText(sb.toString());
    }

    private void addBook() {
        header.setText("Add Book");
        String title = JOptionPane.showInputDialog(this, "Enter Book Title:");
        String author = JOptionPane.showInputDialog(this, "Enter Author:");
        if (title != null && author != null && !title.isEmpty() && !author.isEmpty()) {
            books.add(title + "," + author + ",Available");
            saveBooks();
            displayArea.setText("Book added: " + title + " by " + author);
        }
    }

    private void updateBook() {
        header.setText("Update Book");
        String title = JOptionPane.showInputDialog(this, "Enter Book Title to Update:");
        for (int i = 0; i < books.size(); i++) {
            String[] parts = books.get(i).split(",");
            if (parts[0].equalsIgnoreCase(title)) {
                String newTitle = JOptionPane.showInputDialog(this, "New Title:", parts[0]);
                String newAuthor = JOptionPane.showInputDialog(this, "New Author:", parts[1]);
                books.set(i, newTitle + "," + newAuthor + "," + parts[2]);
                saveBooks();
                displayArea.setText("Book updated.");
                return;
            }
        }
        displayArea.setText("Book not found.");
    }

    private void deleteBook() {
        header.setText("Delete Book");
        String title = JOptionPane.showInputDialog(this, "Enter Book Title to Delete:");
        Iterator<String> it = books.iterator();
        while (it.hasNext()) {
            String[] parts = it.next().split(",");
            if (parts[0].equalsIgnoreCase(title)) {
                it.remove();
                saveBooks();
                displayArea.setText("Book deleted.");
                return;
            }
        }
        displayArea.setText("Book not found.");
    }

    private void searchBook() {
        header.setText("Search Book");
        String query = JOptionPane.showInputDialog(this, "Enter title or author to search:");
        if (query == null || query.isEmpty()) return;
        StringBuilder sb = new StringBuilder();
        for (String book : books) {
            if (book.toLowerCase().contains(query.toLowerCase())) {
                String[] parts = book.split(",");
                sb.append(parts[0]).append(" by ").append(parts[1]).append(" - ").append(parts[2]).append("\n");
            }
        }
        displayArea.setText(sb.length() > 0 ? sb.toString() : "No results found.");
    }

    private void registerMember() {
        header.setText("Register Member");
        String id = JOptionPane.showInputDialog(this, "Enter Member ID Number:");
        if (id == null || id.trim().isEmpty()) {
            displayArea.setText("Registration cancelled or ID cannot be empty.");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Enter Member Name:");
        if (name == null || name.trim().isEmpty()) {
            displayArea.setText("Registration cancelled or Name cannot be empty.");
            return;
        }
        members.add(id + " - " + name);
        saveMembers();
        displayArea.setText("Member registered: " + id + " - " + name);
    }

   private void viewMembers() {
    header.setText("View Members");
    loadMembers(); 
        members.add("20230001 - Ambher Mark Minoza");
        members.add("20230002 - Ernerst Dave Casio");
        members.add("20230003 - Ralph Navidad");
        members.add("20230004 - Junjie Adolfo");
        members.add("20230005 - Kent Godinez");
        members.add("20230006 - Swenth Ash Peter M. Fernandez");
        members.add("20230007 - Johnrel Dave Valencia");
        members.add("20230008 - John Michael Navacilla");
        members.add("20230009 - Jessa Mae Sala");
        members.add("20230010 - Marvin Bonghanoy");
        members.add("20230011 - James Pasaol");
        members.add("20230012 - Francis Edano Ramos");
        members.add("20230013 - Vijay Tanghian");
    // Always reload the latest members from file or defaults
    StringBuilder sb = new StringBuilder("<html><body><h2>Registered Members:</h2>");
    sb.append("<table border='1' cellpadding='5' style='border-collapse:collapse;'>");
    sb.append("<tr><th>ID Number</th><th>Name</th></tr>");
    for (String member : members) {
        String[] parts = member.split(" - ", 2);
        String id = parts.length > 0 ? parts[0] : "";
        String name = parts.length > 1 ? parts[1] : "";
        sb.append("<tr><td>").append(id).append("</td><td>").append(name).append("</td></tr>");
    }
    sb.append("</table></body></html>");
    displayArea.setText(sb.toString());
}

    private void borrowBook() {
        header.setText("Borrow Book");
        String title = JOptionPane.showInputDialog(this, "Enter Book Title to Borrow:");
        for (int i = 0; i < books.size(); i++) {
            String[] parts = books.get(i).split(",");
            if (parts[0].equalsIgnoreCase(title) && parts[2].equals("Available")) {
                books.set(i, parts[0] + "," + parts[1] + ",Borrowed");
                saveBooks();
                displayArea.setText("Book borrowed: " + parts[0]);
                return;
            }
        }
        displayArea.setText("Book not available.");
    }

    private void returnBook() {
        header.setText("Return Book");
        String title = JOptionPane.showInputDialog(this, "Enter Book Title to Return:");
        for (int i = 0; i < books.size(); i++) {
            String[] parts = books.get(i).split(",");
            if (parts[0].equalsIgnoreCase(title) && parts[2].equals("Borrowed")) {
                books.set(i, parts[0] + "," + parts[1] + ",Available");
                saveBooks();
                displayArea.setText("Book returned: " + parts[0]);
                return;
            }
        }
        displayArea.setText("Book not found or not borrowed.");
    }

    private String statusColor(String status) {
        return status.equals("Available") ? "<span style='color:green;'>Available</span>" : "<span style='color:red;'>Borrowed</span>";
    }

    private void loadBooks() {
        File file = new File(BOOK_FILE);
        if (!file.exists() || file.length() == 0) {
            books.add("To Kill a Mockingbird,Harper Lee,Available");
            books.add("1984,George Orwell,Available");
            books.add("Pride and Prejudice,Jane Austen,Available");
            books.add("The Great Gatsby,F. Scott Fitzgerald,Available");
            books.add("Moby Dick,Herman Melville,Available");
            books.add("War and Peace,Leo Tolstoy,Available");
            books.add("The Catcher in the Rye,J.D. Salinger,Available");
            books.add("The Hobbit,J.R.R. Tolkien,Available");
            books.add("Crime and Punishment,Fyodor Dostoevsky,Available");
            books.add("Jane Eyre,Charlotte Brontë,Available");
            saveBooks();
        } else {
            try (BufferedReader br = new BufferedReader(new FileReader(BOOK_FILE))) {
                String line;
                while ((line = br.readLine()) != null) {
                    books.add(line);
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Failed to load books.");
            }
        }
    }

    private void saveBooks() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(BOOK_FILE))) {
            for (String book : books) {
                pw.println(book);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save books.");
        }
    }

   private void loadMembers() {
    members.clear(); // Clear the list before loading new data
    File file = new File(MEMBER_FILE);
    if (!file.exists() || file.length() == 0) {
        members.add("20230001 - Ambher Mark Minoza");
        members.add("20230002 - Ernerst Dave Casio");
        members.add("20230003 - Ralph Navidad");
        members.add("20230004 - Junjie Adolfo");
        members.add("20230005 - Kent Godinez");
        members.add("20230006 - Swenth Ash Peter M. Fernandez");
        members.add("20230007 - Johnrel Dave Valencia");
        members.add("20230008 - John Michael Navacilla");
        members.add("20230009 - Jessa Mae Sala");
        members.add("20230010 - Marvin Bonghanoy");
        members.add("20230011 - James Pasaol");
        members.add("20230012 - Francis Edano Ramos");
        members.add("20230013 - Vijay Tanghian");
        saveMembers();
    } else {
        try (BufferedReader br = new BufferedReader(new FileReader(MEMBER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                members.add(line);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to load members.");
        }
    }
}
    private void saveMembers() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(MEMBER_FILE))) {
            for (String member : members) {
                pw.println(member);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save members.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibrarySystemGUI().setVisible(true));
    }
}