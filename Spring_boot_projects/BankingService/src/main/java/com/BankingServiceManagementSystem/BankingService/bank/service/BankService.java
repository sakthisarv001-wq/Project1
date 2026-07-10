package com.BankingServiceManagementSystem.BankingService.bank.service;

import com.BankingServiceManagementSystem.BankingService.bank.entity.BankEntity;
import com.BankingServiceManagementSystem.BankingService.bank.repository.BankRepository;
import com.BankingServiceManagementSystem.BankingService.transcation.entity.TransactionHistoryEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
public class BankService implements BankServiceHead {

    @Autowired
    BankRepository bank;


    @Override
    public String create(BankEntity person) {
        if(bank.createAccount(person)){
            return "Saved";

        }
        return "Not Found";
    }

    @Override
    public String withdraw(Integer id ,Double amount) {

        if(bank.withdrawal(id, amount)){
            return "you have withdraw amount "+ amount+" successfully...";
        }
        return "Not Found";
    }

    @Override
    public String deposit(Integer id ,Double amount) {
        if(bank.deposit(id, amount)){
            return "you have deposited amount "+ amount+" successfully...";
        }
        return "Not Found";
    }

    @Override
    public List<BankEntity> viewDetails(Integer id) {
        List<BankEntity> details = bank.viewAllDetails(id);

        if(details == null){
            System.out.println("Not Found");
        }

        return details;
    }

    @Override
    public List<TransactionHistoryEntity> viewTransaction(Integer id) {
        List<TransactionHistoryEntity> transaction = bank.viewTransaction(id);

        if (transaction == null) {
            System.out.println("Not Found");
        }

        return transaction;
    }

    @Override
    public ArrayList<BankEntity> viewAll(){
        return bank.viewAll();
    }

}
