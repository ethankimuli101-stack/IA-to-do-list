package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    // 1. Show the list with sorting
    @GetMapping("/")
    public String home(Model model, @RequestParam(required = false) String sort) {
        List<Task> tasks;
        if ("dueDate".equals(sort)) {
            tasks = taskRepository.findAll(org.springframework.data.domain.Sort.by("dueDate"));
        } else if ("priority".equals(sort)) {
            tasks = taskRepository.findAll(org.springframework.data.domain.Sort.by("priority"));
        } else if ("category".equals(sort)) {
            tasks = taskRepository.findAll(org.springframework.data.domain.Sort.by("category"));
        } else {
            tasks = taskRepository.findAll();
        }
        model.addAttribute("tasks", tasks);
        return "index";
    }

    // 2. ADD TASK (Make sure this only appears ONCE)
    @PostMapping("/add")
    public String addTask(@RequestParam String title,
                          @RequestParam String dueDate,
                          @RequestParam String startTime,
                          @RequestParam String category,
                          @RequestParam String priority,
                          @RequestParam String color) {
        Task newTask = new Task();
        newTask.setTitle(title);
        newTask.setDueDate(dueDate);
        newTask.setStartTime(startTime);
        newTask.setCategory(category);
        newTask.setPriority(priority);
        newTask.setColor(color);
        taskRepository.save(newTask);
        return "redirect:/";
    }

    // 3. DELETE TASK
    @PostMapping("/delete")
    public String deleteTask(@RequestParam Long id) {
        taskRepository.deleteById(id);
        return "redirect:/";
    }// 4. Open the edit page
    @GetMapping("/edit")
    public String editPage(@RequestParam Long id, Model model) {
        Task task = taskRepository.findById(id).orElseThrow();
        model.addAttribute("task", task);
        return "edit"; // This looks for edit.html
    }

    // 5. Save the updated task
    @PostMapping("/update")
    public String updateTask(@RequestParam Long id,
                             @RequestParam String title,
                             @RequestParam String dueDate,
                             @RequestParam String startTime,
                             @RequestParam String category,
                             @RequestParam String priority,
                             @RequestParam String color) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setTitle(title);
        task.setDueDate(dueDate);
        task.setStartTime(startTime);
        task.setCategory(category);
        task.setPriority(priority);
        task.setColor(color);
        taskRepository.save(task);
        return "redirect:/";
    }
}