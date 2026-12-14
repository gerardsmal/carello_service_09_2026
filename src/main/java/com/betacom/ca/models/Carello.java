package com.betacom.ca.models;

import java.time.LocalDate;
import java.util.List;

import com.betacom.ca.enums.StatoCarello;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Entity
@Table (name="carello")
public class Carello {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private Integer userId;
	
	@Column(name="data_creazione")
	private LocalDate dataCreazione;


	@Column (name="stato_carello")
	private StatoCarello stato;


	@OneToMany(
			mappedBy = "carello",
			fetch = FetchType.EAGER,
			cascade = CascadeType.REMOVE
	)
	private List<CarelloDetails> rigaCarello;
}