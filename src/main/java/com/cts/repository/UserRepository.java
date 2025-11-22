package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.enitity.Users;



public interface UserRepository extends JpaRepository<Users,Integer>{

}
