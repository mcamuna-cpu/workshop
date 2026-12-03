package com.marlowefinch.ops;

import java.math.BigDecimal;
import java.time.LocalDate;

/** One-line stand-up summary: the four KPIs plus the worst carrier and the busiest ticket category. */
public record Summary(
        LocalDate from,
        LocalDate to,
        Double onTimeRate,
        long openTickets,
        BigDecimal revenue,
        long orders,
        String worstCarrier,
        String busiestTicketCategory) {
}
