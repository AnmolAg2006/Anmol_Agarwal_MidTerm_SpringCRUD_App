package com.example.learner.repository.impl;

import com.example.learner.model.Learner;
import com.example.learner.repository.LearnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LearnerRepositoryImpl implements LearnerRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<Learner> STUDENT_ROW_MAPPER = (rs, rowNum) -> Learner.builder()
            .id(rs.getInt("id"))
            .name(rs.getString("name"))
            .email(rs.getString("email"))
            .course(rs.getString("course"))
            .build();

    private static final String INSERT_SQL = "INSERT INTO learners (name, email, course) VALUES (?, ?, ?) RETURNING id";
    private static final String FIND_ALL_SQL = "SELECT * FROM learners";
    private static final String FIND_BY_ID_SQL = "SELECT * FROM learners WHERE id = ?";
    private static final String UPDATE_SQL = "UPDATE learners SET name=?, email=?, course=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM learners WHERE id = ?";

    @Override
    public Learner save(Learner learner) {
        Integer generatedId = jdbcTemplate.queryForObject(
                INSERT_SQL,
                Integer.class,
                learner.getName(),
                learner.getEmail(),
                learner.getCourse()
        );

        if (generatedId != null) {
            learner.setId(generatedId);
        }
        return learner;
    }

    @Override
    public List<Learner> findAll() {
        return jdbcTemplate.query(FIND_ALL_SQL, STUDENT_ROW_MAPPER);
    }

    @Override
    public Optional<Learner> findById(int id) {
        try {
            Learner learner = jdbcTemplate.queryForObject(FIND_BY_ID_SQL, STUDENT_ROW_MAPPER, id);
            return Optional.of(learner);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public int update(int id, Learner learner) {
        return jdbcTemplate.update(UPDATE_SQL, learner.getName(), learner.getEmail(), learner.getCourse(), id);
    }

    @Override
    public int deleteById(int id) {
        return jdbcTemplate.update(DELETE_SQL, id);
    }
}
