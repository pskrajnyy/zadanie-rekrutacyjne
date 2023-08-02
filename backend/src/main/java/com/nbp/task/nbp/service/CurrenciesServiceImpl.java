package com.nbp.task.nbp.service;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.nbp.task.nbp.client.nbp.NbpApiClient;
import com.nbp.task.nbp.client.nbp.dto.ResponseFromNbp;
import com.nbp.task.nbp.domain.RequestInformation;
import com.nbp.task.nbp.dto.CurrenciesRequestBody;
import com.nbp.task.nbp.exception.RecordNotFoundException;
import com.nbp.task.nbp.repository.RequestInformationRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class CurrenciesServiceImpl implements CurrenciesService {
    private final NbpApiClient nbpApiClient;
    private final RequestInformationRepository requestInformationRepository;

    @Override
    public List<RequestInformation> getAllRequestInformations() {
        return requestInformationRepository.findAll();
    }

    @Override
    public BigDecimal getExchangeRate(CurrenciesRequestBody currenciesRequestBody) {
        ResponseFromNbp exchangeRates = nbpApiClient.getExchangeRates().get(0);

        Optional<ResponseFromNbp.Rate> optionalRate = exchangeRates.rates().stream()
                .filter(rate -> rate.code().equals(currenciesRequestBody.getCurrencyCode()))
                .findFirst();

        if (optionalRate.isPresent()) {
            RequestInformation requestInformation = RequestInformation.builder()
                    .currency(currenciesRequestBody.getCurrencyCode())
                    .name(currenciesRequestBody.getRequester())
                    .date(ZonedDateTime.now())
                    .rate(optionalRate.get().mid())
                    .build();
            requestInformationRepository.save(requestInformation);
            return optionalRate.get().mid();
        } else {
            throw new RecordNotFoundException("Currency code not found");
        }
    }
}
