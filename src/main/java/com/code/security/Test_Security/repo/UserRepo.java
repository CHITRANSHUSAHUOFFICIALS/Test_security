package com.code.security.Test_Security.repo;

import com.code.security.Test_Security.entity.User;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {

    User findByUserName(String userName);
}
