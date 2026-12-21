package com.betacom.ca.services.implementations;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.ca.dto.input.CarelloReq;
import com.betacom.ca.dto.input.LockReq;
import com.betacom.ca.dto.output.CarelloDTO;
import com.betacom.ca.dto.output.CarelloDetaglioDTO;
import com.betacom.ca.dto.output.CarelloInfosDTO;
import com.betacom.ca.dto.output.UtenteDTO;
import com.betacom.ca.dto.output.VeicoloDTO;
import com.betacom.ca.enums.StatoCarello;
import com.betacom.ca.exceptions.AcademyException;
import com.betacom.ca.models.Carello;
import com.betacom.ca.models.CarelloDetails;
import com.betacom.ca.repositories.ICarelloDetailsRepository;
import com.betacom.ca.repositories.ICarelloRepository;
import com.betacom.ca.rest.UtenteClient;
import com.betacom.ca.rest.VeicoloClient;
import com.betacom.ca.services.interfaces.ICarelloServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class CarelloImpl implements ICarelloServices{
	
	private final ICarelloRepository carelloR;
	private final ICarelloDetailsRepository rigaR;
	private final VeicoloClient veiC;
	private final UtenteClient  utenteC;
	
	@Transactional
	@Override
	public void addRiga(Integer utenteID,CarelloReq req) throws Exception {
		log.debug("addRiga {}/{}" ,utenteID, req);
		
		log.debug("req.getUtenteID: {}", utenteID);
		Carello car = null;
		if (carelloR.existsByUserId(utenteID)){
			 car = getCarello(utenteID);
		} else {
			 car = createCarello(utenteID);
		}
		
		controlCarello(car);
		
		CarelloDetails riga = new CarelloDetails();
		VeicoloDTO veicolo = veiC.getById(req.getVeicoloID());
		
		riga.setCarello(car);
		riga.setDataCreazione(LocalDate.now());
		riga.setVeicoloId(req.getVeicoloID());
		riga.setQuantita(req.getQuantita());
		rigaR.save(riga);
		
	}
	@Transactional
	public Carello getCarello(Integer id) {
		return carelloR.findByUserId(id).get();
	}
	
	@Transactional
	public Carello createCarello(Integer ut) throws Exception{
		log.debug("createCarello {}", ut);
		Carello car = new Carello();
		car.setDataCreazione(LocalDate.now());
		car.setUserId(ut);
		car.setStato(StatoCarello.valueOf("carello"));
		//car.setId(carelloR.save(car).getId());
		carelloR.save(car);
		return car;
	}
	
	@Transactional
	@Override
	public void updateRiga(Integer utenteID, CarelloReq req) throws Exception {
		log.debug("updateRiga {}/{}" ,utenteID, req);
		
		Carello car = getCarello(utenteID);
		controlCarello(car);
		CarelloDetails riga = searchRigaCarello(car, req.getId());
		Optional.ofNullable(req.getQuantita()).ifPresent(riga::setQuantita);

		rigaR.save(riga);

	}
	
	@Transactional
	@Override
	public void deleteRiga(Integer utenteID, Integer idRiga) throws Exception {
		log.debug("deleteRiga {}/{}" ,utenteID, idRiga);
		Carello car = getCarello(utenteID);
		controlCarello(car);
		CarelloDetails riga = searchRigaCarello(car, idRiga);
		rigaR.delete(riga);
	}

	
	
	private void controlCarello(Carello carello) throws Exception{
		Optional.ofNullable(carello.getStato())
				.filter(stato -> stato != StatoCarello.valueOf("ATTIVO"))
				.ifPresent(stato -> {
					throw new AcademyException("carello_not_available");
				});

	}
	
	private CarelloDetails searchRigaCarello(Carello carello, Integer idRiga) {
		return carello.getRigaCarello().stream()
				.filter(riga -> Objects.equals(riga.getId(), idRiga))
				.findFirst()
				.orElseThrow(() -> new AcademyException("carello_riga_ntfnd"));
	}
	@Override
	public CarelloDTO getCarelloUtente(Integer utenteID) throws Exception {
		UtenteDTO ut = utenteC.getById();
		
		if (!carelloR.existsByUserId(utenteID)){
			return CarelloDTO.builder()
					.id(null)
					.nome(ut.getNome())
					.cognome(ut.getCognome())
					.userName(ut.getUserName())
					.status(null)
					.prezzoTotale(0)
					.carelloDetaglio(null)
					.build();
		}
		
		Carello car = getCarello(utenteID);
		
		List<CarelloDetaglioDTO> detDTO = buildDetails(car.getRigaCarello());
		
		double totale = detDTO.stream()
				.mapToDouble(r -> r.getPrezzo() * r.getQuantita()).sum();
				
		return CarelloDTO.builder()
				.id(car.getId())
				.nome(ut.getNome())
				.cognome(ut.getCognome())
				.userName(ut.getUserName())
				.status(car.getStato().toString())
				.prezzoTotale(totale)
				.carelloDetaglio(detDTO)
				.build();
	}
	
	private List<CarelloDetaglioDTO> buildDetails(List<CarelloDetails> rige){
		
		return rige.stream()
			    .map(riga -> {
			        VeicoloDTO veicolo = veiC.getById(riga.getVeicoloId());
			        return CarelloDetaglioDTO.builder()
			            .id(riga.getId())
			            .alimentazione(veicolo.getTipoAlimentazione().getNome())
			            .categoria(veicolo.getCategoria().getNome())
			            .colore(veicolo.getColore().getNome())
			            .dataCreazione(riga.getDataCreazione())
			            .marca(veicolo.getMarca().getNome())
			            .modello(veicolo.getModello())
			            .prezzo(veicolo.getPrezzo())
			            .quantita(riga.getQuantita())
			            .veicoloID(veicolo.getId())
			            .tipoVeicolo(veicolo.getTipoVeicolo().getNome())
			            .build();

			    })
			    .toList();
	}
	@Override
	public CarelloInfosDTO getCarelloInfos(Integer utenteID) throws Exception {
		log.debug("getCarelloInfos {}" ,utenteID);
		
		CarelloInfosDTO dto = new CarelloInfosDTO();
		if (carelloR.existsByUserId(utenteID)){
			Carello car = getCarello(utenteID);
			dto.setSize(car.getRigaCarello().size());
		} else {
			dto.setSize(0);
		}
		return dto;
	}
	
	@Transactional
	@Override
	public void setStatus(Integer utenteID, LockReq req) throws Exception {
		log.debug("setStatus {} / {}" ,utenteID, req);
		if (!carelloR.existsByUserId(utenteID)){
			throw new AcademyException("carello_empty_order");
		}
		Carello carello = getCarello(utenteID);
		if (carello.getRigaCarello().isEmpty()) {
			throw new AcademyException("carello_empty_order");
		}
		if ("cntrl".equalsIgnoreCase(req.getOper())) {
			if (carello.getStato() != req.getStato())
				throw new AcademyException("carello_stato_invalid");
			return;
		}

		/*
		 * block carello
		 */
		if (req.getStato() ==  StatoCarello.IN_ELABORAZIONE) {
			if (carello.getStato() != StatoCarello.ATTIVO)
				throw new AcademyException("carello_not_available");
		}
		if (req.getStato() ==  StatoCarello.ORDINE) {
			if (carello.getStato() != StatoCarello.IN_ELABORAZIONE)
				throw new AcademyException("carello_not_available");
		}
		carello.setStato(req.getStato());
		carelloR.save(carello);
	}

	@Transactional
	@Override
	public void unlock(Integer utenteID, LockReq req) throws Exception {
		log.debug("unlock {} / {}" ,utenteID, req);
		Carello carello = getCarello(utenteID);
		if (req.getDetailsDelete()) {
			log.debug("remove details");
			carello.getRigaCarello().clear();
		}
		carello.setStato(StatoCarello.ATTIVO);
		carelloR.save(carello);
		
	}
	
	
}
