package queries;

public class UserQuery {

    public static final String INSERT =
        "INSERT INTO users(username,email,password_hash, role, organization_Id,created_by) VALUES(?,?,?,?,?,?)";

    public static final String LOGIN =
        "SELECT * FROM users WHERE email=? AND password_hash=?";

    public static final String FIND_BY_ID =
        "SELECT * FROM users WHERE user_id=?";
    
    public static final String FIND_BY_EMAIL =
    	"SELECT * FROM users WHERE email = ?";
    
    public static final String FIND_ALL =
    	    "SELECT u.user_id, u.username, u.email, u.password_hash, u.created_at, u.role, " +
    	    "u.created_by, u.organization_id, o.description AS org_description " + "FROM users u " +
    	    "LEFT JOIN organizations o ON u.organization_id = o.id " + "ORDER BY u.username";
    		
    public static final String FIND_BY_ORGANIZATION =
    		"SELECT * FROM users WHERE organization_id = ? AND created_by = ?";

    public static final String DELETE_BY_ID =
        "DELETE FROM users WHERE user_id = ?";
   
    public static final String DELETE_BY_EMAIL =
        "DELETE FROM users WHERE email = ?";

    public static final String DELETE_BY_ID_AND_ORG =
        "DELETE FROM users WHERE user_id = ? AND organization_id = ?";
    
    public static final String FIND_USERS_CREATED_BY =
    	    "SELECT * FROM users WHERE created_by = ? ORDER BY username";
    
}

