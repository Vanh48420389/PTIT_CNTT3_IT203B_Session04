import java.time.LocalDate;
import java.util.List;

public class Bai6 {

    public User1 updateProfile(User1 existingUser, UserProfile newProfile, List<User1> allUsers) {
        if (existingUser == null || newProfile == null) {
            return null;
        }

        if (newProfile.getDob() != null && newProfile.getDob().isAfter(LocalDate.now())) {
            return null;
        }

        String newEmail = newProfile.getEmail();
        if (newEmail != null && allUsers != null) {
            for (User1 u : allUsers) {
                if (!u.getId().equals(existingUser.getId()) && newEmail.equalsIgnoreCase(u.getEmail())) {
                    return null;
                }
            }
        }

        existingUser.setEmail(newProfile.getEmail());
        existingUser.setDob(newProfile.getDob());

        return existingUser;
    }
}

class User1 {
    private String id;
    private String email;
    private LocalDate dob;

    public User1(String id, String email, LocalDate dob) {
        this.id = id;
        this.email = email;
        this.dob = dob;
    }

    public String getId() { return id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
}

class UserProfile {
    private String email;
    private LocalDate dob;

    public UserProfile(String email, LocalDate dob) {
        this.email = email;
        this.dob = dob;
    }

    public String getEmail() { return email; }
    public LocalDate getDob() { return dob; }
}