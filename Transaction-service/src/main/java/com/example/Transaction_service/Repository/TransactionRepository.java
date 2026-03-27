package com.example.Transaction_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Transaction_service.Entity.Transactions;

public interface TransactionRepository extends JpaRepository<Transactions, Long> {

}
