package ua.hillel.hw41.hw41springboot.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ua.hillel.hw41.hw41springboot.model.Order;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class OrderRepository {

    private final JdbcTemplate jdbcTemplate;

    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Order> mapper = new RowMapper<>() {
        @Override
        public Order mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Order(
                    rs.getLong("id"),
                    rs.getBigDecimal("total_cost"),
                    null,
                    rs.getTimestamp("created_at").toLocalDateTime()
            );
        }
    };

    public Order findById(Long id) {
        List<Order> list = jdbcTemplate.query(
                "SELECT * FROM orders WHERE id = ?",
                mapper,
                id
        );
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Order> findAll() {
        return jdbcTemplate.query("SELECT * FROM orders", mapper);
    }

    public Order save(Order order) {
        Long id = jdbcTemplate.queryForObject(
                "INSERT INTO orders (total_cost, created_at) VALUES (?, ?) RETURNING id",
                Long.class,
                order.getTotalCost(),
                order.getCreatedAt()
        );
        order.setId(id);
        return order;
    }

    public boolean delete(Long id) {
        int rows = jdbcTemplate.update("DELETE FROM orders WHERE id = ?", id);
        return rows > 0;
    }

    public Order update(Long id, Order order) {
        int rows = jdbcTemplate.update(
                "UPDATE orders SET total_cost = ?, created_at = ? WHERE id = ?",
                order.getTotalCost(),
                order.getCreatedAt(),
                id
        );
        return rows > 0 ? findById(id) : null;
    }
}