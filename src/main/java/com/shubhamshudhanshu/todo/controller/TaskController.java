package com.shubhamshudhanshu.todo.controller;

import com.shubhamshudhanshu.todo.dto.TaskDto;
import com.shubhamshudhanshu.todo.entity.Task;
import com.shubhamshudhanshu.todo.repository.TaskRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping("/task")
    public TaskDto getTask(){
        return new TaskDto(4L, "Test Task", "Sample description", Task.Status.ADDED);
    }

}
