package re.java_application_session15_bai02.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import re.java_application_session15_bai02.entity.Todo;
import re.java_application_session15_bai02.repository.TodoRepository;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class TodoController {
    
    private final TodoRepository todoRepository;
    
    @GetMapping("/todos")
    public String listTodos(Model model) {
        List<Todo> todos = todoRepository.findAllByOrderByDueDateAsc();
        model.addAttribute("todos", todos);
        model.addAttribute("todo", new Todo());
        model.addAttribute("statuses", Todo.TodoStatus.values());
        model.addAttribute("priorities", Todo.TodoPriority.values());
        model.addAttribute("isEdit", false);
        return "index";
    }
    
    @PostMapping("/todos")
    public String createTodo(@Valid @ModelAttribute("todo") Todo todo, 
                           BindingResult bindingResult, 
                           Model model,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            List<Todo> todos = todoRepository.findAllByOrderByDueDateAsc();
            model.addAttribute("todos", todos);
            model.addAttribute("statuses", Todo.TodoStatus.values());
            model.addAttribute("priorities", Todo.TodoPriority.values());
            model.addAttribute("isEdit", false);
            return "index";
        }
        
        todoRepository.save(todo);
        redirectAttributes.addFlashAttribute("message", "Thêm công việc thành công!");
        return "redirect:/todos";
    }
    
    @GetMapping("/edit/{id}")
    public String editTodoForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return todoRepository.findById(id)
                .map(todo -> {
                    model.addAttribute("todo", todo);
                    model.addAttribute("todos", todoRepository.findAllByOrderByDueDateAsc());
                    model.addAttribute("statuses", Todo.TodoStatus.values());
                    model.addAttribute("priorities", Todo.TodoPriority.values());
                    model.addAttribute("isEdit", true);
                    return "index";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Không tìm thấy công việc với ID: " + id);
                    return "redirect:/todos";
                });
    }
    
    @PostMapping("/update")
    public String updateTodo(@Valid @ModelAttribute("todo") Todo todo,
                           BindingResult bindingResult,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            List<Todo> todos = todoRepository.findAllByOrderByDueDateAsc();
            model.addAttribute("todos", todos);
            model.addAttribute("statuses", Todo.TodoStatus.values());
            model.addAttribute("priorities", Todo.TodoPriority.values());
            model.addAttribute("isEdit", true);
            return "index";
        }
        
        todoRepository.save(todo);
        redirectAttributes.addFlashAttribute("message", "Cập nhật công việc thành công!");
        return "redirect:/todos";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            if (todoRepository.existsById(id)) {
                todoRepository.deleteById(id);
                redirectAttributes.addFlashAttribute("message", "Xóa công việc thành công!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy công việc với ID: " + id);
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa công việc: " + e.getMessage());
        }
        return "redirect:/todos";
    }
}
