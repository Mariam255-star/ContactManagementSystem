package controller;

import filter.AllContacts;
import filter.CategoryFilter;
import filter.ContactFilter;
import filter.NameFilter;
import filter.PhoneFilter;
import java.io.UncheckedIOException;
import java.util.List;
import javax.swing.JOptionPane;
import model.Contact;
import observer.ConsoleContactObserver;
import observer.ContactObserver;
import singleton.ContactManager;
import util.ContactValidator;
import view.ContactManagementWindow;

/**
 * Controller: handles user actions. It is also an Observer, so the table
 * refreshes automatically whenever the contacts change.
 */
public class ContactController implements ContactObserver {

    private final ContactManagementWindow view;
    private final ContactManager manager = ContactManager.getInstance();

    public ContactController(ContactManagementWindow view) {
        this.view = view;

        view.getCmbSearchType().addItem("Name");
        view.getCmbSearchType().addItem("Phone");

        // Register the observers.
        manager.addObserver(this);
        manager.addObserver(new ConsoleContactObserver());

        // Connect the buttons to their actions.
        view.getBtnAdd().addActionListener(e -> addContact());
        view.getBtnUpdate().addActionListener(e -> updateContact());
        view.getBtnDelete().addActionListener(e -> deleteContact());
        view.getBtnClear().addActionListener(e -> clearFields());
        view.getBtnSearch().addActionListener(e -> searchContacts());

        // Selecting a row loads it into the form.
        view.getTblContacts().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedContact();
            }
        });

        refreshTable();
    }

    // ----- Observer methods -----

    @Override
    public void onContactAdded(Contact contact) {
        refreshTable();
    }

    @Override
    public void onContactUpdated(Contact contact) {
        refreshTable();
    }

    @Override
    public void onContactDeleted(int contactId) {
        refreshTable();
    }

    // ----- User actions -----

    private void addContact() {
        String name = view.getTxtName().getText().trim();
        String phone = view.getTxtPhone().getText().trim();
        String email = view.getTxtEmail().getText().trim();

        if (!isValid(name, phone, email, 0)) { // 0: no existing ID to ignore
            return;
        }
        try {
            manager.addContact(name, phone, email, selectedCategory());
            clearFields();
            showMessage("Contact added successfully!");
        } catch (UncheckedIOException e) {
            showMessage(e.getMessage());
        }
    }

    private void updateContact() {
        int id = selectedId();
        if (id == -1) {
            showMessage("Please select a contact first!");
            return;
        }
        String name = view.getTxtName().getText().trim();
        String phone = view.getTxtPhone().getText().trim();
        String email = view.getTxtEmail().getText().trim();

        if (!isValid(name, phone, email, id)) {
            return;
        }
        try {
            manager.updateContact(id, name, phone, email, selectedCategory());
            clearFields();
            showMessage("Contact updated successfully!");
        } catch (UncheckedIOException e) {
            showMessage(e.getMessage());
        }
    }

    private void deleteContact() {
        int id = selectedId();
        if (id == -1) {
            showMessage("Please select a contact first!");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(view,
                "Are you sure you want to delete this contact?",
                "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            manager.deleteContact(id);
            clearFields();
            showMessage("Contact deleted successfully!");
        } catch (UncheckedIOException e) {
            showMessage(e.getMessage());
        }
    }

    private void searchContacts() {
        String keyword = view.getTxtSearch().getText().trim();
        String category = view.getCmbFilterCategory().getSelectedItem().toString();

        // Start with everything, then wrap one decorator for each condition.
        ContactFilter filter = new AllContacts();
        if (!category.equals("All")) {
            filter = new CategoryFilter(filter, category);
        }
        if (!keyword.isEmpty()) {
            if (view.getCmbSearchType().getSelectedItem().equals("Phone")) {
                filter = new PhoneFilter(filter, keyword);
            } else {
                filter = new NameFilter(filter, keyword);
            }
        }

        List<Contact> results = filter.apply(manager.getAllContacts());
        showContacts(results);

        if (results.isEmpty()) {
            showMessage("No contacts found!");
        }
    }

    // ----- Helper methods -----

    /** Validates the input and shows the reason when it is rejected. */
    private boolean isValid(String name, String phone, String email, int id) {
        String error = ContactValidator.validate(name, phone, email);
        if (error == null && manager.isPhoneUsed(phone, id)) {
            error = "Another contact already uses this phone number.";
        }
        if (error != null) {
            showMessage(error);
        }
        return error == null;
    }

    private String selectedCategory() {
        return view.getCmbCategory().getSelectedItem().toString();
    }

    /** ID of the selected row, or -1 when nothing is selected. */
    private int selectedId() {
        int row = view.getTblContacts().getSelectedRow();
        return row == -1 ? -1 : (int) view.getTblContacts().getValueAt(row, 0);
    }

    private void loadSelectedContact() {
        int row = view.getTblContacts().getSelectedRow();
        if (row == -1) {
            return;
        }
        view.getTxtName().setText(view.getTblContacts().getValueAt(row, 1).toString());
        view.getTxtPhone().setText(view.getTblContacts().getValueAt(row, 2).toString());
        view.getTxtEmail().setText(view.getTblContacts().getValueAt(row, 3).toString());
        view.getCmbCategory().setSelectedItem(view.getTblContacts().getValueAt(row, 4));
    }

    private void refreshTable() {
        showContacts(manager.getAllContacts());
    }

    private void showContacts(List<Contact> contacts) {
        view.getTableModel().setRowCount(0);
        for (Contact c : contacts) {
            view.getTableModel().addRow(new Object[]{
                c.getId(), c.getName(), c.getPhone(), c.getEmail(), c.getCategory()
            });
        }
    }

    private void clearFields() {
        view.getTxtName().setText("");
        view.getTxtPhone().setText("");
        view.getTxtEmail().setText("");
        view.getTxtSearch().setText("");
        view.getCmbFilterCategory().setSelectedIndex(0);
        view.getCmbCategory().setSelectedIndex(0);
        view.getTblContacts().clearSelection();
        refreshTable();
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(view, message);
    }
}
