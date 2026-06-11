package motorph;

import java.util.ArrayList;
import java.util.List;

public class Role {

    // Attributes
    private int roleID;
    private String roleName;
    private List<String> permissions;

    // Constructor
    public Role(int roleID, String roleName) {
        this.roleID = roleID;
        this.roleName = roleName;
        this.permissions = new ArrayList<>();
    }

    // Methods
    public boolean hasPermission(String action) {
        boolean result = permissions.contains(action);
        System.out.println("Role '" + roleName + "' has permission '" + action + "': " + result);
        return result;
    }

    public List<String> getPermissions() {
        System.out.println("Permissions for " + roleName + ": " + permissions);
        return permissions;
    }

    public void assignRole(String permission) {
        if (!permissions.contains(permission)) {
            permissions.add(permission);
            System.out.println("Permission '" + permission + "' assigned to role: " + roleName);
        } else {
            System.out.println("Permission '" + permission + "' already exists in role: " + roleName);
        }
    }

    // Getters
    public int getRoleID()     { return roleID; }
    public String getRoleName() { return roleName; }
}
