package service;

import model.Task;
import repository.TaskRepository;
import validator.TaskValidator;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class TaskService {

    private final TaskRepository taskRepo;
    private final TaskValidator validator;

    public TaskService(TaskRepository tr, TaskValidator v) {
        this.taskRepo = tr;
        this.validator = v;
    }

    public boolean create(Task task) throws SQLException {
        validator.validate(task);
        return taskRepo.create(task);
    }

    public List<Task> listByProject(int projectId) throws SQLException {
        return taskRepo.findByProject(projectId);
    }

    public Optional<Task> findById(int taskId) throws SQLException {
        return taskRepo.findById(taskId);
    }

    public boolean update(Task task) throws SQLException {
        validator.validate(task);
        return taskRepo.update(task);
    }

    public boolean delete(int id) throws SQLException {
        return taskRepo.deleteById(id);
    }

    public boolean assignTask(int taskId, int userId) throws SQLException {
        return taskRepo.assignUser(taskId, userId);
    }

    public boolean removeAssignee(int taskId, int userId) throws SQLException {
        return taskRepo.removeAssignee(taskId, userId);
    }
    
    public List<Task> getTasksAssignedToUser(int userId) throws SQLException {
        return taskRepo.findTaskAssignedToUser(userId);
    }

}
