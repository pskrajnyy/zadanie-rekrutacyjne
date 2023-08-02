package com.nbp.task.nbp.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.nbp.task.nbp.client.nbp.NbpApiClient;
import com.nbp.task.nbp.client.nbp.dto.ResponseFromNbp;
import com.nbp.task.nbp.domain.RequestInformation;
import com.nbp.task.nbp.dto.CurrenciesRequestBody;
import com.nbp.task.nbp.exception.RecordNotFoundException;
import com.nbp.task.nbp.repository.RequestInformationRepository;

class CurrenciesServiceImplTest {
    @Mock
    private NbpApiClient nbpApiClient;
    @Mock
    private RequestInformationRepository requestInformationRepository;

    @InjectMocks
    private CurrenciesServiceImpl currenciesService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllRequestInformations() {
        // Given
        RequestInformation requestInformation = RequestInformation.builder()
                .currency("USD")
                .name("John")
                .date(ZonedDateTime.now())
                .rate(BigDecimal.valueOf(1.234))
                .build();

        RequestInformation requestInformation1 = RequestInformation.builder()
                .currency("EUR")
                .name("Alice")
                .date(ZonedDateTime.now())
                .rate(BigDecimal.valueOf(0.876))
                .build();

        List<RequestInformation> mockRequestInformations = Arrays.asList(requestInformation, requestInformation1);
        when(requestInformationRepository.findAll()).thenReturn(mockRequestInformations);

        // When
        List<RequestInformation> result = currenciesService.getAllRequestInformations();

        // Then
        assertEquals(2, result.size());
        assertEquals(requestInformation, result.get(0));
        assertEquals(requestInformation1, result.get(1));
    }

    @Test
    void testGetAllRequestInformations_EmptyList() {
        // Given
        when(requestInformationRepository.findAll()).thenReturn(Collections.emptyList());

        // When
        List<RequestInformation> result = currenciesService.getAllRequestInformations();

        // Then
        assertEquals(0, result.size());
    }

    @Test
    void testGetExchangeRate_Success() {
        // Given
        String currencyCode = "USD";
        String requester = "John";
        BigDecimal rateValue = BigDecimal.valueOf(1.234);

        ResponseFromNbp.Rate rate = new ResponseFromNbp.Rate("Dolar amerykanski", currencyCode, rateValue);
        ResponseFromNbp exchangeRates = new ResponseFromNbp("A", "148/A/NBP/2023", LocalDate.now(), new ArrayList<>(List.of(rate)));

        when(nbpApiClient.getExchangeRates()).thenReturn(Collections.singletonList(exchangeRates));

        // When
        CurrenciesRequestBody currenciesRequestBody = new CurrenciesRequestBody();
        currenciesRequestBody.setCurrencyCode(currencyCode);
        currenciesRequestBody.setRequester(requester);
        BigDecimal result = currenciesService.getExchangeRate(currenciesRequestBody);

        // Then
        assertEquals(rateValue, result);

        verify(requestInformationRepository).save(argThat(info ->
                info.getCurrency().equals(currencyCode) &&
                        info.getName().equals(requester) &&
                        info.getRate().equals(rateValue)
        ));
    }

    @Test
    void testGetExchangeRate_CurrencyNotFound() {
        // Given
        String currencyCode = "XYZ";
        String requester = "John";

        ResponseFromNbp.Rate rate = new ResponseFromNbp.Rate("Dolar amerykanski", "USD", BigDecimal.valueOf(1.234));
        ResponseFromNbp exchangeRates = new ResponseFromNbp("A", "148/A/NBP/2023", LocalDate.now(), new ArrayList<>(List.of(rate)));

        when(nbpApiClient.getExchangeRates()).thenReturn(Collections.singletonList(exchangeRates));

        // When & Then
        CurrenciesRequestBody currenciesRequestBody = new CurrenciesRequestBody();
        currenciesRequestBody.setCurrencyCode(currencyCode);
        currenciesRequestBody.setRequester(requester);
        assertThrows(RecordNotFoundException.class, () -> currenciesService.getExchangeRate(currenciesRequestBody));
    }
}