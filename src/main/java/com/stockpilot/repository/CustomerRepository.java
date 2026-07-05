package com.stockpilot.repository;

import com.stockpilot.model.Customer;
import com.stockpilot.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerRepository implements Repository<Customer,Integer>{

    public CustomerRepository(){

        createTable();

    }

    private void createTable(){

        String sql="""
                CREATE TABLE IF NOT EXISTS customers(
                id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(100),
                email VARCHAR(100),
                phone VARCHAR(20)
                )
                """;

        try(

                Connection con=DBConnection.getConnection();

                Statement st=con.createStatement()

        ){

            st.execute(sql);

        }catch(Exception e){

            e.printStackTrace();

        }

    }

    @Override
    public Customer save(Customer c){

        String sql="""
                INSERT INTO customers(name,email,phone)
                VALUES(?,?,?)
                """;

        try(

                Connection con=DBConnection.getConnection();

                PreparedStatement ps=con.prepareStatement(sql)

        ){

            ps.setString(1,c.getName());

            ps.setString(2,c.getEmail());

            ps.setString(3,c.getPhone());

            ps.executeUpdate();

        }catch(Exception e){

            e.printStackTrace();

        }

        return c;

    }

    @Override
    public Optional<Customer> findById(Integer id) {

        String sql = "SELECT * FROM customers WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Customer c = new Customer();

                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setEmail(rs.getString("email"));
                c.setPhone(rs.getString("phone"));

                return Optional.of(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<Customer> findAll(){

        List<Customer> list=new ArrayList<>();

        String sql="SELECT * FROM customers";

        try(

                Connection con=DBConnection.getConnection();

                Statement st=con.createStatement();

                ResultSet rs=st.executeQuery(sql)

        ){

            while(rs.next()){

                Customer c=new Customer();

                c.setId(rs.getInt("id"));

                c.setName(rs.getString("name"));

                c.setEmail(rs.getString("email"));

                c.setPhone(rs.getString("phone"));

                list.add(c);

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return list;

    }

    @Override
    public Customer update(Customer customer) {

        String sql = """
            UPDATE customers
            SET name=?,
                email=?,
                phone=?
            WHERE id=?
            """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPhone());
            ps.setInt(4, customer.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return customer;
    }

    @Override
    public boolean deleteById(Integer id) {

        String sql = "DELETE FROM customers WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}