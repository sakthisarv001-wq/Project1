package com.BankingServiceManagementSystem.BankingService.bank.entity;

import com.BankingServiceManagementSystem.BankingService.transcation.entity.TransactionHistoryEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class BankEntity {

    private Integer id;
    private Long accNo;
    private Double balance;
    private ArrayList<TransactionHistoryEntity> transactionstatus;

    public BankEntity(){}

    public BankEntity(Integer id, Long accNo, Double balance, ArrayList<TransactionHistoryEntity> transactionstatus) {
        this.id = id;
        this.accNo = accNo;
        this.balance = balance;
        this.transactionstatus = transactionstatus;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Long getAccNo() {
        return accNo;
    }

    public void setAccNo(Long accNo) {
        this.accNo = accNo;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public ArrayList<TransactionHistoryEntity> getTransactionstatus() {
        return transactionstatus;
    }

    public void setTransactionstatus(ArrayList<TransactionHistoryEntity> transactionstatus) {
        this.transactionstatus = transactionstatus;
    }
}
