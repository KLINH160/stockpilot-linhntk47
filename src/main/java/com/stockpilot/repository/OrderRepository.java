package com.stockpilot.repository;

import com.stockpilot.model.Order;
import com.stockpilot.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderRepository implements Repository<Order, Integer> {

    public OrderRepository() {
        createTable();
    }

    private void createTable() {

        String sql = """
                CREATE TABLE IF NOT EXISTS orders(
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    customer_id INT,
                    order_date TIMESTAMP,
                    total_amount DECIMAL(10,2)
                )
                """;

        try (
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement()
        ) {

            st.execute(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Order save(Order order) {

        String sql = """
                INSERT INTO orders(customer_id,order_date,total_amount)
                VALUES(?,?,?)
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, order.getCustomerId());
            ps.setTimestamp(2, Timestamp.valueOf(order.getOrderDate()));
            ps.setBigDecimal(3, order.getTotalAmount());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return order;
    }

    @Override
    public Optional<Order> findById(Integer id) {
        return Optional.empty();
    }

    @Override
    public List<Order> findAll() {

        List<Order> list = new ArrayList<>();

        String sql = "SELECT * FROM orders";

        try (
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                Order order = new Order();

                order.setId(rs.getInt("id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setOrderDate(rs.getTimestamp("order_date").toLocalDateTime());
                order.setTotalAmount(rs.getBigDecimal("total_amount"));

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public Order update(Order entity) {
        return entity;
    }

    @Override
    public boolean deleteById(Integer id) {
        return false;
    }
}