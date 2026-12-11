package com.example.todo.todo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 할 일 추가 폼에서 넘어오는 값.
 */
public class TodoForm {

    @NotBlank(message = "할 일을 입력해 주세요.")
    @Size(max = 200, message = "200자 이내로 입력해 주세요.")
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
