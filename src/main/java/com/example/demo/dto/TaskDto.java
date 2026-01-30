package com.example.demo.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskDto {
  private String title;
  private String description;
  private String status;
  private String priority;
  private Date dueDate;
  private Date createdAt;
  private Date updatedAt;
}
