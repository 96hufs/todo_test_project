package com.example.todo.todo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {

    /** 미완료 항목을 먼저, 그 안에서는 최신순으로 정렬해서 가져온다. */
    List<Todo> findAllByOrderByCompletedAscCreatedAtDesc();
}
