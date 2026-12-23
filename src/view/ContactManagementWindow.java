package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** View: builds the window. It contains no program logic. */
public class ContactManagementWindow extends JFrame {

    // Input fields
    private JTextField txtName = new JTextField();
    private JTextField txtPhone = new JTextField();
    private JTextField txtEmail = new JTextField();

    private JComboBox<String> cmbCategory =
            new JComboBox<>(new String[]{
                "Family", "Friends", "Work", "Other"
            });

    // Search controls (the search types are filled in by the controller)
    private JTextField txtSearch = new JTextField(20);

    private JComboBox<String> cmbSearchType =
            new JComboBox<>();

    // Optional second condition for the search
    private JComboBox<String> cmbFilterCategory =
            new JComboBox<>(new String[]{
                "All", "Family", "Friends", "Work", "Other"
            });

    // Buttons
    private JButton btnAdd = new JButton("Add Contact");
    private JButton btnUpdate = new JButton("Update");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnClear = new JButton("Clear");
    private JButton btnSearch = new JButton("Search");

    private DefaultTableModel tableModel;
    private JTable tblContacts;

    public ContactManagementWindow() {

        // Window settings
        setTitle("Contact Management System");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // Title at the top
        JLabel title = new JLabel(
                "Contact Management System",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));
        add(title, BorderLayout.NORTH);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(15, 20, 20, 20));

        // Form: 4 rows of label and input
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Contact Information"));

        form.add(new JLabel("Name:"));
        form.add(txtName);

        form.add(new JLabel("Phone:"));
        form.add(txtPhone);

        form.add(new JLabel("Email:"));
        form.add(txtEmail);

        form.add(new JLabel("Category:"));
        form.add(cmbCategory);

        // Action buttons under the form
        JPanel buttons = new JPanel();
        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnClear);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        main.add(top, BorderLayout.NORTH);

        // Search bar
        JPanel search = new JPanel();
        search.setBorder(BorderFactory.createTitledBorder("Search Contacts"));

        search.add(txtSearch);
        search.add(cmbSearchType);
        search.add(new JLabel("Category:"));
        search.add(cmbFilterCategory);
        search.add(btnSearch);

        // Table of contacts; cells are read-only
        String[] columns = {
            "ID", "Name", "Phone", "Email", "Category"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblContacts = new JTable(tableModel);
        tblContacts.setRowHeight(25);

        // Search bar above the scrollable table
        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(search, BorderLayout.NORTH);
        center.add(new JScrollPane(tblContacts), BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);
    }

    public JTextField getTxtName() {
        return txtName;
    }

    public JTextField getTxtPhone() {
        return txtPhone;
    }

    public JTextField getTxtEmail() {
        return txtEmail;
    }

    public JComboBox<String> getCmbCategory() {
        return cmbCategory;
    }

    public JTextField getTxtSearch() {
        return txtSearch;
    }

    public JComboBox<String> getCmbSearchType() {
        return cmbSearchType;
    }

    public JComboBox<String> getCmbFilterCategory() {
        return cmbFilterCategory;
    }

    public JButton getBtnAdd() {
        return btnAdd;
    }

    public JButton getBtnUpdate() {
        return btnUpdate;
    }

    public JButton getBtnDelete() {
        return btnDelete;
    }

    public JButton getBtnClear() {
        return btnClear;
    }

    public JButton getBtnSearch() {
        return btnSearch;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JTable getTblContacts() {
        return tblContacts;
    }
}
