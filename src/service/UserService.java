package service;

import model.User;
import repository.UserRepository;
import validator.UserValidator;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import enums.Role;

public class UserService {

    private final UserRepository userRepository;
    private final UserValidator userValidator;

    public UserService(UserRepository userRepository, UserValidator userValidator) {
        this.userRepository = userRepository;
        this.userValidator = userValidator;
    }

    public boolean register(User creator, String username, String email, String password, Role role, Integer orgId) throws SQLException {
        userValidator.validateNewUser(username, email, password);

        if (role == Role.GLOBAL_ADMIN && creator == null && (orgId == null || orgId == 0)) {
            throw new IllegalArgumentException("Organization ID must be provided for first Global Admin");
        }

        User u = new User();
        u.setUsername(username);
        u.setEmail(email);
        u.setPasswordHash(userValidator.hashPassword(password));
        u.setRole(role);

        if (creator != null) {
            u.setCreatedBy(creator.getUserId());
            u.setOrganizationId(orgId);
        } 
        else {
            u.setCreatedBy(null);
            u.setOrganizationId(orgId); 
        }

        return userRepository.createUser(u);
    }

    public Optional<User> login(String email, String plainPassword) throws SQLException {
        userValidator.validateLoginFields(email, plainPassword);
        String hashed = userValidator.hashPassword(plainPassword);
        return userRepository.login(email, hashed);
    }

    public List<User> listAllUsers(User requester) throws SQLException {
    	if (requester == null) {
    	    throw new IllegalArgumentException("Requester cannot be null");
    	}
    	 
    	Role role = requester.getRole();
        if (role == Role.GLOBAL_ADMIN) {
            return userRepository.findUsersCreatedBy(requester.getUserId());
        } 
        else if(role == Role.ADMIN) {
            return userRepository.findByOrganization(requester.getOrganizationId(),requester.getUserId());
        } 
        else {
            throw new IllegalArgumentException("Unauthorized access.");
        }
    }

    public List<User> getUsersByOrganization(int orgId,int userId) throws SQLException {
        return userRepository.findByOrganization(orgId,userId);
    }

    public boolean deleteUser(int id) {
        try {
            return userRepository.deleteUser(id);
        } 
        catch (SQLException e) {
            return false;
        }
    }

    public boolean deleteUserByEmail(String email) throws SQLException {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isEmpty()) {
        	return false;
        }
        return userRepository.deleteByEmail(email);
    }

    public boolean deleteUserInOrg(int userId, int orgId) {
        try {
            return userRepository.deleteUserInOrg(userId, orgId);
        } 
        catch (SQLException e) {
            return false;
        }
    }
    
    public Optional<User> findByEmail(String email) throws SQLException {
        return userRepository.findByEmail(email);
    }
    
    public List<User> getUsersCreatedBy(User admin) throws SQLException {
        return userRepository.findUsersCreatedBy(admin.getUserId());
    }	

    public boolean createUser(User creator, String username, String email, String password, Integer orgId) throws SQLException {
        if (creator == null) {
            if (orgId == null) {
                throw new IllegalArgumentException("Organization ID must be provided for the first Global Admin");
            }
            return register(null, username, email, password, Role.GLOBAL_ADMIN, orgId);
        }

        if (creator.isGlobalAdmin() || creator.isAdmin()) {
            if (orgId == null) {
                orgId = creator.getOrganizationId();
            }
            return register(creator, username, email, password, Role.USER, orgId);
        }

        throw new IllegalArgumentException("Only Global Admin or Admin can create new users");
    }

    public boolean createAdmin(User creator, String username, String email, String password, Integer orgId) throws SQLException {
        if (creator == null || !creator.isGlobalAdmin()) {
            throw new IllegalArgumentException("Only Global Admin can create Admin users");
        }
        if (orgId == null) {
            throw new IllegalArgumentException("Organization ID is required to create Admin");
        }
        return register(creator, username, email, password, Role.ADMIN, orgId);
    }
}
