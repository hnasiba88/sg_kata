
package com.example.bank.api;
import com.example.bank.application.AccountCommandService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
public class CommandController {

    private final AccountCommandService service;

    public CommandController(AccountCommandService service) {
        this.service = service;
    }

    @PostMapping("/deposit")
    public void deposit(@RequestParam int amount) {
        service.deposit(amount);
    }

    @PostMapping("/withdraw")
    public void withdraw(@RequestParam int amount) {
        service.withdraw(amount);
    }
}
