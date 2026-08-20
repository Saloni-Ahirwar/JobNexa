package com.ownproject.jobportal.repository;

import com.ownproject.jobportal.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users,Integer> {

    // for duplicated Email address
    Optional<Users> findByEmail(String email);
}
