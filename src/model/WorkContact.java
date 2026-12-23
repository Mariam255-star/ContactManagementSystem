package model;

/** A contact in the "Work" category. */
public class WorkContact extends Contact {

    private static final long serialVersionUID = 1L;

    public WorkContact(int id, String name, String phone, String email) {
        super(id, name, phone, email);
    }

    @Override
    public String getCategory() {
        return "Work";
    }
}
