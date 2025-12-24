package com.wissen.tpu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wissen.tpu.dto.MatchedDetails;
import com.wissen.tpu.service.VerifierService;

@RestController
@RequestMapping("/tpu/verifier")
public class VerifierController {
	@Autowired
	VerifierService service;

//	@PostMapping("/auth")
//	public ResponseEntity<String> login(@RequestParam String code, @RequestParam String password) {
//		String response = service.login(code, password);
//		if (response.equals("Login successful") || response.equals("Default password, please change your password")) {
//			return ResponseEntity.ok(response);
//		}
//		return ResponseEntity.status(401).body(response);
//	}
//
//	@PostMapping("/change-password")
//	public ResponseEntity<String> changePassword(@RequestParam String mobile, @RequestParam String oldPassword,
//			@RequestParam String newPassword) {
//		String response = service.changePassword(mobile, oldPassword, newPassword);
//		if (response.equals("Password changed successfully")) {
//			return ResponseEntity.ok(response);
//		}
//		return ResponseEntity.status(400).body(response);
//	}
//
//	@GetMapping("/generate-bcrypt/{text}")
//	public String generateBcrypt(@PathVariable String text) {
//		return service.generateBcrypt(text);
//	}

	@GetMapping("/by-officer/{verifyingOfficerCode}")
	public ResponseEntity<List<MatchedDetails>> getPensionersByVerifyingOfficerCode(
			@PathVariable String verifyingOfficerCode) {
		List<MatchedDetails> pensioners = service.getPensionersByVerifyingOfficerCode(verifyingOfficerCode);
		return ResponseEntity.ok(pensioners);
	}
//
//	@GetMapping("/by-officer/{pensionerId}")
//	public ResponseEntity<List<MatchedDetails>> getPensionersByPensionerId(@PathVariable String pensionerId) {
//
//		service.getPensionersById(pensionerId);
//		return null;
//
//	}
}
