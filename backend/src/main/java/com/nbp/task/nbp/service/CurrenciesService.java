package com.nbp.task.nbp.service;

import java.math.BigDecimal;
import java.util.List;

import com.nbp.task.nbp.domain.RequestInformation;

public interface CurrenciesService {
    List<RequestInformation> getAllRequestInformations();
    BigDecimal getExchangeRate(String currencyCode, String requester);
}
