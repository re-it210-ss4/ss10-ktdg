package com.practice.controller;

import com.practice.model.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private static List<TaskItem> taskList = new ArrayList<>();

    static {
        // Mock data
        taskList.add(new TaskItem("1", "Học Spring MVC", LocalDate.now().plusDays(5), "HIGH"));
        taskList.add(new TaskItem("2", "Làm bài tập Java", LocalDate.now().plusDays(10), "MEDIUM"));
    }

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskList);
        return "task-list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/add")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem,
                           BindingResult result) {
        if (result.hasErrors()) {
            return "task-form";
        }
        taskItem.setId(UUID.randomUUID().toString());
        taskList.add(taskItem);
        return "redirect:/tasks";
    }
}