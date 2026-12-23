package model;

/** A contact in the "Family" category. */
public class FamilyContact extends Contact {

    private static final long serialVersionUID = 1L;

    public FamilyContact(int id, String name, String phone, String email) {
        super(id, name, phone, email);
    }

    @Override
    public String getCategory() {
        return "Family";
    }
}
