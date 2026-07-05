package com.stockpilot.repository;

import com.stockpilot.model.Product;
import com.stockpilot.util.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository implements Repository<Product,Integer>{

    public ProductRepository(){

        createTable();

    }

    private void createTable(){

        String sql="""
                CREATE TABLE IF NOT EXISTS products(
                id INT AUTO_INCREMENT PRIMARY KEY,
                sku VARCHAR(20) UNIQUE,
                name VARCHAR(100),
                category VARCHAR(100),
                price DECIMAL(10,2),
                stock_quantity INT
                )
                """;

        try(
                Connection con= DBConnection.getConnection();
                Statement st=con.createStatement()
        ){

            st.execute(sql);

        }catch(Exception e){

            e.printStackTrace();

        }

    }

    @Override
    public Product save(Product product){

        String sql="""
                INSERT INTO products
                (sku,name,category,price,stock_quantity)
                VALUES(?,?,?,?,?)
                """;

        try(

                Connection con=DBConnection.getConnection();

                PreparedStatement ps=
                        con.prepareStatement(sql)

        ){

            ps.setString(1,product.getSku());

            ps.setString(2,product.getName());

            ps.setString(3,product.getCategory());

            ps.setBigDecimal(4,product.getPrice());

            ps.setInt(5,product.getStockQuantity());

            ps.executeUpdate();

        }catch(Exception e){

            e.printStackTrace();

        }

        return product;

    }

    @Override
    public Optional<Product> findById(Integer id) {

        String sql = "SELECT * FROM products WHERE id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Product p = new Product();

                p.setId(rs.getInt("id"));
                p.setSku(rs.getString("sku"));
                p.setName(rs.getString("name"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getBigDecimal("price"));
                p.setStockQuantity(rs.getInt("stock_quantity"));

                return Optional.of(p);
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return Optional.empty();
    }

    @Override
    public List<Product> findAll(){

        List<Product> list=new ArrayList<>();

        String sql="SELECT * FROM products";

        try(

                Connection con=DBConnection.getConnection();

                Statement st=con.createStatement();

                ResultSet rs=st.executeQuery(sql)

        ){

            while(rs.next()){

                Product p=new Product();

                p.setId(rs.getInt("id"));

                p.setSku(rs.getString("sku"));

                p.setName(rs.getString("name"));

                p.setCategory(rs.getString("category"));

                p.setPrice(rs.getBigDecimal("price"));

                p.setStockQuantity(rs.getInt("stock_quantity"));

                list.add(p);

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return list;

    }

    @Override
    public Product update(Product product) {

        String sql = """
            UPDATE products
            SET sku=?,
                name=?,
                category=?,
                price=?,
                stock_quantity=?
            WHERE id=?
            """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, product.getSku());
            ps.setString(2, product.getName());
            ps.setString(3, product.getCategory());
            ps.setBigDecimal(4, product.getPrice());
            ps.setInt(5, product.getStockQuantity());
            ps.setInt(6, product.getId());

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return product;
    }

    @Override
    public boolean deleteById(Integer id) {

        String sql = "DELETE FROM products WHERE id=?";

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