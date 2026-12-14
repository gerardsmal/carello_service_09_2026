package com.betacom.ca.dto.output;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BiciDTO {
	private Integer id;
	private Integer numeroMarce;
	private Boolean pieghevole;
	private KeyIntegerDTO sospenzione;

}
