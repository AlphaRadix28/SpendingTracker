package com.spendingTracker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicLong;

public class Transaction {

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id + "\n"+
                ", type=" + type +"\n"+
                ", amount=" + amount +"\n"+
                ", date=" + date +"\n"+
                ", category='" + category + '\'' +
                ", description='" + description + '\'' +
                '}';
    }

    private long id;
   private TransactionType type;
   private BigDecimal amount;
   private LocalDate date;
   private String description;
   private String category;
    private static final AtomicLong counter = new AtomicLong(0);


    public Transaction (
    TransactionType type,
    BigDecimal amount,
    LocalDate date, String category,
    String description
     ){
        this.id = counter.incrementAndGet();
        this.type = type;
        setAmount(amount);
        setDate(date);
        setDescription(description);
        setTransactionType(type);
        setcategory(category);

    }

    // Getters ---->>>>
    public BigDecimal getAmount(){
        return amount;

    }
    public long getId(){
    return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }
    public String getDescription(){
    return description; }
    public TransactionType type(){
    return type;}

    // Setteers ---->>>
    public void setDescription(String description){
        this.description = description;

    }

    public void setTransactionType (TransactionType type) {
       this.type = type ;

    }


    public void setDate (LocalDate date ){
        if(date == null){
            throw new IllegalArgumentException("Date cannot be empty");
        }
        this.date = date;

    }
    public void setcategory (String category){
        if( category == null || category.isBlank()){
            throw new IllegalArgumentException("Category cannot be empty");

        }

        this.category = category.trim();
    }
    public void setAmount ( BigDecimal amount){
        if(amount == null || amount.compareTo(BigDecimal.ZERO)  <= 0){
            throw new IllegalArgumentException("Amount must be Greater then zero");


        }
        this.amount= amount;

    }
}


