package com.example.demo.entity;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "task")
public class Task {
  @Id
  UUID id;
  @Column(length = 80)
  private String title;
  @Column(length = 500)
  private String description;
  private String status;
  private String priority;
  private Date dueDate;
  private Date createdAt;
  private Date updatedAt;
}
