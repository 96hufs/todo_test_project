package com.example.todo.todo;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = true)
public class TodoService {

    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    public List<Todo> findAll() {
        return repository.findAllByOrderByCompletedAscCreatedAtDesc();
    }

    @Transactional
    public Todo create(String title) {
        return repository.save(new Todo(title.strip()));
    }

    @Transactional
    public void toggle(Long id) {
        Todo todo = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("할 일을 찾을 수 없습니다. id=" + id));
        todo.toggle(); // 트랜잭션이 끝날 때 변경 내용이 자동으로 저장된다 (dirty checking)
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
