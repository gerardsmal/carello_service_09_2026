package com.betacom.ca.services.interfaces;

import com.betacom.ca.dto.input.CarelloReq;
import com.betacom.ca.dto.input.LockReq;
import com.betacom.ca.dto.output.CarelloDTO;
import com.betacom.ca.dto.output.CarelloInfosDTO;
import com.betacom.ca.enums.StatoCarello;

public interface ICarelloServices {
	void addRiga(Integer utenteID, CarelloReq req) throws Exception;
	void updateRiga(Integer utenteID, CarelloReq req) throws Exception;
	void deleteRiga(Integer utenteID, Integer idRiga) throws Exception;
	
	void setStatus(Integer utenteID,LockReq req) throws Exception;
	void unlock(Integer utenteID, LockReq req) throws Exception;
	
	CarelloDTO getCarelloUtente(Integer utenteID) throws Exception;
	CarelloInfosDTO getCarelloInfos(Integer utentID) throws Exception;
	
}
