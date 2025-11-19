package mapper;

import model.Organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrganizationMapper {


    public static Organization mapRow(ResultSet rs) throws SQLException {
        Organization org = new Organization();
        org.setId(rs.getInt("id"));
        org.setName(rs.getString("name"));
        org.setEmail(rs.getString("email"));
        org.setDescription(rs.getString("description"));
        return org;
    }

    public static List<Organization> mapRows(ResultSet rs) throws SQLException {

        List<Organization> list = new ArrayList<>();

        while (rs.next()) {
            list.add(mapRow(rs));
        }
        return list;
    }
}
