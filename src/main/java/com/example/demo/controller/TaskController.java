package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.TaskService;
import com.example.demo.dto.TaskDto;
import com.example.demo.entity.Task;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/task")
public class TaskController {

  private final TaskService taskService;
  public TaskController(TaskService taskService) {
    this.taskService = taskService;
  }

  @GetMapping()
  public List<Task> getTask() {
    return taskService.getTask();
  }

  @PostMapping()
  public void createTask(@RequestBody TaskDto task) {
    taskService.createTask(task);
  }
  
}
