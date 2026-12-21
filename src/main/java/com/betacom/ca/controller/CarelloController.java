package com.betacom.ca.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.betacom.ca.dto.input.CarelloReq;
import com.betacom.ca.dto.input.LockReq;
import com.betacom.ca.dto.input.ValidationGroups;
import com.betacom.ca.dto.output.ResponseDTO;
import com.betacom.ca.enums.StatoCarello;
import com.betacom.ca.services.interfaces.ICarelloServices;
import com.betacom.ca.services.interfaces.IMessageServices;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("rest/carello")
public class CarelloController {

	private final ICarelloServices carS;
	private final IMessageServices msgS;
	
	@PostMapping("/user/addRiga")
	public ResponseEntity<ResponseDTO> addRiga(
			@AuthenticationPrincipal(expression = "claims['userId']") Long id,
			@RequestBody(required = true) @Validated(ValidationGroups.Create.class) CarelloReq req) throws Exception {

		ResponseDTO r = new ResponseDTO();
		carS.addRiga(id.intValue(),req);
		r.setMsg(msgS.get("rest_created"));
		return ResponseEntity.ok(r);
	}
	
	@GetMapping("/user/list")
	public ResponseEntity<Object> list(@AuthenticationPrincipal(expression = "claims['userId']") Long id) throws Exception{
		return ResponseEntity.ok(carS.getCarelloUtente(id.intValue()));
	}

	@GetMapping("/user/getSize")
	public ResponseEntity<Object> getSize(@AuthenticationPrincipal(expression = "claims['userId']") Long id) throws Exception{
		return ResponseEntity.ok(carS.getCarelloInfos(id.intValue()));
	}

	@PatchMapping("/user/updateRiga")
	public ResponseEntity<ResponseDTO> updateRiga(
			@AuthenticationPrincipal(expression = "claims['userId']") Long id,
			@RequestBody(required = true) @Validated(ValidationGroups.Update.class) CarelloReq req) throws Exception {
		ResponseDTO r = new ResponseDTO();
		carS.updateRiga(id.intValue(),req);
		r.setMsg(msgS.get("rest_updated"));
		return ResponseEntity.ok(r);
	}

	@DeleteMapping("/user/deleteRiga/{idRiga}")
	public ResponseEntity<ResponseDTO> delete(
			@AuthenticationPrincipal(expression = "claims['userId']") Long id,
			@PathVariable(required = true) Integer idRiga) throws Exception {
		ResponseDTO r = new ResponseDTO();
		carS.deleteRiga(id.intValue(),idRiga);
		r.setMsg(msgS.get("rest_deleted"));
		return ResponseEntity.ok(r);
	}

	@PatchMapping("/user/setStatus")
	public ResponseEntity<ResponseDTO> updateRiga(
			@AuthenticationPrincipal(expression = "claims['userId']") Long id,
			@RequestBody(required = true)  LockReq req) throws Exception {
		ResponseDTO r = new ResponseDTO();
		carS.setStatus(id.intValue(), req);
		r.setMsg(msgS.get("rest_updated"));
		return ResponseEntity.ok(r);
	}

	@PatchMapping("/user/unlock")
	public ResponseEntity<ResponseDTO> unlock(
			@AuthenticationPrincipal(expression = "claims['userId']") Long id,
			@RequestBody(required = true)  LockReq req) throws Exception {
		ResponseDTO r = new ResponseDTO();
		carS.unlock(id.intValue(), req);
		r.setMsg(msgS.get("rest_updated"));
		return ResponseEntity.ok(r);
	}

}
