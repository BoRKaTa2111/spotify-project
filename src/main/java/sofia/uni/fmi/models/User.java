package sofia.uni.fmi.models;

import java.util.UUID;

public class User {

    private final UUID id;
    private String email;
    private String password;

    public User(String email, String password) {
        this.id = UUID.randomUUID();
        this.email = email;
        this.password = password;
    }

    public User(String id, String email, String password) {
        this.id = UUID.fromString(id);
        this.email = email;
        this.password = password;
    }

    public String getId() {
        return id.toString();
    }

    public String getEmail() {
        return email;
    }
}
