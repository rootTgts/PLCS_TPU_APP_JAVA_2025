package com.wissen.tpu.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Base64;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.wissen.tpu.dto.PensinorRegRequest;
import com.wissen.tpu.dto.PensionerDTO;
import com.wissen.tpu.dto.PensionerStatusDTO;
import com.wissen.tpu.dto.ReceiptRequest;
import com.wissen.tpu.dto.SearchRequest;
import com.wissen.tpu.dto.ServiceResponse;
import com.wissen.tpu.dto.StatusRequest;
import com.wissen.tpu.entity.RegistrationPensioner;
import com.wissen.tpu.entity.StatusEntity;
import com.wissen.tpu.exception.CustomExceptions;
import com.wissen.tpu.repository.ApproverRepository;
import com.wissen.tpu.repository.PensionerRepository;
import com.wissen.tpu.repository.RegistrationPensionerRepository;
import com.wissen.tpu.repository.StatusEntityRepository;
import com.wissen.tpu.utils.Utils;

@Service
public class PensionerService {

	private static final Log logger = LogFactory.getLog(PensionerService.class); // Use PensionerService logger
	@Autowired
	private PhotoMatching photoMatching;

	@Autowired
	private PensionerRepository pensionerRepository;
	@Autowired
	private StatusEntityRepository statusRepository;

	@Autowired
	private Utils utils;

	@Autowired
	private RegistrationPensionerRepository pensionerReqRepository;
	@Autowired
	ApproverRepository approverRepository;

	@Value("${image.base.path}")
	private String imageBasePath;

	public ServiceResponse searchPensioner(SearchRequest request) {

		ServiceResponse response = new ServiceResponse();
		logger.info("Searching pensioner with PAN No: " + request.getPanNo() + " and Pensioner FP ID: "
				+ request.getPensionerId());

		List<RegistrationPensioner> AlreadyAvailable = pensionerReqRepository
				.findByPensionerId(request.getPensionerId(), request.getDeptcode());

		if (AlreadyAvailable.size() >= 1) {
			response.setErrorCode("02");
			response.setErrorMessage("Pensioner Details Already Submitted");
			response.setPensioner(null);
			return response;
		}

		PensionerDTO pensioner = pensionerRepository.searchPensioner(request);

		if (pensioner == null) {
			response.setPensioner(null);
			response.setErrorCode("01");
			response.setErrorMessage("Pensioner not found for the given Details");

			logger.warn("Pensioner not found for PAN No: " + request.getPanNo() + " and Pensioner FP ID: "
					+ request.getPensionerId());
			return response;
		} else {
			response.setPensioner(pensioner);
			response.setErrorCode("00");
			response.setErrorMessage("successful");
			RegistrationPensioner entity = new RegistrationPensioner();
			entity.setRequestId(request.getRequestId());
			entity.setDepartment(request.getDeptcode());
			entity.setStage("Stage1");
			entity.setPensionerId(request.getPensionerId());
			entity.setPanNo(pensioner.getPanNo());
			entity.setPensionerName(pensioner.getPensionerName());
			entity.setVerifierMobile(pensioner.getVerifyingOfficerMobileNo());
			pensionerReqRepository.save(entity);
			logger.info("Saving Pensioner with RequestID  " + request.getRequestId());
			logger.info("Pensioner found with PAN No: " + request.getPanNo() + " and Pensioner FP ID: "
					+ request.getPensionerId());
		}

		return response;
	}

	private String getPensionerImageAsBase64JPG(String department, String pensionerId) {
		String imagePath = imageBasePath + department + "/" + pensionerId + ".jpg"; // Assuming images are .jpg
		logger.info(
				"Attempting to fetch pensioner image for Pensioner ID: " + pensionerId + " from path: " + imagePath);

		File imageFile = new File(imagePath);
		if (!imageFile.exists()) {
			logger.error("Image not found for Pensioner ID: " + pensionerId);
			// throw new IllegalArgumentException("Image not found for pensionerId: " +
			// pensionerId);
			return null;
		}

		try {
			// Read file into byte array
			byte[] imageBytes = Files.readAllBytes(imageFile.toPath());

			// Encode to Base64
			logger.info("Successfully read and encoded the image for Pensioner ID: " + pensionerId);
			return Base64.getEncoder().encodeToString(imageBytes);
		} catch (IOException e) {
			logger.error("Error reading image file for Pensioner ID: " + pensionerId, e);
			// throw new RuntimeException("Error reading image file: " + e.getMessage(), e);
			return null;
		}
	}

