import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Bai6Test {

    private Bai6 profileUpdater;
    private User1 existingUser;
    private User1 otherUser;
    private List<User1> allUsers;

    @BeforeEach
    public void setUp() {
        profileUpdater = new Bai6();
        existingUser = new User1("ID_01", "vietanh@ptit.edu.vn", LocalDate.of(2004, 1, 1));
        otherUser = new User1("ID_02", "nguoidung_khac@gmail.com", LocalDate.of(2000, 5, 5));
        allUsers = new ArrayList<>(Arrays.asList(existingUser, otherUser));
    }

    @Test
    public void testUpdateProfile_ValidData_ReturnsUpdatedUser() {
        UserProfile newProfile = new UserProfile("vietanh_new@ptit.edu.vn", LocalDate.of(2004, 2, 2));
        User1 result = profileUpdater.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(result);
        assertEquals("vietanh_new@ptit.edu.vn", result.getEmail());
    }

    @Test
    public void testUpdateProfile_FutureDob_ReturnsNull() {
        UserProfile newProfile = new UserProfile("vietanh_new@ptit.edu.vn", LocalDate.now().plusDays(1));
        User1 result = profileUpdater.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
    }

    @Test
    public void testUpdateProfile_DuplicateEmailWithOtherUser_ReturnsNull() {
        UserProfile newProfile = new UserProfile("nguoidung_khac@gmail.com", LocalDate.of(2004, 1, 1));
        User1 result = profileUpdater.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
    }

    @Test
    public void testUpdateProfile_SameEmailAsCurrent_ReturnsUpdatedUser() {
        UserProfile newProfile = new UserProfile("vietanh@ptit.edu.vn", LocalDate.of(2005, 12, 12));
        User1 result = profileUpdater.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(result);
        assertEquals(LocalDate.of(2005, 12, 12), result.getDob());
    }

    @Test
    public void testUpdateProfile_EmptyUserList_ReturnsUpdatedUser() {
        UserProfile newProfile = new UserProfile("vietanh_pro@gmail.com", LocalDate.of(2004, 1, 1));
        List<User1> emptyList = new ArrayList<>();
        User1 result = profileUpdater.updateProfile(existingUser, newProfile, emptyList);

        assertNotNull(result);
    }

    @Test
    public void testUpdateProfile_DuplicateEmailAndFutureDob_ReturnsNull() {
        UserProfile newProfile = new UserProfile("nguoidung_khac@gmail.com", LocalDate.now().plusDays(10));
        User1 result = profileUpdater.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
    }
}