package com.App.TodoApp.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.App.TodoApp.Services.TaskService;
import com.App.TodoApp.model.Task;

import org.springframework.ui.Model;

import lombok.AllArgsConstructor;

@Controller

@AllArgsConstructor
public class TaskController {
    private final TaskService  taskService;
    

    @GetMapping("/tasks")
    public String getTask(Model model){
        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "tasks";
        
    }
    @PostMapping
    public String createTask(@RequestParam String title){
        taskService.createTask(title);
        return "redirect:/";
    }
    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id){
       taskService.deleteTask(id);
        return "redirect:/";
    }
     @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
       taskService.toggleTask(id);
        return "redirect:/tasks";
    }
}

