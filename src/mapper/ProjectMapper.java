package mapper;

import model.Project;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProjectMapper {

  
    public static Project mapRow(ResultSet rs) throws SQLException {

        Project p = new Project();
        p.setProjectId(rs.getInt("project_id"));
        p.setWorkspaceId(rs.getInt("workspace_id"));
        p.setName(rs.getString("name"));

        if (rs.getTimestamp("created_at") != null) {
            p.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        }

        return p;
    }

    public static List<Project> mapRows(ResultSet rs) throws SQLException {

        List<Project> list = new ArrayList<>();
        while (rs.next()) {
            list.add(mapRow(rs));
        }
        return list;
    }
}
