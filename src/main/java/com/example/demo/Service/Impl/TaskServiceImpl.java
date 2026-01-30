package com.example.demo.Service.Impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.Service.TaskService;
import com.example.demo.dto.TaskDto;
import com.example.demo.entity.Task;
import com.example.demo.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {

  private final TaskRepository taskRepository;
  public TaskServiceImpl(TaskRepository taskRepository) {
    this.taskRepository = taskRepository;
  }
  public List<Task> getTask() {
    return taskRepository.findAll();
  }

  public void createTask(TaskDto task) {
    if (task.getTitle().isEmpty() || task.getTitle().length() > 80) {
      throw new IllegalStateException("el titulo es obligatorio");
    }
    UUID id = new UUID(0, 0);
    Task t = new Task();
    t.setId(id);
    t.setTitle(task.getTitle());
    t.setPriority(task.getPriority());
    t.setStatus(task.getStatus());
    t.setDescription(task.getDescription());

    taskRepository.save(t);
  }
}
