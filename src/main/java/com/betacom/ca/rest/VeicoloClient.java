package com.betacom.ca.rest;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import com.betacom.ca.dto.output.ResponseDTO;
import com.betacom.ca.dto.output.VeicoloDTO;
import com.betacom.ca.exceptions.AcademyException;

@Component
public class VeicoloClient {

    private final RestClient restClient;

    public VeicoloClient(
            @Qualifier("gatewayRestClient") 
            RestClient restClient) {

        this.restClient = restClient;
    }

    public VeicoloDTO getById(Integer id) {

        try {
            ResponseEntity<VeicoloDTO> response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                    .path("/rest/veicolo/public/getById")
                    .queryParam("id", id)
                    .build()
                )
                .retrieve()
                .toEntity(VeicoloDTO.class);
            if (response.getStatusCode().is2xxSuccessful()
                    && response.getBody() != null) {
                return response.getBody();
            }
            throw new AcademyException("veicolo_service_error");

        } catch (HttpClientErrorException e) {
            ResponseDTO error = e.getResponseBodyAs(ResponseDTO.class);
            if (error != null && error.getMsg() != null) {
                throw new AcademyException(error.getMsg());
            }
            throw new AcademyException("veicolo_service_error");
        }
        
    }
}
