package com.example.Transaction_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "account-service")
public interface AccountClient {

    @PutMapping("/accounts/updateBalance")
    void updateBalance(
        @RequestParam("accountNumber") String accountNumber,
        @RequestParam("amount") Double amount
    );
}
