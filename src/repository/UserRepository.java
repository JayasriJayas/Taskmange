//package repository;
//
//import model.User;
//import queries.UserQuery;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//import enums.Role;
//
//public class UserRepository {
//
//    private Connection conn;
//
//    public UserRepository(Connection conn) {
//        this.conn = conn;
//    }
//
//    public boolean createUser(User u) throws SQLException {
//        String sql = UserQuery.INSERT;
//        try (PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setString(1, u.getUsername());
//            ps.setString(2, u.getEmail());
//            ps.setString(3, u.getPasswordHash());
//            ps.setObject(4, u.getRole().name(),java.sql.Types.OTHER);
//            ps.setInt(5, u.getOrganizationId());
//            if (u.getCreatedBy() != null) {
//                ps.setInt(6, u.getCreatedBy());
//            } else {
//                ps.setNull(6, java.sql.Types.INTEGER);
//            }
//            return ps.executeUpdate() > 0;
//        }
//    }
//
//    public Optional<User> login(String email, String passwordHash) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(UserQuery.LOGIN);
//        ps.setString(1, email);
//        ps.setString(2, passwordHash);
//        ResultSet rs = ps.executeQuery();
//        if (rs.next()) {
//            return Optional.of(mapRow(rs));
//        }
//        return Optional.empty();
//    }
//
//    public Optional<User> findByEmail(String email) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_BY_EMAIL);
//        ps.setString(1, email);
//        ResultSet rs = ps.executeQuery();
//        if (rs.next()) {
//            return Optional.of(mapRow(rs));
//        }
//        return Optional.empty();
//    }
//
//    public List<User> findAll() throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_ALL);
//        ResultSet rs = ps.executeQuery();
//        List<User> list = new ArrayList<>();
//        while (rs.next()) {
//            list.add(mapRow(rs));
//        }
//        return list;
//    }
//
//    public List<User> findByOrganization(int organizationId,int createdBy) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_BY_ORGANIZATION);
//        ps.setInt(1, organizationId);
//        ps.setInt(2, createdBy);
//        ResultSet rs = ps.executeQuery();
//        
//        List<User> list = new ArrayList<>();
//        while (rs.next()) {
//            list.add(mapRow(rs));
//        }
//        return list;
//    }
//
//    public boolean deleteUser(int userId) throws SQLException {
//        try (PreparedStatement ps = conn.prepareStatement(UserQuery.DELETE_BY_ID)) {
//            ps.setInt(1, userId);
//            return ps.executeUpdate() > 0;
//        }
//    }
//
//    public boolean deleteByEmail(String email) throws SQLException {
//        try (PreparedStatement ps = conn.prepareStatement(UserQuery.DELETE_BY_EMAIL)) {
//            ps.setString(1, email);
//            return ps.executeUpdate() > 0;
//        }
//    }
//
//    public boolean deleteUserInOrg(int userId, int orgId) throws SQLException {
//        try (PreparedStatement ps = conn.prepareStatement(UserQuery.DELETE_BY_ID_AND_ORG)) {
//            ps.setInt(1, userId);
//            ps.setInt(2, orgId);
//            return ps.executeUpdate() > 0;
//        }
//    }
//    
//    public List<User> findUsersCreatedBy(int creatorId) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_USERS_CREATED_BY);
//        ps.setInt(1, creatorId);
//        ResultSet rs = ps.executeQuery();
//
//        List<User> list = new ArrayList<>();
//        while (rs.next()) {
//            list.add(mapRow(rs));
//        }
//        return list;
//    }

//    private User mapRow(ResultSet rs) throws SQLException {
//        User u = new User();
//        u.setUserId(rs.getInt("user_id"));
//        u.setUsername(rs.getString("username"));
//        u.setEmail(rs.getString("email"));
//        u.setPasswordHash(rs.getString("password_hash"));
//
//        Timestamp ts = rs.getTimestamp("created_at");
//        if (ts != null) {
//        	u.setCreatedAt(ts.toLocalDateTime());
//        }
//
//        String roleStr = rs.getString("role");
//        if (roleStr != null) {
//            try {
//                u.setRole(Role.valueOf(roleStr));
//            } 
//            catch (IllegalArgumentException ex) {
//                u.setRole(Role.USER);
//            }
//        } 
//        else {
//            u.setRole(Role.USER);
//        }
//
//        Object createdByObj = rs.getObject("created_by");
//        if (createdByObj != null) {
//        	u.setCreatedBy(((Number) createdByObj).intValue());
//        }
//
//        Object orgObj = rs.getObject("organization_id");
//        if (orgObj != null) {
//        	u.setOrganizationId(((Number) orgObj).intValue());
//        }
//        return u;
//    }
//}


package repository;

import mapper.UserMapper;
import model.User;
import queries.UserQuery;
import enums.Role;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {

    private final Connection conn;

    public UserRepository(Connection conn) {
        this.conn = conn;
    }

    public boolean createUser(User u) throws SQLException {

        String sql = UserQuery.INSERT;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPasswordHash());
            ps.setObject(4, u.getRole().name(), Types.OTHER);
            ps.setInt(5, u.getOrganizationId());

            if (u.getCreatedBy() != null) {
                ps.setInt(6, u.getCreatedBy());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            return ps.executeUpdate() > 0;
        }
    }

    public Optional<User> login(String email, String passwordHash) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(UserQuery.LOGIN)) {

            ps.setString(1, email);
            ps.setString(2, passwordHash);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(UserMapper.mapRow(rs));
            }
        }

        return Optional.empty();
    }

  
    public Optional<User> findByEmail(String email) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_BY_EMAIL)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(UserMapper.mapRow(rs));
            }
        }

        return Optional.empty();
    }

    public List<User> findAll() throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_ALL)) {

            ResultSet rs = ps.executeQuery();
            return UserMapper.mapRows(rs);   // CLEAN ✔
        }
    }

    public List<User> findByOrganization(int organizationId, int createdBy) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_BY_ORGANIZATION)) {

            ps.setInt(1, organizationId);
            ps.setInt(2, createdBy);

            ResultSet rs = ps.executeQuery();
            return UserMapper.mapRows(rs);
        }
    }

    public boolean deleteUser(int userId) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(UserQuery.DELETE_BY_ID)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        }
    }


    public boolean deleteByEmail(String email) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(UserQuery.DELETE_BY_EMAIL)) {

            ps.setString(1, email);
            return ps.executeUpdate() > 0;
        }
    }


    public boolean deleteUserInOrg(int userId, int orgId) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(UserQuery.DELETE_BY_ID_AND_ORG)) {

            ps.setInt(1, userId);
            ps.setInt(2, orgId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<User> findUsersCreatedBy(int creatorId) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_USERS_CREATED_BY)) {

            ps.setInt(1, creatorId);
            ResultSet rs = ps.executeQuery();

            return UserMapper.mapRows(rs);
        }
    }
}

