package com.wissen.tpu.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import com.wissen.tpu.dto.PensionerDTO;
import com.wissen.tpu.dto.SearchRequest;

@Repository
public class PensionerRepository {
	private static final Log logger = LogFactory.getLog(PensionerRepository.class);
	@Autowired
	private EntityManager entityManager;

	@Value("${targetTable}")
	private String table;

	public PensionerDTO searchPensioner(SearchRequest request) {
		String sql = "SELECT id, pensioner_fp_id, ppo_no, pensioner_name, date_of_birth, pensioner_type, pan_no, mobile_no, "
				+ "verifying_officer_code, verifying_officer_name, verifying_officer_mobile_no, approver_unit_code, "
				+ "approver_name, approver_mobile FROM " + table + " WHERE ";
		StringBuilder builder = new StringBuilder(sql);

		// Build the dynamic query
		if (request.getPensionerId() != null && !request.getPensionerId().isEmpty()) {
			builder.append("pensioner_fp_id = :pensionerFpId AND ");
		}
		if (request.getPanNo() != null && !request.getPanNo().isEmpty()) {
			builder.append("pan_no = :panNo AND ");
		}
		if (request.getDeptcode() != null && !request.getDeptcode().isEmpty()) {
			builder.append("deptCode = :deptCode AND ");
		}

		// Remove trailing 'AND'
		if (builder.toString().endsWith(" AND ")) {
			builder.setLength(builder.length() - 5);
		}

		logger.info("Generated Query: " + builder);

		javax.persistence.Query query = entityManager.createNativeQuery(builder.toString());

		// Set query parameters
		if (request.getPensionerId() != null && !request.getPensionerId().isEmpty()) {
			query.setParameter("pensionerFpId", request.getPensionerId());
		}
		if (request.getPanNo() != null && !request.getPanNo().isEmpty()) {
			query.setParameter("panNo", request.getPanNo());
		}
		if (request.getDeptcode() != null && !request.getDeptcode().isEmpty()) {
			query.setParameter("deptCode", request.getDeptcode());
		}

		try {
			Object[] result = (Object[]) query.getSingleResult();
			return new PensionerDTO(result[0] != null ? result[0].toString() : null, // id
					result[1] != null ? result[1].toString() : null, // pensioner_fp_id
					result[2] != null ? result[2].toString() : null, // ppo_no
					result[3] != null ? result[3].toString() : null, // pensioner_name
					result[4] != null ? result[4].toString() : null, // date_of_birth
					result[5] != null ? result[5].toString() : null, // pensioner_type
					result[6] != null ? result[6].toString() : null, // pan_no
					result[7] != null ? result[7].toString() : null, // mobile_no
					result[8] != null ? result[8].toString() : null, // verifying_officer_code
					result[9] != null ? result[9].toString() : null, // verifying_officer_name
					result[10] != null ? result[10].toString() : null, // verifying_officer_mobile_no
					result[11] != null ? result[11].toString() : null, // approver_unit_code
					result[12] != null ? result[12].toString() : null, // approver_name
					result[13] != null ? result[13].toString() : null // approver_mobile
			);
		} catch (NoResultException e) {
			logger.info("No results found for the given search criteria");
			return null;
		} catch (Exception e) {
			logger.error("Error executing searchPensioner query", e);
			throw new RuntimeException("An error occurred while fetching pensioner data", e);
		}
	}

	public PensionerDTO searchPensioner1(SearchRequest request) {
		String sql = "SELECT id, pensioner_fp_id, ppo_no, pensioner_name, date_of_birth, pensioner_type, pan_no, "
				+ "mobile_no, verifying_officer_code, verifying_officer_name, verifying_officer_mobile_no, "
				+ "approver_unit_code, approver_name, approver_mobile " + " FROM " + table + " WHERE "
				+ "(pensioner_fp_id = :pensionerFpId OR :pensionerFpId IS NULL OR :pensionerFpId = '') AND "
				+ "(pan_no = :panNo OR :panNo IS NULL OR :panNo = '')";
		javax.persistence.Query query = entityManager.createNativeQuery(sql);
		query.setParameter("pensionerFpId", request.getPensionerId());
		query.setParameter("panNo", request.getPanNo());
		// query.setParameter("pensionerName", request.getPensionerName());

		try {
			Object[] result = (Object[]) query.getSingleResult(); // Casting to Object[]
			// Map the result to PensionerDTO
			return new PensionerDTO(result[0] != null ? (String) result[0] : null, // id
					result[1] != null ? (String) result[1] : null, // pensioner_fp_id
					result[2] != null ? (String) result[2] : null, // ppo_no
					result[3] != null ? (String) result[3] : null, // pensioner_name
					result[4] != null ? (String) result[4] : null, // date_of_birth
					result[5] != null ? (String) result[5] : null, // pensioner_type
					result[6] != null ? (String) result[6] : null, // pan_no
					result[7] != null ? (String) result[7] : null, // mobile_no
					result[8] != null ? (String) result[8] : null, // verifying_officer_code
					result[9] != null ? (String) result[9] : null, // verifying_officer_name
					result[10] != null ? (String) result[10] : null, // verifying_officer_mobile_no
					result[11] != null ? (String) result[11] : null, // approver_unit_code
					result[12] != null ? (String) result[12] : null, // approver_name
					result[13] != null ? (String) result[13] : null // approver_mobile
			// result[14] != null ? (String) result[14] : null // photo_status
			);
		} catch (NoResultException e) {
			// If no result is found, return null
			return null;
		}
	}

	public Object[] searchForStatusByPensionerID(String pensionerID) {
		String jpql = "SELECT DISTINCT aa.pensionerId, rp.status, va.verifierStatus, aa.approverStatus, "
				+ "rp.created_time, aa.created_date " + "FROM RegistrationPensioner rp "
				+ "JOIN VerifierAudit va ON rp.pensionerId = va.pensionerId "
				+ "JOIN ApproverAudit aa ON rp.pensionerId = aa.pensionerId "
				+ "WHERE rp.photoMatchStatus = 'MATCHED' AND aa.pensionerId = :pensionerID";

		TypedQuery<Object[]> query = entityManager.createQuery(jpql, Object[].class);
		query.setParameter("pensionerID", pensionerID);

		try {
			// Execute query and fetch single result
			return query.getSingleResult();
		} catch (NoResultException e) {
			// If no result is found, return null
			return null;
		}
	}

	public String getPPOId(String pensionerFpId, String deptCode) {
		// Native SQL Query
		String sql = "SELECT ppo_no FROM pensioners_target WHERE pensioner_fp_id = :pensionerFpId AND deptCode = :deptCode";

		// Create a native query
		Query query = entityManager.createNativeQuery(sql);

		// Set parameters
		query.setParameter("pensionerFpId", pensionerFpId);
		query.setParameter("deptCode", deptCode);

		try {
			// Fetch single result
			return (String) query.getSingleResult();
		} catch (Exception e) {
			// Handle exceptions (e.g., no result, multiple results)
			e.printStackTrace();
			return null;
		}
	}

//	public Object[] findDetailsByPensionerIdAndDept(String pensionerId, String dept) {
//	    String st = "SELECT aa.created_date, aa.approver_status FROM approver_audit aa WHERE pensioner_id=:pensionerId AND department=:dept";
//
//	    Query query = entityManager.createNativeQuery(st);
//	    query.setParameter("pensionerId", pensionerId);
//	    query.setParameter("dept", dept); // Correct parameter name
//	    Object[] result = (Object[]) query.getSingleResult();
//	    return result;
//	}


}