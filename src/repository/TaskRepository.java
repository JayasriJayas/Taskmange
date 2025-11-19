//
//package repository;
//
//import model.Task;
//import queries.TaskQuery;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//public class TaskRepository {
//
//    private final Connection conn;
//
//    public TaskRepository(Connection conn) {
//        this.conn = conn;
//    }
//
//    public boolean create(Task t) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(TaskQuery.INSERT);
//        ps.setInt(1, t.getProjectId());
//        ps.setInt(2, t.getCreatedBy());
//        ps.setString(3, t.getTitle());
//        ps.setString(4, t.getDescription());
//        ps.setString(5, t.getStatus());
//        ps.setString(6, t.getPriority());
//        ps.setObject(7, t.getDueDate());
//        return ps.executeUpdate() > 0;
//    }
//
//    public List<Task> findByProject(int projectId) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(TaskQuery.FIND_BY_PROJECT);
//        ps.setInt(1, projectId);
//        ResultSet rs = ps.executeQuery();
//
//        List<Task> list = new ArrayList<>();
//
//        while (rs.next()) {
//            Task t = new Task();
//            t.setTaskId(rs.getInt("task_id"));
//            t.setProjectId(rs.getInt("project_id"));
//            t.setCreatedBy(rs.getInt("created_by"));
//            t.setTitle(rs.getString("title"));
//            t.setDescription(rs.getString("description"));
//            t.setStatus(rs.getString("status"));
//            t.setPriority(rs.getString("priority"));
//
//            Date due = rs.getDate("due_date");
//            if (due != null) {
//            	t.setDueDate(due.toLocalDate());
//            }
//
//            Timestamp ts = rs.getTimestamp("created_at");
//            if (ts != null) {
//            	t.setCreatedAt(ts.toLocalDateTime());
//            }
//
//            list.add(t);
//        }
//        return list;
//    }
//
//    public Optional<Task> findById(int id) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(TaskQuery.FIND_BY_ID);
//        ps.setInt(1, id);
//        ResultSet rs = ps.executeQuery();
//
//        if (!rs.next()) {
//        	return Optional.empty();
//        }
//
//        Task t = new Task();
//        t.setTaskId(rs.getInt("task_id"));
//        t.setProjectId(rs.getInt("project_id"));
//        t.setCreatedBy(rs.getInt("created_by"));
//        t.setTitle(rs.getString("title"));
//        t.setDescription(rs.getString("description"));
//        t.setStatus(rs.getString("status"));
//        t.setPriority(rs.getString("priority"));
//
//        Date due = rs.getDate("due_date");
//        if (due != null) {
//        	t.setDueDate(due.toLocalDate());
//        }
//
//        Timestamp ts = rs.getTimestamp("created_at");
//        if (ts != null) {
//        	t.setCreatedAt(ts.toLocalDateTime());
//        }
//
//        return Optional.of(t);
//    }
//
//    public boolean update(Task t) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(TaskQuery.UPDATE);
//        ps.setString(1, t.getTitle());
//        ps.setString(2, t.getDescription());
//        ps.setString(3, t.getStatus());
//        ps.setString(4, t.getPriority());
//        ps.setObject(5, t.getDueDate());
//        ps.setInt(6, t.getTaskId());
//        return ps.executeUpdate() > 0;
//    }
//
//    public boolean deleteById(int taskId) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(TaskQuery.DELETE_BY_ID);
//        ps.setInt(1, taskId);
//        return ps.executeUpdate() > 0;
//    }
//
//    public boolean assignUser(int taskId, int userId) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(TaskQuery.ASSIGN_USER);
//        ps.setInt(1, taskId);
//        ps.setInt(2, userId);
//        return ps.executeUpdate() > 0;
//    }
//
//    public boolean removeAssignee(int taskId, int userId) throws SQLException {
//        PreparedStatement ps = conn.prepareStatement(TaskQuery.REMOVE_ASSIGNEE);
//        ps.setInt(1, taskId);
//        ps.setInt(2, userId);
//        return ps.executeUpdate() > 0;
//    }
//    
//    public List<Task> findTaskAssignedToUser(int userId) throws SQLException{
//    	  List<Task> list = new ArrayList<>();
//    	  PreparedStatement ps = conn.prepareStatement(TaskQuery.ASSIGN_USER);
//    	  ps.setInt(1, userId);
//    	  ResultSet rs = ps.executeQuery();
//    	  while (rs.next()) {
//    		  Task t = new Task();	
//    		  t.setTaskId(rs.getInt("task_id"));
//    		  t.setProjectId(rs.getInt("project_id"));
//    	      t.setTitle(rs.getString("title"));
//    	      t.setDescription(rs.getString("description"));
//              t.setStatus(rs.getString("status"));
//              list.add(t);
//    	  }
//    	  return list;
//    }
//}

