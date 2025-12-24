package com.wissen.tpu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.wissen.tpu.entity.RegistrationPensioner;

@Repository
public interface RegistrationPensionerRepository extends JpaRepository<RegistrationPensioner, String> {

	@Query(value = "SELECT * FROM registration_pensioner t WHERE t.pensioner_id = :pensionerId AND t.department = :department "
			+ "AND t.photo_match_status = 'MATCHED' AND t.stage = 'Stage2'", nativeQuery = true)
	List<RegistrationPensioner> findByPensionerId(@Param("pensionerId") String pensionerId,
			@Param("department") String department);

//	@Query(value = "SELECT rp.pensioner_id, rp.pan_no, rp.dg_status, rp.pensioner_name, rp.photo_match_status, rp.photo_match_score, rp.status "
//			+ "FROM registration_pensioner rp " + "JOIN pensioners_target pt ON rp.pensioner_id = pt.pensioner_fp_id "
//			+ "WHERE pt.verifying_officer_code = :verifyingOfficerCode "
//			+ "AND rp.photo_match_status = 'MATCHED'", nativeQuery = true)
//	List<Object[]> findPensionersByVerifyingOfficerCode(@Param("verifyingOfficerCode") String verifyingOfficerCode);
//
//	@Query(value = "SELECT DISTINCT rp.pensioner_id, rp.pan_no, rp.pensioner_name, rp.dg_status, "
//			+ "rp.photo_match_status, rp.input_photo_uuid, rp.photo_match_score, rp.status "
//			+ "FROM registration_pensioner rp " + "JOIN pensioners_target pt ON rp.pensioner_id = pt.pensioner_fp_id "
//			+ "WHERE rp.pensioner_id = :pensionerId " + "AND rp.photo_match_status = 'MATCHED'", nativeQuery = true)
//	List<Object[]> findPensionersByPensionerIdAndStatus(@Param("pensionerId") String pensionerId);
//
//	@Query(value = "SELECT DISTINCT aa.pensioner_id AS pensionerId, rp.status AS status, "
//			+ "va.verifier_status AS verifierStatus, aa.approver_status AS approverStatus, "
//			+ "rp.created_time AS createdTime, aa.created_date AS createdDate " + "FROM registration_pensioner rp "
//			+ "JOIN verifier_audit va ON rp.pensioner_id = va.pensioner_id "
//			+ "JOIN approver_audit aa ON rp.pensioner_id = aa.pensioner_id "
//			+ "WHERE rp.photo_match_status = 'MATCHED' AND rp.pensioner_id = :pensionerId  and rp.department=:deptCode", nativeQuery = true)
//	List<Object[]> findPensionersWithVerifierAndApproverStatus(@Param("pensionerId") String pensionerId,
//			@Param("deptCode") String deptCode);

	RegistrationPensioner findByApplicationNumberAndDepCode(String applicationNo, String deptCode);

	RegistrationPensioner findByPanNoAndDepCode(String panNo, String deptCode);

	@Query(value = "SELECT * FROM registration_pensioner rp WHERE rp.pensioner_id = :pensionerId AND rp.department = :department AND rp.photo_match_status = 'Matched' LIMIT 1", 
		       nativeQuery = true)
		RegistrationPensioner findFirstByPensionerIdAndDepartment(@Param("pensionerId") String pensionerId,
		                                                          @Param("department") String department);


}
