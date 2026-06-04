package com.example.bank.api;

import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.bank.api.dto.StatementLine;
import com.example.bank.infrastructure.TransactionEntity;
import com.example.bank.infrastructure.TransactionRepository;

/**
 * @author nasiba_huseynova
 *
 */

@RestController
@RequestMapping("/account")
public class StatementController {
private final TransactionRepository repository;

    public StatementController(TransactionRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/statement")
    public Page<StatementLine> getStatement(
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<TransactionEntity> result;

        if (from != null && to != null) {
            result = repository.findByDateBetween(
                    LocalDate.parse(from),
                    LocalDate.parse(to),
                    pageable
            );
        } else {
            result = repository.findAllByOrderByDateDesc(pageable);
        }

        return result.map(this::toStatement);
    }

    private StatementLine toStatement(TransactionEntity t) {
        Integer credit = t.getOperation().equals("DEPOSIT") ? t.getAmount() : null;
        Integer debit  = t.getOperation().equals("WITHDRAW") ? t.getAmount() : null;

        return new StatementLine(
                t.getDate(),
                credit,
                debit,
                t.getBalance()
        );
    }

}