	private String getPensionerImageAsBase64JPEG(String department, String pensionerId) {
		String imagePath = imageBasePath + department + "/" + pensionerId + ".jpeg"; // Assuming images are .jpg
		logger.info(
				"Attempting to fetch pensioner image for Pensioner ID: " + pensionerId + " from path: " + imagePath);

		File imageFile = new File(imagePath);
		if (!imageFile.exists()) {
			logger.error("Image not found for Pensioner ID: " + pensionerId);
			// throw new IllegalArgumentException("Image not found for pensionerId: " +
			// pensionerId);
			return null;
		}

		try {
			// Read file into byte array
			byte[] imageBytes = Files.readAllBytes(imageFile.toPath());

			// Encode to Base64
			logger.info("Successfully read and encoded the image for Pensioner ID: " + pensionerId);
			return Base64.getEncoder().encodeToString(imageBytes);
		} catch (IOException e) {
			logger.error("Error reading image file for Pensioner ID: " + pensionerId, e);
			// throw new RuntimeException("Error reading image file: " + e.getMessage(), e);
			return null;
		}
	}

	private String getPensionerImageAsBase64PNG(String department, String pensionerId) {
		String imagePath = imageBasePath + department + "/" + pensionerId + ".png"; // Assuming images are .jpg
		logger.info(
				"Attempting to fetch pensioner image for Pensioner ID: " + pensionerId + " from path: " + imagePath);

		File imageFile = new File(imagePath);
		if (!imageFile.exists()) {
			logger.error("Image not found for Pensioner ID: " + pensionerId);
			// throw new IllegalArgumentException("Image not found for pensionerId: " +
			// pensionerId);
			return null;
		}

		try {
			// Read file into byte array
			byte[] imageBytes = Files.readAllBytes(imageFile.toPath());

			// Encode to Base64
			logger.info("Successfully read and encoded the image for Pensioner ID: " + pensionerId);
			return Base64.getEncoder().encodeToString(imageBytes);
		} catch (IOException e) {
			logger.error("Error reading image file for Pensioner ID: " + pensionerId, e);
			// throw new RuntimeException("Error reading image file: " + e.getMessage(), e);
			return null;
		}
	}

	@SuppressWarnings("unused")
	public Map<String, String> registerPensioner(PensinorRegRequest request) {
		String inputPhotoUuid = UUID.randomUUID().toString();
		Map<String, String> map = new LinkedHashMap<>();
		Random rand = new Random();
		Optional<RegistrationPensioner> dbResponse = pensionerReqRepository.findById(request.getRequestId());
		RegistrationPensioner entity = dbResponse.get();
		String inputPhoto = request.getInputPhoto();

		String departmentPhoto = getPensionerImageAsBase64JPEG(entity.getDepartment(), "0" + request.getPensionerId());
		if (departmentPhoto == null) {
			departmentPhoto = getPensionerImageAsBase64JPEG(entity.getDepartment(), request.getPensionerId());
		}
		if (departmentPhoto == null) {
			departmentPhoto = getPensionerImageAsBase64PNG(entity.getDepartment(), "0" + request.getPensionerId());
		}
		if (departmentPhoto == null) {
			departmentPhoto = getPensionerImageAsBase64PNG(entity.getDepartment(), request.getPensionerId());
		}

		if (departmentPhoto == null) {
			departmentPhoto = getPensionerImageAsBase64JPG(entity.getDepartment(), "0" + request.getPensionerId());
		}
		if (departmentPhoto == null) {
			departmentPhoto = getPensionerImageAsBase64JPG(entity.getDepartment(), request.getPensionerId());
		}

		if (departmentPhoto == null) {

			entity.setInputPhotoUUID(inputPhotoUuid);
			map.put("PhotoMatchStatus", "Photo Not Matched");
			entity.setPhotoMatchStatus("Not_Matched");
			map.put("verifierMobile", entity.getVerifierMobile());
			map.put("dgMatchStatus", request.getDgStatus());
			return map;
		}

//		if (departmentPhoto.isEmpty() && departmentPhoto == null) {
//			map.put("verifierMobile", entity.getVerifierMobile());
//			map.put("photo", "Not Available ");
//
//		}

		Map<String, String> responseMatch = null;
		logger.info("Comparing input photo with department photo for Pensioner ID: " + request.getPensionerId());
		try {
			responseMatch = photoMatching.compare(inputPhoto, departmentPhoto);
		} catch (RuntimeException ex) {
			throw new CustomExceptions("Internal AWS Error Please Contact Administrator ");
		}

		// Logging the comparison result
		logger.info("Photo matching result for Pensioner ID: " + request.getPensionerId() + ": " + responseMatch);

		BeanUtils.copyProperties(request, entity);

		String percentage = responseMatch.get("similarity");
		int matchScore = (int) Double.parseDouble(percentage);

		if (matchScore > 80) {
			logger.info("Photo match for Pensioner ID: " + request.getPensionerId() + " is greater than 80%: "
					+ matchScore + "%");
			map.put("overAllStatus", "Successful");
			map.put("PhotoMatchStatus", "Matched");

			map.put("dgMatchStatus", request.getDgStatus());
			entity.setPhotoMatchStatus("Matched");
			entity.setPhotoMatchScore(matchScore + "");
			utils.createImage(inputPhotoUuid, inputPhoto, request.getPensionerId());
			entity.setInputPhotoUUID(inputPhotoUuid);
			entity.setStatus("Registered");
			map.put("inputPhoto", inputPhoto);
			map.put("departmentPhoto", departmentPhoto);
			map.put("status", "Registered");
			map.put("pensionerId", request.getPensionerId());
			map.put("pensionerName", entity.getPensionerName());
			map.put("panNo", entity.getPanNo());
			Date currentDate = new Date();
			// Define the desired date format
			SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
			// Format the date
			String formattedDate = formatter.format(currentDate);
			map.put("currentAuthenticationDate", formattedDate);
			map.put("deptcode", entity.getDepartment());
			String applicationNumber = entity.getDepartment().toUpperCase() + "/"
					+ String.format("%04d", rand.nextInt(10000)) + "/" + request.getPensionerId();
			map.put("applicationNumber", applicationNumber);
			entity.setApplicationNumber(applicationNumber);
			entity.setPanNo(entity.getPanNo());
			entity.setRe_marriage(request.getRe_marriage());
		} else {
			logger.warn("Photo match for Pensioner ID: " + request.getPensionerId() + " is less than 50%: " + matchScore
					+ "%");
			entity.setInputPhotoUUID(inputPhotoUuid);

			map.put("PhotoMatchStatus", "Photo Not Matched");
			entity.setPhotoMatchStatus("Not_Matched");
			map.put("verifierMobile", entity.getVerifierMobile());
			map.put("dgMatchStatus", request.getDgStatus());
		}
		entity.setStage("Stage2");

		logger.info("Saving registration details for Pensioner ID: " + request.getPensionerId());
		pensionerReqRepository.save(entity);

		return map;
	}

