package com.nbp.task.nbp.service;

import java.math.BigDecimal;
import java.util.List;

import com.nbp.task.nbp.domain.RequestInformation;
import com.nbp.task.nbp.dto.CurrenciesRequestBody;

public interface CurrenciesService {
    List<RequestInformation> getAllRequestInformations();
    BigDecimal getExchangeRate(CurrenciesRequestBody currenciesRequestBody);
}
