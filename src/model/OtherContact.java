package model;

/** A contact in the "Other" category. */
public class OtherContact extends Contact {

    private static final long serialVersionUID = 1L;

    public OtherContact(int id, String name, String phone, String email) {
        super(id, name, phone, email);
    }

    @Override
    public String getCategory() {
        return "Other";
    }
}
