package com.betacom.ca.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.betacom.ca.models.Messaggi;

public interface IMessagiRepository extends JpaRepository<Messaggi,  String>{

}
