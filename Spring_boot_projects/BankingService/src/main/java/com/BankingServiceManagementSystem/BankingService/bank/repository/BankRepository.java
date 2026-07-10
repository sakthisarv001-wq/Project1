package com.BankingServiceManagementSystem.BankingService.bank.repository;

import com.BankingServiceManagementSystem.BankingService.bank.entity.BankEntity;
import com.BankingServiceManagementSystem.BankingService.transcation.entity.TransactionHistoryEntity;
import com.BankingServiceManagementSystem.BankingService.transcation.repository.TransactionHistoryRepository;
import com.BankingServiceManagementSystem.BankingService.transcation.TransactionType;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Repository
public class BankRepository {


    @Autowired
    TransactionHistoryRepository transfer;

    private ArrayList<BankEntity> entity;

    @PostConstruct
    public void defaultValue(){
        entity = new ArrayList<>(List.of(
                new BankEntity(101,
                        005101501234L,
                        5000.0,
                        new ArrayList<>(List.of(new TransactionHistoryEntity(101,
                                005101501234L,
                                 TransactionType.DEPOSIT,
                                5000.0,
                                LocalDateTime.now()))))
        ));

        transfer.transaction.
                add(
                new TransactionHistoryEntity(
                        101,
                        005101501234L,
                        TransactionType.DEPOSIT,
                        5000.0,
                        LocalDateTime.now()
                )
        );
    }

    public boolean createAccount(BankEntity bank){
        boolean isthere = entity.stream().anyMatch(person -> person.getId().equals(bank.getId()));
        if(isthere){
            return false;
        }
        entity.add(bank);
        transfer(bank.getTransactionstatus().stream().map(type -> type.getType()),bank);

        return true;
    }

    private void transfer(Stream<TransactionType> transactionTypeStream , BankEntity bank) {
        String type = transactionTypeStream
                .map(Enum::name)
                .findFirst()
                .orElse("");


        transfer.transaction.add(
                new TransactionHistoryEntity(
                        bank.getId(),
                        bank.getAccNo(),
                        TransactionType.valueOf(type),
                        bank.getBalance(),
                        LocalDateTime.now())
        );
    }

    public boolean withdrawal(Integer id, Double amount){
        boolean idthere = entity.stream().anyMatch(person -> person.getId().equals(id));
        if(idthere){
            entity.stream().filter(person -> person.getId().equals(id) && person.getBalance() != 0 && person.getBalance() >= amount).
                    forEach(person -> person.setBalance(person.getBalance() - amount));
            entity.stream().filter(person -> person.getId().equals(id)).forEach(e-> transfer.addDetails(new TransactionHistoryEntity(id, e.getAccNo(), TransactionType.WITHDRAWAL, amount,LocalDateTime.now())));
        }
        return idthere;
    }


    public boolean deposit(Integer id, Double amount){
        boolean idthere = entity.stream().anyMatch(person -> person.getId().equals(id));
        if(idthere){
            entity.stream().filter(person -> person.getId().equals(id)).forEach(person -> person.setBalance(person.getBalance() + amount));
            entity.stream().filter(person -> person.getId().equals(id)).forEach(e -> transfer.addDetails(new TransactionHistoryEntity(id, e.getAccNo(), TransactionType.DEPOSIT,amount,LocalDateTime.now())));
        }
        return idthere;
    }

    public List<BankEntity> viewAllDetails(Integer id){
        boolean idthere = entity.stream().anyMatch(person -> person.getId().equals(id));
        List<BankEntity> details = new ArrayList<>();
        if(idthere){
            details = entity.stream().filter(person -> person.getId().equals(id)).toList();
        }
      return details;
    }

    public List<TransactionHistoryEntity> viewTransaction(Integer id){
        return transfer.transactionDetails(id);
    }

    public ArrayList<BankEntity> viewAll(){
        return entity;
    }

}
