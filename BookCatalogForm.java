
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class BookCatalogForm extends JPanel {

    private JTextField txtTitle;
    private JTextField txtAuthor;
    private JComboBox<CategoryItem> cmbCategory;
    private JTextField txtIsbn;
    private JTextField txtCopies;
    private JTextField txtRack;

    public BookCatalogForm() {
        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // HEADER
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 65, 175));
        header.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JLabel heading = new JLabel("  Book Catalog Entry");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        header.add(heading);

        add(header, BorderLayout.NORTH);

        // FORM
        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 12));
        formPanel.setBackground(Color.WHITE);

        Font labelFont = new Font("Arial", Font.BOLD, 12);
        Font inputFont = new Font("Arial", Font.PLAIN, 13);

        JLabel lblTitle = new JLabel("Book Title:");
        lblTitle.setFont(labelFont);
        txtTitle = new JTextField();
        txtTitle.setFont(inputFont);

        JLabel lblAuthor = new JLabel("Author:");
        lblAuthor.setFont(labelFont);
        txtAuthor = new JTextField();
        txtAuthor.setFont(inputFont);

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(labelFont);
        cmbCategory = new JComboBox<>();
        cmbCategory.setFont(inputFont);

        JLabel lblIsbn = new JLabel("ISBN Code:");
        lblIsbn.setFont(labelFont);
        txtIsbn = new JTextField();
        txtIsbn.setFont(inputFont);

        JLabel lblCopies = new JLabel("Copies:");
        lblCopies.setFont(labelFont);
        txtCopies = new JTextField();
        txtCopies.setFont(inputFont);

        JLabel lblRack = new JLabel("Rack No.:");
        lblRack.setFont(labelFont);
        txtRack = new JTextField();
        txtRack.setFont(inputFont);

        formPanel.add(lblTitle);
        formPanel.add(txtTitle);
        formPanel.add(lblAuthor);
        formPanel.add(txtAuthor);
        formPanel.add(lblCategory);
        formPanel.add(cmbCategory);
        formPanel.add(lblIsbn);
        formPanel.add(txtIsbn);
        formPanel.add(lblCopies);
        formPanel.add(txtCopies);
        formPanel.add(lblRack);
        formPanel.add(txtRack);

        centerPanel.add(formPanel, BorderLayout.CENTER);

        // RIGHT SIDE PANEL
        JPanel bookPanel = new JPanel();
        bookPanel.setLayout(new BoxLayout(bookPanel, BoxLayout.Y_AXIS));
        bookPanel.setBackground(new Color(235, 245, 255));
        bookPanel.setBorder(
            BorderFactory.createLineBorder(new Color(190, 210, 235), 2)
        );
        bookPanel.setPreferredSize(new Dimension(140, 0));

        JLabel icon = new JLabel("📖");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel text = new JLabel("BOOK");
        text.setFont(new Font("Arial", Font.BOLD, 14));
        text.setForeground(new Color(30, 90, 210));
        text.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel inventory1 = new JLabel("NEW BOOK");
        inventory1.setFont(new Font("Arial", Font.BOLD, 12));
        inventory1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel inventory2 = new JLabel("INVENTORY");
        inventory2.setFont(new Font("Arial", Font.BOLD, 12));
        inventory2.setAlignmentX(Component.CENTER_ALIGNMENT);

        bookPanel.add(Box.createVerticalGlue());
        bookPanel.add(icon);
        bookPanel.add(Box.createVerticalStrut(10));
        bookPanel.add(text);
        bookPanel.add(Box.createVerticalStrut(10));
        bookPanel.add(inventory1);
        bookPanel.add(inventory2);
        bookPanel.add(Box.createVerticalGlue());

        centerPanel.add(bookPanel, BorderLayout.EAST);
        add(centerPanel, BorderLayout.CENTER);

        // BUTTONS
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 10, 10, 10)
        );

        JButton btnAdd = new JButton("+ Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnReset = new JButton("Reset");

        btnAdd.setBackground(new Color(35, 100, 220));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Arial", Font.BOLD, 13));
        btnAdd.setFocusPainted(false);

        btnUpdate.setBackground(new Color(15, 150, 125));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Arial", Font.BOLD, 13));
        btnUpdate.setFocusPainted(false);

        btnReset.setBackground(new Color(210, 40, 40));
        btnReset.setForeground(Color.WHITE);
        btnReset.setFont(new Font("Arial", Font.BOLD, 13));
        btnReset.setFocusPainted(false);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnReset);

        add(buttonPanel, BorderLayout.SOUTH);

        // BUTTON ACTIONS
        btnAdd.addActionListener(e -> addBook());
        btnUpdate.addActionListener(e -> updateBook());
        btnReset.addActionListener(e -> clearForm());

        // LOAD CATEGORIES FROM DATABASE
        loadCategories();
    }

    // CATEGORY CLASS
    private static class CategoryItem {

        int id;
        String name;

        CategoryItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public String toString() {
            return name;
        }
    }

    // LOAD CATEGORIES
    private void loadCategories() {

        cmbCategory.removeAllItems();

        String sql = "SELECT category_id, category_name FROM categories";

        try (
            Connection con = Database.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
                int id = rs.getInt("category_id");
                String name = rs.getString("category_name");

                cmbCategory.addItem(new CategoryItem(id, name));
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Unable to load categories: " + e.getMessage()
            );
        }

        if (cmbCategory.getItemCount() == 0) {
            JOptionPane.showMessageDialog(
                this,
                "No categories found in the database."
            );
        }
    }

    // VALIDATE FORM
    private boolean validateForm() {

        if (txtTitle.getText().trim().isEmpty()
                || txtAuthor.getText().trim().isEmpty()
                || txtIsbn.getText().trim().isEmpty()
                || txtCopies.getText().trim().isEmpty()
                || txtRack.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields."
            );
            return false;
        }

        if (cmbCategory.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(
                this,
                "Please select a category."
            );
            return false;
        }

        try {
            int copies = Integer.parseInt(txtCopies.getText().trim());

            if (copies <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Copies must be greater than zero."
                );
                return false;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this,
                "Copies must be a valid whole number."
            );
            return false;
        }

        return true;
    }

    // ADD BOOK
    private void addBook() {

        if (!validateForm()) {
            return;
        }

        String checkSql = "SELECT COUNT(*) FROM books WHERE isbn = ?";

        String insertSql =
            "INSERT INTO books " +
            "(title, author, category_id, isbn, total_copies, rack_number) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        CategoryItem category =
            (CategoryItem) cmbCategory.getSelectedItem();

        try (Connection con = Database.getConnection()) {

            // CHECK WHETHER ISBN ALREADY EXISTS
            try (PreparedStatement check = con.prepareStatement(checkSql)) {

                check.setString(1, txtIsbn.getText().trim());

                try (ResultSet rs = check.executeQuery()) {
                    rs.next();

                    if (rs.getInt(1) > 0) {
                        JOptionPane.showMessageDialog(
                            this,
                            "A book with this ISBN already exists."
                        );
                        return;
                    }
                }
            }

            // INSERT BOOK
            try (PreparedStatement ps = con.prepareStatement(insertSql)) {

                ps.setString(1, txtTitle.getText().trim());
                ps.setString(2, txtAuthor.getText().trim());
                ps.setInt(3, category.id);
                ps.setString(4, txtIsbn.getText().trim());
                ps.setInt(5, Integer.parseInt(txtCopies.getText().trim()));
                ps.setString(6, txtRack.getText().trim());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                    this,
                    "Book added successfully!"
                );

                clearForm();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Unable to add book: " + e.getMessage()
            );
        }
    }

    // UPDATE BOOK
    private void updateBook() {

        if (!validateForm()) {
            return;
        }

        String oldIsbn = JOptionPane.showInputDialog(
            this,
            "Enter the existing ISBN of the book you want to update:"
        );

        if (oldIsbn == null || oldIsbn.trim().isEmpty()) {
            return;
        }

        String checkSql = "SELECT COUNT(*) FROM books WHERE isbn = ?";

        String updateSql =
            "UPDATE books SET title = ?, author = ?, category_id = ?, " +
            "isbn = ?, total_copies = ?, rack_number = ? WHERE isbn = ?";

        CategoryItem category =
            (CategoryItem) cmbCategory.getSelectedItem();

        try (Connection con = Database.getConnection()) {

            // CHECK THAT EXACTLY ONE BOOK MATCHES
            try (PreparedStatement check = con.prepareStatement(checkSql)) {

                check.setString(1, oldIsbn.trim());

                try (ResultSet rs = check.executeQuery()) {
                    rs.next();

                    int count = rs.getInt(1);

                    if (count == 0) {
                        JOptionPane.showMessageDialog(
                            this,
                            "No book found with that ISBN."
                        );
                        return;
                    }

                    if (count > 1) {
                        JOptionPane.showMessageDialog(
                            this,
                            "Multiple books have this ISBN. Update cancelled."
                        );
                        return;
                    }
                }
            }

            // UPDATE BOOK DETAILS
            try (PreparedStatement ps = con.prepareStatement(updateSql)) {

                ps.setString(1, txtTitle.getText().trim());
                ps.setString(2, txtAuthor.getText().trim());
                ps.setInt(3, category.id);
                ps.setString(4, txtIsbn.getText().trim());
                ps.setInt(5, Integer.parseInt(txtCopies.getText().trim()));
                ps.setString(6, txtRack.getText().trim());
                ps.setString(7, oldIsbn.trim());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                    this,
                    "Book updated successfully!"
                );

                clearForm();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Unable to update book: " + e.getMessage()
            );
        }
    }

    // RESET FORM
    private void clearForm() {

        txtTitle.setText("");
        txtAuthor.setText("");
        txtIsbn.setText("");
        txtCopies.setText("");
        txtRack.setText("");

        if (cmbCategory.getItemCount() > 0) {
            cmbCategory.setSelectedIndex(0);
        }
    }
}
