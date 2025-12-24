package com.wissen.tpu.repository;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class ApproverRepository {
	@Autowired
	EntityManager entityManager;

	public Object[] findDetailsByPensionerIdAndDept(String pensionerId, String dept) {
	    String st = "SELECT aa.created_date, aa.approver_status FROM approver_audit aa WHERE aa.pensioner_id=:pensionerId AND aa.department=:dept";

	    Query query = entityManager.createNativeQuery(st);
	    query.setParameter("pensionerId", pensionerId);
	    query.setParameter("dept", dept); // Correct parameter name
	    Object[] result = (Object[]) query.getSingleResult();
	    return result;
	}


}
