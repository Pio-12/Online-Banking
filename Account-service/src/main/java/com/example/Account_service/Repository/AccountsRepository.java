package com.example.Account_service.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Account_service.Entity.Accounts;
@Repository
public interface AccountsRepository extends JpaRepository<Accounts, Long> {
	List<Accounts> findByUserId(String userId);
	Accounts findByAccountNumber(String accountNumber);

}
