package com.example.todo.todo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class TodoServiceTest {

    @Autowired
    TodoService service;

    @Autowired
    TodoRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void 할_일을_추가하면_앞뒤_공백이_제거되고_미완료_상태다() {
        Todo todo = service.create("  우유 사기  ");

        assertThat(todo.getId()).isNotNull();
        assertThat(todo.getTitle()).isEqualTo("우유 사기");
        assertThat(todo.isCompleted()).isFalse();
    }

    @Test
    void 토글하면_완료와_미완료가_번갈아_바뀐다() {
        Long id = service.create("운동하기").getId();

        service.toggle(id);
        assertThat(repository.findById(id).orElseThrow().isCompleted()).isTrue();

        service.toggle(id);
        assertThat(repository.findById(id).orElseThrow().isCompleted()).isFalse();
    }

    @Test
    void 없는_할_일을_토글하면_예외가_난다() {
        assertThatThrownBy(() -> service.toggle(999L))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void 목록은_미완료_항목이_먼저_나온다() {
        Long doneId = service.create("끝낸 일").getId();
        service.create("남은 일");
        service.toggle(doneId);

        List<Todo> todos = service.findAll();

        assertThat(todos).extracting(Todo::getTitle).containsExactly("남은 일", "끝낸 일");
    }

    @Test
    void 삭제하면_목록에서_사라진다() {
        Long id = service.create("지울 일").getId();

        service.delete(id);

        assertThat(service.findAll()).isEmpty();
    }
}
