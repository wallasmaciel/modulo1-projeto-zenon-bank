package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(
        int step,
        TransactionType type,
        BigDecimal amount,
        Client clientOrig,
        Client clientDest,
        boolean fraud,
        boolean flaggedFraud
) {
    public enum TransactionType {
        CASH_IN,
        CASH_OUT,
        DEBIT,
        PAYMENT,
        TRANSFER
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "step=" + step +
                ", type=" + type +
                ", amount=" + amount +
                ", clientOrig=" + clientOrig +
                ", clientDest=" + clientDest +
                ", fraud=" + fraud +
                ", flaggedFraud=" + flaggedFraud +
                '}';
    }
}
