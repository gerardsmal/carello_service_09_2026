package com.betacom.ca.services.interfaces;

import com.betacom.ca.dto.input.CarelloReq;
import com.betacom.ca.dto.output.CarelloDTO;

public interface ICarelloServices {
	void addRiga(Integer utenteID, CarelloReq req) throws Exception;
	void updateRiga(Integer utenteID, CarelloReq req) throws Exception;
	void deleteRiga(Integer utenteID, Integer idRiga) throws Exception;
	
	CarelloDTO getCarelloUtente(Integer utenteID) throws Exception;
	
}
