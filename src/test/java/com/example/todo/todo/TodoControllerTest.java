package com.example.todo.todo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TodoControllerTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    TodoRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void 첫_화면에_할_일_목록이_보인다() throws Exception {
        repository.save(new Todo("책 읽기"));

        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("책 읽기")));
    }

    @Test
    void 폼으로_할_일을_추가하면_목록으로_돌아간다() throws Exception {
        mvc.perform(post("/todos").param("title", "청소하기"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        assertThat(repository.findAll()).extracting(Todo::getTitle).containsExactly("청소하기");
    }

    @Test
    void 빈_제목은_추가되지_않고_오류_메시지가_보인다() throws Exception {
        mvc.perform(post("/todos").param("title", "   "))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("할 일을 입력해 주세요.")));

        assertThat(repository.count()).isZero();
    }

    @Test
    void 완료_버튼을_누르면_완료_상태가_된다() throws Exception {
        Long id = repository.save(new Todo("장보기")).getId();

        mvc.perform(post("/todos/{id}/toggle", id))
                .andExpect(redirectedUrl("/"));

        assertThat(repository.findById(id).orElseThrow().isCompleted()).isTrue();
    }

    @Test
    void 삭제_버튼을_누르면_사라진다() throws Exception {
        Long id = repository.save(new Todo("지울 일")).getId();

        mvc.perform(post("/todos/{id}/delete", id))
                .andExpect(redirectedUrl("/"));

        assertThat(repository.count()).isZero();
    }
}