	/*
	 * public String chechStatusByPensionerIdOrPanNoOrApplicationNumber(String
	 * pensionerId, String panNo, String applicationNo) { Optional<String>
	 * applicantStatus = pensionerReqRepository
	 * .findStatusByIdOrPensionerIdOrApplicationNumber(pensionerId, panNo,
	 * applicationNo); if (applicantStatus.isPresent()) { return
	 * applicantStatus.get(); } else { return "Under Process"; }
	 * 
	 * }
	 */

	public Map<String, String> checkStatus(StatusRequest request) {
		Map<String, String> map = new LinkedHashMap<>();
		StatusEntity statusEntity = new StatusEntity();
		statusEntity.setRequestId(request.getRequestId());
		statusEntity.setDepartment(request.getDeptcode());

		PensionerStatusDTO status = new PensionerStatusDTO();

		if (request.getType().equalsIgnoreCase("PensionerID")) {
			statusEntity.setPensionerId(request.getNumber());
//			List<Object[]> results = pensionerReqRepository
//					.findPensionersWithVerifierAndApproverStatus(request.getNumber(), request.getDeptcode());

			RegistrationPensioner pensioner = pensionerReqRepository
					.findFirstByPensionerIdAndDepartment(request.getNumber(), request.getDeptcode());

			if (pensioner == null) {
				map.put("status", "NA");
				map.put("statusDescription", "NA");
				map.put("reason", "No Data Found With This Pensioner ID");
				return map;
			}

			if ("Approved".equalsIgnoreCase(pensioner.getApproverStatus())) {

				Object[] results = approverRepository.findDetailsByPensionerIdAndDept(request.getNumber(),
						request.getDeptcode());
				String approvedTime = (results[0] != null ? results[0].toString() : null);
				String approvedStatus = (results[1] != null ? results[1].toString() : null);
				if (approvedStatus.equalsIgnoreCase("Approved")) {
					statusEntity.setSubmittedTime(pensioner.getCreatedTime() + "");
					map.put("approvalDate", GenerateDateFormat(approvedTime));
					map.put("submitDate", GenerateDateFormat(pensioner.getCreatedTime() + ""));
					map.put("status", "A");
					map.put("statusDescription", "Approved");
					map.put("reason",
							"Photographs and Demographic Data is Approved with information available in the Records");
					statusEntity.setApprovedTime(approvedTime);
					statusEntity.setReason(
							"Photographs and Demographic Data is Approved with information available in the Records");
					statusEntity.setStatusDescription("Approved");
					statusEntity.setStatus("A");

					statusRepository.save(statusEntity);
					return map;

				}

			} else if ("Rejected".equalsIgnoreCase(pensioner.getApproverStatus())) {
				map.put("status", "R");
				map.put("statusDescription", "Rejected");
				map.put("reason",
						"Your Life Certificate is Rejected By Approver Reason is " + pensioner.getApproverRemark());

				statusEntity
						.setReason("Your Life Certificate is Rejected By Approver " + pensioner.getApproverRemark());
				statusEntity.setStatusDescription("Rejected");
				statusEntity.setStatus("R");
				statusRepository.save(statusEntity);
				return map;
			} else if ("Verified".equalsIgnoreCase(pensioner.getVerifierStatus())) {
				map.put("status", "V");
				map.put("statusDescription", "Verified");
				map.put("reason", "Verified your Details by Verifier");

				statusEntity.setReason(
						"Photographs and Demographic Data is verified with information available in the Records");
				statusEntity.setStatusDescription("Verified");
				statusEntity.setStatus("V");
				statusRepository.save(statusEntity);
				return map;
			} else if ("Rejected".equalsIgnoreCase(pensioner.getVerifierStatus())) {
				map.put("status", "R");
				map.put("statusDescription", "Rejected");
				map.put("reason",
						"Your Life Certificate is Rejected By verifier Reason is " + pensioner.getVerifierRemark());

				statusEntity
						.setReason("Your Life Certificate is Rejected By verifier " + pensioner.getVerifierRemark());
				statusEntity.setStatusDescription("Rejected");
				statusEntity.setStatus("R");
				statusRepository.save(statusEntity);
				return map;

			} else if ("Registered".equalsIgnoreCase(pensioner.getStatus())) {
				map.put("status", "S");
				map.put("statusDescription", "Submitted");
				map.put("reason", "Your Details Submitted for Life Certificate");

				statusEntity.setReason("Your Details Submitted for Life Certificate");
				statusEntity.setStatusDescription("Submitted");
				statusEntity.setStatus("S");
				statusRepository.save(statusEntity);
				return map;

			}
		} else {
			map.put("status", "NA");
			map.put("statusDescription", "NA");
			map.put("reason", "Please try with Pensioner ID");
			return map;

		}
		return map;

	}

