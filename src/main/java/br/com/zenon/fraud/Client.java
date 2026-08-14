package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Client (
        String name,
        BigDecimal oldBalance,
        BigDecimal newBalance
) {
    @Override
    public String toString() {
        return "Client{" +
                "name=" + name +
                ", oldBalance=" + oldBalance +
                ", newBalance=" + newBalance +
                '}';
    }
}
