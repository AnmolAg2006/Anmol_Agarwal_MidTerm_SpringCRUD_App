package com.example.learner.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Learner {
    private Integer id;
    private String name;
    private String email;
    private String course;
}
