package com.nbp.task.nbp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nbp.task.nbp.domain.RequestInformation;
import com.nbp.task.nbp.service.CurrenciesService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController("/currencies")
public class CurrenciesController {
    private final CurrenciesService currenciesService;

    @GetMapping("/requests")
    public ResponseEntity<List<RequestInformation>> getAllCurrencies() {
        return ResponseEntity.ok(currenciesService.getAllRequestInformations());
    }

    @PostMapping("/get-current-currency-value-command")
    public ResponseEntity<?> getCurrentCurrencyValueCommand(@RequestParam String currencyCode, @RequestParam String requester) {
        return ResponseEntity.ok(currenciesService.getExchangeRate(currencyCode, requester));
    }
}
