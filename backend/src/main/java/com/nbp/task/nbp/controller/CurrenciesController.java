package com.nbp.task.nbp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nbp.task.nbp.domain.RequestInformation;
import com.nbp.task.nbp.dto.CurrenciesRequestBody;
import com.nbp.task.nbp.service.CurrenciesService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("currencies")
public class CurrenciesController {
    private final CurrenciesService currenciesService;

    @GetMapping("requests")
    public ResponseEntity<List<RequestInformation>> getAllCurrencies() {
        return ResponseEntity.ok(currenciesService.getAllRequestInformations());
    }

    @PostMapping("get-current-currency-value-command")
    public ResponseEntity<?> getCurrentCurrencyValueCommand(@RequestBody CurrenciesRequestBody currenciesRequestBody) {
        return ResponseEntity.ok(currenciesService.getExchangeRate(currenciesRequestBody));
    }
}
