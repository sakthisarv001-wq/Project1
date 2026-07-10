package com.BankingServiceManagementSystem.BankingService.bank.service;

import com.BankingServiceManagementSystem.BankingService.bank.entity.BankEntity;
import com.BankingServiceManagementSystem.BankingService.transcation.entity.TransactionHistoryEntity;

import java.util.ArrayList;
import java.util.List;

public interface BankServiceHead {
public String create(BankEntity bank);
public String withdraw(Integer id ,Double amount);
public String deposit(Integer id ,Double amount );
public List<BankEntity> viewDetails(Integer id);
public List<TransactionHistoryEntity> viewTransaction(Integer id);
public ArrayList<BankEntity> viewAll();
}
