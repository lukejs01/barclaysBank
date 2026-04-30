package com.luke.barcleys.barclays.repository;

import com.luke.barcleys.barclays.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    @Query(value = "select * from user u left join user_auth ua on u.id = ua.user_id where ua.username = :username", nativeQuery = true)
    User findByUsername(String username);
}
