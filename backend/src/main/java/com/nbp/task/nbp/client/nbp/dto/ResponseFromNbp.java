package com.nbp.task.nbp.client.nbp.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ResponseFromNbp(
        String table,
        String no,
        LocalDate effectiveDate,
        List<Rate> rates) {
    public record Rate(
            String currency,
            String code,
            BigDecimal mid
    ) {
    }
}
