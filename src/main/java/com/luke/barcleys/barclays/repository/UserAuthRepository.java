package com.luke.barcleys.barclays.repository;

import com.luke.barcleys.barclays.entity.UserAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAuthRepository extends JpaRepository<UserAuth, Integer> {

    @Query(value = "select * from user_auth ua where ua.username = :username and ua.password = :password", nativeQuery = true)
    UserAuth fetchUserAuthByUsernameAndPassword(@Param("username") String username, @Param("password") String password);
}
