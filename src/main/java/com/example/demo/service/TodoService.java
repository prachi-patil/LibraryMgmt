package com.example.demo.service;

import com.example.demo.domain.TodoItem;
import com.example.demo.repo.TodoItemRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class TodoService {
  private final TodoItemRepository repo;

  public TodoService(TodoItemRepository repo) {
    this.repo = repo;
  }

  @Transactional(readOnly = true)
  public List<TodoItem> list() {
    return repo.findAll();
  }

  public TodoItem create(String title) {
    return repo.save(new TodoItem(title));
  }

  public TodoItem toggle(long id) {
    TodoItem item =
        repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found"));
    item.setCompleted(!item.isCompleted());
    return item;
  }

  public void delete(long id) {
    if (!repo.existsById(id)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found");
    }
    repo.deleteById(id);
  }
}

