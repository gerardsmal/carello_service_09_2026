package com.betacom.ca.services.implementations;

import org.springframework.stereotype.Service;

import com.betacom.ca.models.Messaggi;
import com.betacom.ca.repositories.IMessagiRepository;
import com.betacom.ca.services.interfaces.IMessageServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class MessagesImpl  implements IMessageServices{

	private final IMessagiRepository msgR;
	
	@Override
	public String get(String code) {
		log.debug("get {}", code);
		Messaggi msg = msgR.findById(code)
				.orElse( new  Messaggi(code, code));
		return msg.getMsg();
	}
}
