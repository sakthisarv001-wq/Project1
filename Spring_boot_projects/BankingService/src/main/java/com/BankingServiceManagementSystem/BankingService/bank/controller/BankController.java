package com.BankingServiceManagementSystem.BankingService.bank.controller;

import com.BankingServiceManagementSystem.BankingService.bank.entity.BankEntity;
import com.BankingServiceManagementSystem.BankingService.bank.service.BankService;
import com.BankingServiceManagementSystem.BankingService.transcation.entity.TransactionHistoryEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/bank")
public class BankController {

    @Autowired
    BankService service;

    @PostMapping("/save")
    public String create(@RequestBody BankEntity entity){
       return service.create(entity);
    }

    @PatchMapping("/withdraw")
    public String withdrawalProccess(@RequestParam int id, @RequestParam Double amount){
        return service.withdraw(id,amount);
    }

    @PatchMapping("/deposit")
    public String depositProccess(@RequestParam int id, @RequestParam Double amount){
        return service.deposit(id,amount);}

    @GetMapping("/view")
    public List<BankEntity> viewDetails(@RequestParam int id){
        return service.viewDetails(id);
    }

   @GetMapping("/transaction")
    public List<TransactionHistoryEntity> viewTransaction(@RequestParam int id) {
        return service.viewTransaction(id);
   }

   @GetMapping("/viewall")
    public ArrayList<BankEntity> viewAll(){ return service.viewAll();}

}
