package mapper;

import model.WorkSpace;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WorkspaceMapper {

    
    public static WorkSpace mapRow(ResultSet rs) throws SQLException {

        WorkSpace w = new WorkSpace();
        w.setWorkspaceId(rs.getInt("workspace_id"));
        w.setOwnerId(rs.getInt("owner_id"));
        w.setName(rs.getString("name"));

        if (rs.getTimestamp("created_at") != null) {
            w.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        }

        return w;
    }

  
    public static List<WorkSpace> mapRows(ResultSet rs) throws SQLException {

        List<WorkSpace> list = new ArrayList<>();
        while (rs.next()) {
            list.add(mapRow(rs));
        }
        return list;
    }
}
