package com.javamatch.ui.tasks;

import com.javamatch.application.service.AttemptResult;
import com.javamatch.application.service.TaskAppService;
import com.javamatch.domain.model.Task;
import com.javamatch.ui.dto.TaskAnswerForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TaskController {

    private final TaskAppService taskAppService;

    public TaskController(TaskAppService taskAppService) {
        this.taskAppService = taskAppService;
    }

    @GetMapping("/tasks")
    public String tasks(Model model) {
        model.addAttribute("tasks", taskAppService.listTasks());
        model.addAttribute("recentAttempts", taskAppService.myRecentAttempts(8));
        return "tasks";
    }

    @GetMapping("/tasks/{id}")
    public String solveTask(@PathVariable long id, Model model) {
        Task task = taskAppService.getTask(id);
        model.addAttribute("task", task);
        model.addAttribute("taskAnswerForm", new TaskAnswerForm());
        return "task_solve";
    }

    @PostMapping("/tasks/{id}")
    public String submitTaskAnswer(@PathVariable long id,
                                   @Valid @ModelAttribute("taskAnswerForm") TaskAnswerForm form,
                                   BindingResult bindingResult,
                                   Model model) {
        Task task = taskAppService.getTask(id);
        model.addAttribute("task", task);

        if (bindingResult.hasErrors()) {
            return "task_solve";
        }

        AttemptResult result = taskAppService.submitMyAnswer(id, form.getSubmittedAnswer());
        model.addAttribute("result", result);
        model.addAttribute("taskAnswerForm", new TaskAnswerForm());
        return "task_solve";
    }
}
