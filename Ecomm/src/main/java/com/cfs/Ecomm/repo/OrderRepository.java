package com.cfs.Ecomm.repo;

import com.cfs.Ecomm.model.Orders;
import com.cfs.Ecomm.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders,Long> {
    @Query("SELECT o from Orders o JOIN FETCH o.user")
    List<Orders>findAllOrdersWithUsers();

    List<Orders>findByUser(User user);

}
