//package repository;
//
//import model.Project;
//
//import queries.ProjectQuery;
//
//import java.sql.Connection;
//import java.sql.SQLException;
//import java.sql.ResultSet;
//import java.sql.PreparedStatement;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//public class ProjectRepository {
//
//    private Connection conn;
//
//    public ProjectRepository(Connection conn) {
//        this.conn = conn;
//    }
//
//    public boolean createProject(Project project) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(ProjectQuery.INSERT);
//        ps.setInt(1, project.getWorkspaceId());
//        ps.setString(2, project.getName());
//        return ps.executeUpdate() > 0;
//    }
//
//    public List<Project> findByWorkspace(int workspaceId) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(ProjectQuery.FIND_BY_WORKSPACE);
//        ps.setInt(1, workspaceId);
//        ResultSet rs = ps.executeQuery();
//
//        List<Project> list = new ArrayList<>();
//        while(rs.next()) list.add(mapRow(rs));
//        return list;
//    }
//
//    public Optional<Project> findByName(String name) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(ProjectQuery.FIND_BY_NAME);
//        ps.setString(1, name);
//        ResultSet rs = ps.executeQuery();
//
//        if(rs.next()) return Optional.of(mapRow(rs));
//        return Optional.empty();
//    }
//    
//    public boolean delete(String name) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(ProjectQuery.DELETE);
//        ps.setString(1, name);
//        int rows = ps.executeUpdate();
//        return rows > 0;
//    }
//
//    private Project mapRow(ResultSet rs) throws SQLException {
//        Project p = new Project();
//        p.setProjectId(rs.getInt("project_id"));
//        p.setWorkspaceId(rs.getInt("workspace_id"));
//        p.setName(rs.getString("name"));
//        p.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
//        return p;
//    }
//
//}


package repository;

import mapper.ProjectMapper;
import model.Project;
import queries.ProjectQuery;

import java.sql.*;
import java.util.List;
import java.util.Optional;

public class ProjectRepository {

    private final Connection conn;

    public ProjectRepository(Connection conn) {
        this.conn = conn;
    }
    public boolean createProject(Project project) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(ProjectQuery.INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, project.getWorkspaceId());
            ps.setString(2, project.getName());

            int rows = ps.executeUpdate();
            if (rows == 0) return false;

            // Get generated project_id
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                project.setProjectId(rs.getInt(1));
            }
            return true;
        }
    }

    public List<Project> findByWorkspace(int workspaceId) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(ProjectQuery.FIND_BY_WORKSPACE)) {

            ps.setInt(1, workspaceId);
            ResultSet rs = ps.executeQuery();

            return ProjectMapper.mapRows(rs);
        }
    }

 
    public Optional<Project> findByName(String name) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(ProjectQuery.FIND_BY_NAME)) {

            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(ProjectMapper.mapRow(rs));
            }
            return Optional.empty();
        }
    }

   
    public boolean delete(String name) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(ProjectQuery.DELETE)) {

            ps.setString(1, name);
            return ps.executeUpdate() > 0;
        }
    }
}

