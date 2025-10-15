package com.skhu.springsecuritysideproject.repository;

import com.skhu.springsecuritysideproject.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {


}
