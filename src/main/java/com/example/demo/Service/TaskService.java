package com.example.demo.Service;

import java.util.List;

import com.example.demo.dto.TaskDto;
import com.example.demo.entity.Task;

public interface TaskService {
  public List<Task> getTask();

  public void createTask(TaskDto task);
}
