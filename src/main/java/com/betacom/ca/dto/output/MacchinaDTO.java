package com.betacom.ca.dto.output;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class MacchinaDTO {
	private Integer id;
	private Integer numeroPorte;
	private String targa;
	private Integer cc;

}