package repository;

import model.Task;
import queries.TaskQuery;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import enums.TaskPriority;
import enums.TaskStatus;

public class TaskRepository {

    private final Connection conn;

    public TaskRepository(Connection conn) {
        this.conn = conn;
    }



    public boolean create(Task t) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.INSERT);
        ps.setInt(1, t.getProjectId());
        ps.setInt(2, t.getCreatedBy());
        ps.setString(3, t.getTitle());
        ps.setString(4, t.getDescription());
        ps.setString(5, t.getStatus().name()); // since using enum 
        ps.setString(6, t.getPriority().name());
        ps.setObject(7, t.getDueDate());
        return ps.executeUpdate() > 0;
    }
    
    public List<Task> findByProject(int projectId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.FIND_BY_PROJECT);
        ps.setInt(1, projectId);
        ResultSet rs = ps.executeQuery();

        List<Task> list = new ArrayList<>();

        while (rs.next()) {
            Task t = new Task();
            t.setTaskId(rs.getInt("task_id"));
            t.setProjectId(rs.getInt("project_id"));
            t.setCreatedBy(rs.getInt("created_by"));
            t.setTitle(rs.getString("title"));
            t.setDescription(rs.getString("description"));
            t.setStatus(TaskStatus.valueOf(rs.getString("status")));
            t.setPriority(TaskPriority.valueOf(rs.getString("priority")));

            Date due = rs.getDate("due_date");
            if (due != null) {
            	t.setDueDate(due.toLocalDate());
            }

            Timestamp ts = rs.getTimestamp("created_at");
            if (ts != null) {
            	t.setCreatedAt(ts.toLocalDateTime());
            }

            list.add(t);
        }
        return list;
    }

    public Optional<Task> findById(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.FIND_BY_ID);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (!rs.next()) {
        	return Optional.empty();
        }

        Task t = new Task();
        t.setTaskId(rs.getInt("task_id"));
        t.setProjectId(rs.getInt("project_id"));
        t.setCreatedBy(rs.getInt("created_by"));
        t.setTitle(rs.getString("title"));
        t.setDescription(rs.getString("description"));
        t.setStatus(TaskStatus.valueOf(rs.getString("status")));
        t.setPriority(TaskPriority.valueOf(rs.getString("priority")));

        Date due = rs.getDate("due_date");
        if (due != null) {
        	t.setDueDate(due.toLocalDate());
        }

        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) {
        	t.setCreatedAt(ts.toLocalDateTime());
        }

        return Optional.of(t);
    }

    public boolean update(Task t) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.UPDATE);
        ps.setString(1, t.getTitle());
        ps.setString(2, t.getDescription());
        ps.setString(3, t.getStatus().name());
        ps.setString(4, t.getPriority().name());
        ps.setObject(5, t.getDueDate());
        ps.setInt(6, t.getTaskId());
        return ps.executeUpdate() > 0;
    }

    public boolean deleteById(int taskId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.DELETE_BY_ID);
        ps.setInt(1, taskId);
        return ps.executeUpdate() > 0;
    }

    public boolean assignUser(int taskId, int userId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.ASSIGN_USER);
        ps.setInt(1, taskId);
        ps.setInt(2, userId);
        return ps.executeUpdate() > 0;
    }

    public boolean removeAssignee(int taskId, int userId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.REMOVE_ASSIGNEE);
        ps.setInt(1, taskId);
        ps.setInt(2, userId);
        return ps.executeUpdate() > 0;
    }
    
    public List<Task> findTaskAssignedToUser(int userId) throws SQLException{
    	  List<Task> list = new ArrayList<>();
    	  PreparedStatement ps = conn.prepareStatement(TaskQuery.ASSIGN_USER);
    	  ps.setInt(1, userId);
    	  ResultSet rs = ps.executeQuery();
    	  while (rs.next()) {
    		  Task t = new Task();	
    		  t.setTaskId(rs.getInt("task_id"));
    		  t.setProjectId(rs.getInt("project_id"));
    	      t.setTitle(rs.getString("title"));
    	      t.setDescription(rs.getString("description"));
    	      t.setStatus(TaskStatus.valueOf(rs.getString("status")));
              list.add(t);
    	  }
    	  return list;
    }
}
