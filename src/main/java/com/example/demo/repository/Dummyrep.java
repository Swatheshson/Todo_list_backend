package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Dummytasks;

public interface Dummyrep extends JpaRepository<Dummytasks,Long> {}
