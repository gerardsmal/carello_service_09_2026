package com.betacom.ca.dto.input;

import com.betacom.ca.enums.StatoCarello;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class LockReq {
	private String oper;
	private StatoCarello stato;
	private Boolean      detailsDelete;
}
