package br.com.zenon.fraud;

import br.com.zenon.fraud.Transaction.*;

import java.math.BigDecimal;

public class Main {
    static void main() {
        Client clientOrigTransaction1 = new Client(
                "C1231006815",
                new BigDecimal("170136.0"),
                new BigDecimal("160296.36")
        );
        Client clientDestTransaction1 = new Client(
                "M1979787155",
                new BigDecimal("0.0"),
                new BigDecimal("0.0")
        );
        Transaction transaction1 = new Transaction(
                1,
                TransactionType.PAYMENT,
                new BigDecimal("9839.64"),
                clientOrigTransaction1,
                clientDestTransaction1,
                false,
                false
        );

        Client clientOrigTransaction2 = new Client(
                "C1280323807",
                new BigDecimal("850002.52"),
                new BigDecimal("0.0")
        );
        Client clientDestTransaction2 = new Client(
                "C873221189",
                new BigDecimal("6510099.11"),
                new BigDecimal("7360101.63")
        );
        Transaction transaction2 = new Transaction(
                743,
                TransactionType.CASH_OUT,
                new BigDecimal("850002.52"),
                clientOrigTransaction2,
                clientDestTransaction2,
                true,
                false
        );

        System.out.println(transaction1);
        System.out.println(transaction2);
    }
}
