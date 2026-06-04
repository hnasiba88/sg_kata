package com.example.bank.api;

import com.example.bank.application.AccountProjectionService;
import org.springframework.web.bind.annotation.*;

/**
 * @author nasiba_huseynova
 *
 */

@RestController
@RequestMapping("/account")
public class QueryController {

	private final AccountProjectionService service;

	public QueryController(AccountProjectionService service) {
		this.service = service;
	}

	@GetMapping("/balance")
	public int balance() {
		return service.getBalance();
	}
}
