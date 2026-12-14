package com.betacom.ca.repositories;

import java.lang.classfile.Opcode;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.betacom.ca.models.Carello;

public interface ICarelloRepository extends  JpaRepository<Carello, Integer>{
	Boolean existsByUserId(Integer userId);
	Optional<Carello> findByUserId(Integer userId);
	
}
