package com.UnitTest.UnitTest.repository;

import com.UnitTest.UnitTest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
