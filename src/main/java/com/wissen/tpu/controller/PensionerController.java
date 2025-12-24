package com.wissen.tpu.controller;

import java.util.HashMap;
import java.util.Map;

import javax.validation.Valid;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wissen.tpu.dto.ApiResponse;
import com.wissen.tpu.dto.PensinorRegRequest;
import com.wissen.tpu.dto.PensionerDTO;
import com.wissen.tpu.dto.ReceiptRequest;
import com.wissen.tpu.dto.SearchRequest;
import com.wissen.tpu.dto.ServiceResponse;
import com.wissen.tpu.dto.StatusRequest;
import com.wissen.tpu.service.PensionerService;

@RestController
@RequestMapping("/api/tpu/pensioners")
public class PensionerController {
	private static final Log logger = LogFactory.getLog(PensionerController.class);

	@Autowired
	private PensionerService pensionerService;

	@PostMapping("/searchPensioner")
	public ResponseEntity<ApiResponse<PensionerDTO>> searchPensioner(@RequestBody @Valid SearchRequest request) {
		// logger.info("Request from Tapp /n " + request);
		logger.info(
				"Searching pensioner with PAN: " + request.getPanNo() + ", Pensioner ID: " + request.getPensionerId());

		ServiceResponse pensioner = pensionerService.searchPensioner(request);

		if ("01".equalsIgnoreCase(pensioner.getErrorCode())) {
			logger.warn("Pensioner not found for PAN No: " + request.getPanNo() + " and Pensioner ID: "
					+ request.getPensionerId());
			ApiResponse<PensionerDTO> response = new ApiResponse<>("FAILURE",
					"Pensioner not found for the given Details", null);
			response.setRequestId(request.getRequestId());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		} else if ("02".equalsIgnoreCase(pensioner.getErrorCode())) {
			logger.warn("Pensioner not found for PAN No: " + request.getPanNo() + " and Pensioner ID: "
					+ request.getPensionerId());
			ApiResponse<PensionerDTO> response = new ApiResponse<>("FAILURE", pensioner.getErrorMessage(), null);
			response.setRequestId(request.getRequestId());
			return ResponseEntity.status(HttpStatus.ALREADY_REPORTED).body(response);

		}

		logger.info("Pensioner found successfully for PAN No: " + request.getPanNo() + " and Pensioner ID: "
				+ request.getPensionerId());

		ApiResponse<PensionerDTO> response = new ApiResponse<>("OK", "successful", pensioner.getPensioner());
		response.setRequestId(request.getRequestId());
		// logger.info("Response To Tapp /n " + response);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<Object>> registerPensioner(@RequestBody PensinorRegRequest request) {
		// logger.info("Request from Tapp /n " + request);
		logger.info("Registering pensioner with Request ID: " + request.getRequestId());

		if (request.getRequestId() == null || request.getRequestId().isEmpty()) {
			logger.error("Request ID is mandatory but was not provided");
			ApiResponse<Object> errorResponse = new ApiResponse<>("FAILURE", "Request ID is mandatory", null);
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
		}

		try {
			Map<String, String> serviceResponse = pensionerService.registerPensioner(request);
			ApiResponse<Object> apiResponse;

			if ("Matched".equalsIgnoreCase(serviceResponse.get("PhotoMatchStatus"))) {
				logger.info("Pensioner registration successful for Request ID: " + request.getRequestId());
				apiResponse = new ApiResponse<>(request.getRequestId(), "OK", "successful", serviceResponse);
			} else {
				logger.warn("Pensioner registration failed for Request ID: " + request.getRequestId());
				apiResponse = new ApiResponse<>(request.getRequestId(), "NOT OK",
						"Photo Not Matched Please Contact Verifier " + serviceResponse.get("verifierMobile"),
						serviceResponse);
			}
			// logger.info("Response To Tapp /n " + apiResponse);
			return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
		} catch (Exception e) {
			logger.error("Error occurred during pensioner registration for Request ID: " + request.getRequestId(), e);
			ApiResponse<Object> errorResponse = new ApiResponse<>("FAILURE", "Internal server error", null);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
	}

	@PostMapping("/status")
	public ResponseEntity<Map<String, Object>> getStatus(@RequestBody @Valid StatusRequest request) {
		// Create the response data
		Map<String, String> data = pensionerService.checkStatus(request);

		Map<String, Object> response = new HashMap<>();

		if (!"NA".equalsIgnoreCase((String) data.get("status"))) {
			response.put("status", "OK");
			response.put("message", "Successful");
			response.put("data", data);
		} else {
			response.put("status", "Not OK");
			response.put("message", "Un Successful");
			response.put("data", data);
		}

		return ResponseEntity.ok(response);
	}

	@PostMapping("/GetReceipt")
	public ResponseEntity<Map<String, Object>> getDocument(@RequestBody @Valid ReceiptRequest request) {
		// Create the response data
		Map<String, String> data = pensionerService.getDocumentDetails(request);

		Map<String, Object> response = new HashMap<>();
		response.put("status", "OK");
		response.put("message", "Successful");
		response.put("data", data);

		// Return the response
		return ResponseEntity.ok(response);
	}

}