	private String GenerateDateFormat(String dateTime) {
	    if (dateTime == null || dateTime.isEmpty()) {
	        throw new IllegalArgumentException("Invalid dateTime: null or empty");
	    }

	    // Formatter for the desired output
	    DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");

	    try {
	        // Input formatter with full milliseconds
	        DateTimeFormatter inputFormatter1 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
	        return LocalDateTime.parse(padMilliseconds(dateTime), inputFormatter1).format(outputFormatter);
	    } catch (DateTimeParseException e1) {
	        try {
	            // Input formatter with ISO-8601 format
	            DateTimeFormatter inputFormatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");
	            return LocalDateTime.parse(padMilliseconds(dateTime), inputFormatter2).format(outputFormatter);
	        } catch (DateTimeParseException e2) {
	            throw new IllegalArgumentException("Unsupported date format: " + dateTime);
	        }
	    }
	}

	// Helper method to normalize milliseconds
	private String padMilliseconds(String dateTime) {
	    if (dateTime.contains(".")) {
	        String[] parts = dateTime.split("\\.");
	        if (parts[1].length() < 3) {
	            return parts[0] + "." + String.format("%-3s", parts[1]).replace(' ', '0'); // Pad with zeros
	        }
	    }
	    return dateTime;
	}

	public Map<String, String> getDocumentDetails(ReceiptRequest request) {
		Map<String, String> map = new LinkedHashMap<>();
		StatusEntity statusResponse = statusRepository
				.findFirstByPensionerIdAndDepartmentNative(request.getPensionerId(), request.getDeptcode());
		if (statusResponse != null) {
			RegistrationPensioner AlreadyAvailable = pensionerReqRepository
					.findFirstByPensionerIdAndDepartment(request.getPensionerId(), request.getDeptcode());
			if (AlreadyAvailable != null) {
				String ppoid = pensionerRepository.getPPOId(request.getPensionerId(), request.getDeptcode());
				String inputImage = utils.getImageByUuid(AlreadyAvailable.getInputPhotoUUID(),
						AlreadyAvailable.getPensionerId());
				map.put("image", inputImage);
				map.put("pensionerName", AlreadyAvailable.getPensionerName().trim());
				map.put("ppoId", ppoid);
				map.put("panNo", AlreadyAvailable.getPanNo());
				map.put("approvalDate", GenerateDateFormat(statusResponse.getApprovedTime()));
				map.put("submitDate", GenerateDateFormat(statusResponse.getSubmittedTime()));
				map.put("referenceNo", AlreadyAvailable.getApplicationNumber());
				map.put("status", statusResponse.getStatus());
				map.put("pensionerId", statusResponse.getPensionerId());
				map.put("re_marriage", AlreadyAvailable.getRe_marriage());

			}
		} else {

		}

		return map;
	}

}
