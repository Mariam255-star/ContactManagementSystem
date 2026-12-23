package contactmanagementsystem;

import controller.ContactController;
import java.io.UncheckedIOException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import view.ContactManagementWindow;

/** Entry point: creates the window and connects it to its controller. */
public class ContactManagementSystem {

    public static void main(String[] args) {
        // Swing components must be created on the Event Dispatch Thread.
        SwingUtilities.invokeLater(() -> {
            ContactManagementWindow window = new ContactManagementWindow();
            try {
                new ContactController(window);
                window.setVisible(true);
            } catch (UncheckedIOException e) {
                // Stop here so that an unreadable data file is never overwritten.
                JOptionPane.showMessageDialog(null, e.getMessage());
                window.dispose();
            }
        });
    }
}
