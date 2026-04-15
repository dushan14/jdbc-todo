package com.example.jdbc_todo.dao;

import com.example.jdbc_todo.model.Todo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class TodoRepository {

    private final JdbcTemplate jdbcTemplate;

    public TodoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Todo> todoRowMapper = ((rs, rowNum) -> {
        Todo todo = new Todo();
        todo.setId(rs.getInt("ID"));
        todo.setDescription(rs.getString("DESCRIPTION"));
        todo.setDone(rs.getBoolean("DONE"));
        return todo;
    });

    public List<Todo> findAl() {
        String sql = "SELECT * FROM TODO";
        return jdbcTemplate.query(sql, todoRowMapper);
    }

    public Todo findById(Integer id) {
        String sql = "SELECT * FROM TODO where ID = ?";
        return jdbcTemplate.queryForObject(sql, todoRowMapper, id);
    }

    public int save(Todo todo) {
        String sql = "INSERT INTO TODO (ID, DESCRIPTION, DONE) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, todo.getId(), todo.getDescription(), todo.isDone());
    }

    public int update(Todo todo) {
        String sql = "UPDATE TODO SET DESCRIPTION = ?, DONE = ? WHERE ID = ?";
        return jdbcTemplate.update(sql, todo.getDescription(), todo.isDone(), todo.getId());
    }

    public int deleteByID(Integer id) {
        String sql = "DELETE FROM TODO WHERE ID = ?";
        return jdbcTemplate.update(sql, id);
    }
}
