package com.example.todo.todo;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    /** 목록 화면 */
    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("todos", service.findAll());
        if (!model.containsAttribute("todoForm")) {
            model.addAttribute("todoForm", new TodoForm());
        }
        return "todos";
    }

    /** 할 일 추가 */
    @PostMapping("/todos")
    public String create(@Valid @ModelAttribute TodoForm todoForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("todos", service.findAll());
            return "todos"; // 오류 메시지와 함께 같은 화면을 다시 보여준다
        }
        service.create(todoForm.getTitle());
        return "redirect:/";
    }

    /** 완료 ↔ 미완료 전환 */
    @PostMapping("/todos/{id}/toggle")
    public String toggle(@PathVariable Long id) {
        service.toggle(id);
        return "redirect:/";
    }

    /** 삭제 */
    @PostMapping("/todos/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}
