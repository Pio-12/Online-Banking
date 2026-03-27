package com.example.Account_service.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Account_service.Entity.Accounts;
import com.example.Account_service.Service.AccountsService;

@RestController
@RequestMapping("/accounts")
public class AccountsController {
	@Autowired
	private AccountsService accountsService;
	
	
	@PostMapping("/create")
	public Accounts createAccount(@RequestHeader("userId") String userId) {
	    return accountsService.createAccount(userId);
	}
	
	@GetMapping("/user/{userId}")
	public List<Accounts> getAccountByUserId(@PathVariable String userId) {
		return accountsService.getAccountByUserId(userId);
	}
	
	@GetMapping("/account/{accountNumber}")
	public Accounts getAccountByAccountNumber(@PathVariable String accountNumber) {
		return accountsService.getAccountByAccountNumber(accountNumber);
	}
	@PutMapping("/updateBalance")
	public Accounts updateBalance(@RequestParam String accountNumber, @RequestParam Double amount) {
		return accountsService.updateBalance(accountNumber, amount);
	}
	@DeleteMapping("/delete/{accountNumber}")
	public void deleteAccount(@PathVariable String accountNumber) {
		accountsService.deleteAccount(accountNumber);
	}
	@GetMapping("/all")
	public List<Accounts> getAllAccounts() {
		return accountsService.getAllAccounts();
	}
	

}
