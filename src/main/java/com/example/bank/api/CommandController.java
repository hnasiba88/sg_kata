package com.example.bank.api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bank.application.AccountCommandService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * @author nasiba_huseynova
 *
 */

@RestController
@RequestMapping("/account")
@Tag(name = "Account API", description = "Operations on bank account")
public class CommandController {

    private final AccountCommandService service;

    public CommandController(AccountCommandService service) {
        this.service = service;
    }

    @Operation(summary = "Deposit money")
    @ApiResponse(responseCode = "200", description = "Deposit successful")
    @PostMapping("/deposit")
    public void deposit(@RequestParam int amount) {
        service.deposit(amount);
    }

    @Operation(summary = "Withdraw money")
    @PostMapping("/withdraw")
    public void withdraw(@RequestParam int amount) {
        service.withdraw(amount);
    }
}

