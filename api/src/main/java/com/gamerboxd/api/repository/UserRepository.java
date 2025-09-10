package com.gamerboxd.api.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.gamerboxd.api.model.User;

@Repository
public interface UserRepository extends CrudRepository<User, Integer>{

}