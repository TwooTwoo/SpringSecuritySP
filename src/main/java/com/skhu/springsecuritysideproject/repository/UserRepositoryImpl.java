package com.skhu.springsecuritysideproject.repository;

import com.skhu.springsecuritysideproject.domain.User;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl {
    User findByUserId;
    boolean existsByUserId;
    boolean existsByUserPassword;

}
