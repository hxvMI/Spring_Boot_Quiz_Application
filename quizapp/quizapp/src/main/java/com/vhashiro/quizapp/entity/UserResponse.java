package com.vhashiro.quizapp.entity;

import lombok.*;

/** Represents submitted answer data; it is not persisted as an entity. */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {

    private Integer id;
    private String selectedOption;
}
