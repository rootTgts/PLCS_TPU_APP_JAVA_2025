package com.wissen.tpu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.wissen.tpu.entity.StatusEntity;

@Repository
public interface StatusEntityRepository extends JpaRepository<StatusEntity, String> {

	@Query(value = "SELECT * FROM status_entity WHERE pensioner_id = :pensionerId AND department = :department AND status ='A' ORDER BY request_id ASC LIMIT 1", nativeQuery = true)
	StatusEntity findFirstByPensionerIdAndDepartmentNative(@Param("pensionerId") String pensionerId,
			@Param("department") String department);

}
