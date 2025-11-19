//package model;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//public class Task {
//	 private int taskId;
//	 private int projectId;
//	 private String title;
//	 private String description;
//	 private String status;   
//	 private String priority; 
//	 private LocalDate dueDate;
//	 private LocalDateTime createdAt;
//	 private int createdBy;
//	 
//	 public Task() {}
//	    
//	 public Task(int taskId,int projectId,String title,String description,String status,String priority,LocalDate dueDate,LocalDateTime createdAt,int createdBy) {
//	     this.taskId = taskId;
//	     this.projectId = projectId;
//	     this.title = title;
//	     this.description = description;
//	     this.status = status;
//	     this.priority = priority;
//	     this.dueDate = dueDate;
//	     this.createdAt = createdAt;
//	     this.createdBy = createdBy;
//	 }
//	 
//	 public int getTaskId() {
//		 return taskId;
//	 }
//	 public void setTaskId(int taskId) {
//		 this.taskId = taskId;
//	 }
//	 
//	 public int getProjectId() {
//		 return projectId;
//	 }
//	 public void setProjectId(int projectId) {
//		 this.projectId = projectId;
//	 }
//	 
//	 public String getTitle() {
//		 return title;
//	 }
//	 public void setTitle(String title) {
//		 this.title = title;
//	 }
//	 
//	 public String getDescription() {
//		 return description;
//	 }
//	 public void setDescription(String description) {
//		 this.description = description;
//	 }
//	 
//	 public String getStatus() {
//		 return status;
//	 }
//	 public void setStatus(String status) {
//		 this.status = status;
//	 }
//	 
//	 public String getPriority() {
//		 return priority;
//	 }
//	 public void setPriority(String priority) {
//		 this.priority = priority;
//	 }
//	 
//	 public LocalDate getDueDate() {
//		 return dueDate;
//	 }
//	 public void setDueDate(LocalDate dueDate) {
//		 this.dueDate = dueDate;
//	 }
//	 
//	 public LocalDateTime getCreatedAt() {
//		 return createdAt;
//	 }
//	 public void setCreatedAt(LocalDateTime createdAt) {
//		 this.createdAt = createdAt;
//	 }
//	 
//	 public int getCreatedBy() {
//		 return createdBy;
//	 }
//	 public void setCreatedBy(int createdBy) {
//		 this.createdBy = createdBy;
//	 }
//	     
//}

package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import enums.TaskPriority;
import enums.TaskStatus;

public class Task {
	 private int taskId;
	 private int projectId;
	 private String title;
	 private String description;
	 private TaskStatus status;   
	 private TaskPriority priority; 
	 private LocalDate dueDate;
	 private LocalDateTime createdAt;
	 private int createdBy;
	 
	 public Task() {}
	    
	 public Task(int taskId,int projectId,String title,String description,TaskStatus status,TaskPriority priority,LocalDate dueDate,LocalDateTime createdAt,int createdBy) {
	     this.taskId = taskId;
	     this.projectId = projectId;
	     this.title = title;
	     this.description = description;
	     this.status = status;
	     this.priority = priority;
	     this.dueDate = dueDate;
	     this.createdAt = createdAt;
	     this.createdBy = createdBy;
	 }
	 
	 public int getTaskId() {
		 return taskId;
	 }
	 public void setTaskId(int taskId) {
		 this.taskId = taskId;
	 }
	 
	 public int getProjectId() {
		 return projectId;
	 }
	 public void setProjectId(int projectId) {
		 this.projectId = projectId;
	 }
	 
	 public String getTitle() {
		 return title;
	 }
	 public void setTitle(String title) {
		 this.title = title;
	 }
	 
	 public String getDescription() {
		 return description;
	 }
	 public void setDescription(String description) {
		 this.description = description;
	 }
	 
	 public TaskStatus getStatus() {
		 return status;
	 }
	 public void setStatus(TaskStatus status) {
		 this.status = status;
	 }
	 
	 public TaskPriority getPriority() {
		 return priority;
	 }
	 public void setPriority(TaskPriority priority) {
		 this.priority = priority;
	 }
	 
	 public LocalDate getDueDate() {
		 return dueDate;
	 }
	 public void setDueDate(LocalDate dueDate) {
		 this.dueDate = dueDate;
	 }
	 
	 public LocalDateTime getCreatedAt() {
		 return createdAt;
	 }
	 public void setCreatedAt(LocalDateTime createdAt) {
		 this.createdAt = createdAt;
	 }
	 
	 public int getCreatedBy() {
		 return createdBy;
	 }
	 public void setCreatedBy(int createdBy) {
		 this.createdBy = createdBy;
	 }
	     
}

