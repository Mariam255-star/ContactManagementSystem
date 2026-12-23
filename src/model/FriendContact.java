package model;

/** A contact in the "Friends" category. */
public class FriendContact extends Contact {

    private static final long serialVersionUID = 1L;

    public FriendContact(int id, String name, String phone, String email) {
        super(id, name, phone, email);
    }

    @Override
    public String getCategory() {
        return "Friends";
    }
}
