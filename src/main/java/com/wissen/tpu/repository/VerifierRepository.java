package com.wissen.tpu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wissen.tpu.entity.Verifier;

public interface VerifierRepository extends JpaRepository<Verifier, String> {

	Verifier findByCode(String code);

}
