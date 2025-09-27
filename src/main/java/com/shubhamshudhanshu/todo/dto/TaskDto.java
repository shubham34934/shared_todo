package com.shubhamshudhanshu.todo.dto;

import com.shubhamshudhanshu.todo.entity.Task;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private Task.Status status;
}
