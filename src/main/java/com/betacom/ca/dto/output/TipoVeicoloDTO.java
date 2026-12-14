package com.betacom.ca.dto.output;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class TipoVeicoloDTO {

	private Integer id;
	private String nome;
	private String pattern;

}