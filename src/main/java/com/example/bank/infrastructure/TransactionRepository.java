package com.example.bank.infrastructure;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author nasiba_huseynova
 *
 */

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {
	Page<TransactionEntity> findAllByOrderByDateDesc(Pageable pageable);

	Page<TransactionEntity> findByDateBetween(LocalDate start, LocalDate end, Pageable pageable);
}