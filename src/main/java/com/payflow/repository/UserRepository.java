package com.payflow.repository;

import com.payflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByUpiId(String upiId);

    @Query("SELECT u FROM User u WHERE u.balance = :balance")
    List<User> usersAboveBalance(@Param("balance") Double balance);
}
