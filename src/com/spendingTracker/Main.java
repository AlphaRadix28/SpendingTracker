package com.spendingTracker;
import com.spendingTracker.Transaction;
import com.spendingTracker.TransactionType;

import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args){
        Transaction t1 = new Transaction(
            TransactionType.EXPENSE,
            new BigDecimal("500.00"),
            LocalDate.now(),
            "Food",
            "Lunch");

        System.out.println(t1.type());
        System.out.println(t1);

}
}

