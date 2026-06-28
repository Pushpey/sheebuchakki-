package com.sheebuchakki.sheebuchakki.repository;

import com.sheebuchakki.sheebuchakki.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByPhoneNumber(String phoneNumber);

}