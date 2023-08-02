package com.nbp.task.nbp.dto;

import lombok.Data;

@Data
public class CurrenciesRequestBody {
    private String currencyCode;
    private String requester;
}
