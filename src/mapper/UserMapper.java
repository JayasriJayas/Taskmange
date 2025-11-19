package mapper;

import model.User;
import enums.Role;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class UserMapper {

    public static User mapRow(ResultSet rs) throws SQLException {

        User u = new User();

        u.setUserId(rs.getInt("user_id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash"));

        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) {
            u.setCreatedAt(ts.toLocalDateTime());
        }

        // role
        String roleStr = rs.getString("role");
        if (roleStr != null) {
            try {
                u.setRole(Role.valueOf(roleStr));
            } catch (IllegalArgumentException ex) {
                u.setRole(Role.USER);
            }
        } else {
            u.setRole(Role.USER);
        }

        // created_by
        Object createdByObj = rs.getObject("created_by");
        if (createdByObj != null) {
            u.setCreatedBy(((Number) createdByObj).intValue());
        }

        // org id
        Object orgObj = rs.getObject("organization_id");
        if (orgObj != null) {
            u.setOrganizationId(((Number) orgObj).intValue());
        }

        return u;
    }


    public static List<User> mapRows(ResultSet rs) throws SQLException {

        List<User> users = new ArrayList<>();

        while (rs.next()) {
            users.add(mapRow(rs));
        }

        return users;
    }
}
