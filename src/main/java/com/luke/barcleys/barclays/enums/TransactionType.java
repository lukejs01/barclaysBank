package com.luke.barcleys.barclays.enums;

public enum TransactionType {
    DEPOSIT,
    WITHDRAW;

    public static TransactionType fromString(String value) {
        for (TransactionType transactionType : TransactionType.values()) {
            if (transactionType.toString().equalsIgnoreCase(value)) {
                return transactionType;
            }
        }
        return null;
    }
}
