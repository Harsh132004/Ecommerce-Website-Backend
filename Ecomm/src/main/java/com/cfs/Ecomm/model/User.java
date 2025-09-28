package com.cfs.Ecomm.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String password;
    @JsonIgnore
    //Without it, you’d usually get an infinite recursion problem:
    //
    //User has a list of Orders.
    //
    //Each Order has a reference back to User.
    //
    //When serializing, Jackson will keep going back and forth → User → Orders → User → Orders ...
    //
    //By putting @JsonIgnore, you avoid this infinite loop and also control what gets sent in your API response.
    @OneToMany(mappedBy ="user",cascade = CascadeType.ALL)
    private List<Orders>orders;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Orders> getOrders() {
        return orders;
    }

    public void setOrders(List<Orders> orders) {
        this.orders = orders;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
