import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Bai5Test {

    private Bai5 accessControl;
    private User adminUser;
    private User modUser;
    private User normalUser;

    @BeforeEach
    public void setUp() {
        accessControl = new Bai5();

        adminUser = new User("admin_01", Role.ADMIN);
        modUser = new User("mod_01", Role.MODERATOR);
        normalUser = new User("user_01", Role.USER);
    }

    @AfterEach
    public void tearDown() {
        accessControl = null;
        adminUser = null;
        modUser = null;
        normalUser = null;
    }

    @Test
    public void testAdminPermissions() {
        assertAll(" ADMIN",
                () -> assertTrue(accessControl.canPerformAction(adminUser, Action.DELETE_USER), "ADMIN có quyền xóa"),
                () -> assertTrue(accessControl.canPerformAction(adminUser, Action.LOCK_USER), "ADMIN có quyền khóa"),
                () -> assertTrue(accessControl.canPerformAction(adminUser, Action.VIEW_PROFILE), "ADMIN có quyền xem")
        );
    }

    @Test
    public void testModeratorPermissions() {
        assertAll(" MODERATOR",
                () -> assertFalse(accessControl.canPerformAction(modUser, Action.DELETE_USER), "MODERATOR KHÔNG có quyền xóa"),
                () -> assertTrue(accessControl.canPerformAction(modUser, Action.LOCK_USER), "MODERATOR có quyền khóa"),
                () -> assertTrue(accessControl.canPerformAction(modUser, Action.VIEW_PROFILE), "MODERATOR có quyền xem")
        );
    }

    @Test
    public void testUserPermissions() {
        assertAll(" USER",
                () -> assertFalse(accessControl.canPerformAction(normalUser, Action.DELETE_USER), "USER KHÔNG có quyền xóa"),
                () -> assertFalse(accessControl.canPerformAction(normalUser, Action.LOCK_USER), "USER KHÔNG có quyền khóa"),
                () -> assertTrue(accessControl.canPerformAction(normalUser, Action.VIEW_PROFILE), "USER có quyền xem")
        );
    }
}