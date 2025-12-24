package com.wissen.tpu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wissen.tpu.dto.MatchedDetails;
import com.wissen.tpu.repository.RegistrationPensionerRepository;
import com.wissen.tpu.repository.VerifierRepository;

@Service
public class VerifierService {
	@Autowired
	private VerifierRepository repository;
	@Autowired
	RegistrationPensionerRepository registrationPensionerRepository;

//	@Autowired
//	private PasswordEncoder passwordEncoder;
//
//	public String login(String code, String password) {
//		Verifier user = repository.findByCode(code);
//		if (user == null) {
//			return "User not found";
//		}
//
//		if (!passwordEncoder.matches(password, user.getPassword())) {
//			return "Invalid password";
//		}
//
////		if (!user.isPasswordChanged()) {
////			return "Default password, please change your password";
////		}
//
//		return "Login successful";
//	}
//
//	public String changePassword(String code, String oldPassword, String newPassword) {
//		Verifier user = repository.findByCode(code);
//		if (user == null) {
//			return "User not found";
//		}
//
//		if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
//			return "Invalid old password";
//		}
//
//		user.setPassword(passwordEncoder.encode(newPassword));
//		user.setPasswordChanged(true);
//		repository.save(user);
//
//		return "Password changed successfully";
//	}
//
//	public String generateBcrypt(String text) {
//
//		return passwordEncoder.encode(text);
//	}

	public List<MatchedDetails> getPensionersByVerifyingOfficerCode(String verifyingOfficerCode) {
		return null;
//		List<Object[]> result = registrationPensionerRepository
//				.findPensionersByVerifyingOfficerCode(verifyingOfficerCode);
//
//		List<MatchedDetails> detailsList = new ArrayList<>();
//
//		for (Object[] row : result) {
//			MatchedDetails details = new MatchedDetails();
//			details.setPensionerId(row[0] != null ? row[0].toString() : null);
//			details.setPanNo(row[1] != null ? row[1].toString() : null);
//			details.setPensionerName(row[2] != null ? row[2].toString() : null);
//			details.setDgStatus(row[3] != null ? row[3].toString() : null);
//			details.setPhotoMatchStatus(row[4] != null ? row[4].toString() : null);
//			details.setPhotoMatchScore(row[5] != null ? Double.parseDouble(row[5].toString()) : null);
//			details.setStatus(row[6] != null ? row[6].toString() : null);
//
//			detailsList.add(details);
//		}
//
//		return detailsList;
//	}
 
}}
