package com.example.demo.web;

import com.example.demo.domain.TodoItem;
import com.example.demo.service.TodoService;
import java.util.List;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/todos")
@Validated
public class TodoController {
  private final TodoService service;

  public TodoController(TodoService service) {
    this.service = service;
  }

  @GetMapping
  public List<TodoItem> list() {
    return service.list();
  }

  @PostMapping
  public TodoItem create(@RequestBody @Validated CreateTodoRequest request) {
    return service.create(request.getTitle());
  }

  @PatchMapping("/{id}/toggle")
  public TodoItem toggle(@PathVariable long id) {
    return service.toggle(id);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable long id) {
    service.delete(id);
  }

  public static class CreateTodoRequest {
    @NotBlank
    @Size(max = 200)
    private String title;

    public String getTitle() {
      return title;
    }

    public void setTitle(String title) {
      this.title = title;
    }
  }
}

