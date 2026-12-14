package com.betacom.ca.rest;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import com.betacom.ca.dto.output.ResponseDTO;
import com.betacom.ca.dto.output.UtenteDTO;
import com.betacom.ca.exceptions.AcademyException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class UtenteClient {

    private final RestClient restClient;

    public UtenteClient(
            @Qualifier("gatewayRestClient") 
            RestClient restClient) {

        this.restClient = restClient;
    }

    public UtenteDTO getById() {

        try {
            ResponseEntity<UtenteDTO> response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                    .path("/rest/utente/user/findById")
                    .build()
                )
                .retrieve()
                .toEntity(UtenteDTO.class);
            if (response.getStatusCode().is2xxSuccessful()
                    && response.getBody() != null) {
                return response.getBody();
            }
            throw new AcademyException("utente_service_error");

        } catch (HttpClientErrorException e) {
        	log.debug("error {}" , e.getMessage());
        	
            ResponseDTO error = e.getResponseBodyAs(ResponseDTO.class);
            if (error != null && error.getMsg() != null) {
                throw new AcademyException(error.getMsg());
            }
            throw new AcademyException("utente_service_error");
        }
        
    }
}
