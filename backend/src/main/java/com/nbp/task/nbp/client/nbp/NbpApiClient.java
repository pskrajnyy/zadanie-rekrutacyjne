package com.nbp.task.nbp.client.nbp;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.nbp.task.nbp.client.nbp.dto.ResponseFromNbp;

@FeignClient(name = "nbpApi", url = NbpApiClient.URL)
public interface NbpApiClient {

    String URL = "http://api.nbp.pl";
    String API_EXCHANGE_RATES_TABLES_A = "/api/exchangerates/tables/A?format=json";

    @GetMapping(API_EXCHANGE_RATES_TABLES_A)
    List<ResponseFromNbp> getExchangeRates();
}
