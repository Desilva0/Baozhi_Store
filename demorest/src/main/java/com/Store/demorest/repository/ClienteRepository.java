package com.Store.demorest.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import org.springframework.stereotype.Repository;

import com.Store.demorest.model.Cliente;

@Repository
public interface ClienteRepository  extends JpaRepository <Cliente, Long>{

}
