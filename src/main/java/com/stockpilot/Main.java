package com.stockpilot;

import com.stockpilot.model.Product;
import com.stockpilot.service.ProductService;

import java.math.BigDecimal;

import com.stockpilot.model.Customer;
import com.stockpilot.service.CustomerService;
import com.stockpilot.model.Order;
import com.stockpilot.service.OrderService;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        ProductService service = new ProductService();

        Product product = new Product(
                0,
                "LAP-0001",
                "Laptop Dell",
                "Laptop",
                new BigDecimal("15000000"),
                10
        );

        service.addProduct(product);

        System.out.println("===== DANH SÁCH SẢN PHẨM =====");

        service.getAllProducts().forEach(System.out::println);

        CustomerService customerService = new CustomerService();

        Customer customer = new Customer(
                0,
                "Nguyen Van A",
                "a@gmail.com",
                "0912345678"
        );

        customerService.addCustomer(customer);

        System.out.println("===== DANH SACH KHACH HANG =====");

        customerService.getAllCustomers().forEach(System.out::println);

        System.out.println("\n===== UPDATE CUSTOMER =====");

        Customer updateCustomer = new Customer(
                1,
                "Nguyen Van B",
                "b@gmail.com",
                "0988888888"
        );

        customerService.updateCustomer(updateCustomer);

        customerService.getAllCustomers().forEach(System.out::println);

        System.out.println("\n===== DELETE CUSTOMER =====");

        customerService.deleteCustomer(1);

        customerService.getAllCustomers().forEach(System.out::println);

        System.out.println("\n===== UPDATE PRODUCT =====");

        Product updateProduct = new Product(
                1,
                "ABC-1234",
                "Laptop Asus",
                "Laptop",
                new BigDecimal("20000000"),
                5
        );

        service.updateProduct(updateProduct);

        service.getAllProducts().forEach(System.out::println);

        System.out.println("\n===== DELETE PRODUCT =====");

        service.deleteProduct(1);

        service.getAllProducts().forEach(System.out::println);

        OrderService orderService = new OrderService();

        Order order = new Order(
                0,
                1,
                LocalDateTime.now(),
                new BigDecimal("15000000")
        );

        orderService.addOrder(order);

        System.out.println("\n===== DANH SÁCH ĐƠN HÀNG =====");

        orderService.getAllOrders().forEach(System.out::println);
    }
}