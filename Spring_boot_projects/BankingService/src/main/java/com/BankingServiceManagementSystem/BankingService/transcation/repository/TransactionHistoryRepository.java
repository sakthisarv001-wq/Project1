package com.BankingServiceManagementSystem.BankingService.transcation.repository;

import com.BankingServiceManagementSystem.BankingService.transcation.entity.TransactionHistoryEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TransactionHistoryRepository {

    public ArrayList<TransactionHistoryEntity> transaction = new ArrayList<>();
    private List<TransactionHistoryEntity> transfer = new ArrayList<>();

    public List<TransactionHistoryEntity> transactionDetails(Integer id){
        transfer =  transaction.stream().filter(person -> person.getId().equals(id)).toList();
       return transfer;
    }

    public boolean addDetails(TransactionHistoryEntity details){
      boolean isthere = transaction.stream().anyMatch(person-> person.getId().equals(details.getId()));
      if(isthere){
          transaction.add(details);
          return true;
      }
        return false;
    }

}
