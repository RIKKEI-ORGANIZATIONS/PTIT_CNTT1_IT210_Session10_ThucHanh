package com.edupath.controller;

import com.edupath.model.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private static final List<TaskItem> tasks = new ArrayList<>();

    static {

        tasks.add(new TaskItem(
                "T01",
                "Hoàn thành báo cáo",
                LocalDate.now().plusDays(5),
                "HIGH"
        ));

        tasks.add(new TaskItem(
                "T02",
                "Thiết kế giao diện",
                LocalDate.now().plusDays(7),
                "MEDIUM"
        ));

        tasks.add(new TaskItem(
                "T03",
                "Fix bug hệ thống",
                LocalDate.now().plusDays(2),
                "LOW"
        ));
    }

    @GetMapping
    public String list(Model model) {

        model.addAttribute("tasks", tasks);

        return "task-list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {

        model.addAttribute("taskItem", new TaskItem());

        return "task-form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult result
    ) {

        if (result.hasErrors()) {
            return "task-form";
        }

        tasks.add(taskItem);

        return "redirect:/tasks";
    }
}