package com.BankingServiceManagementSystem.BankingService.transcation.entity;

import com.BankingServiceManagementSystem.BankingService.transcation.TransactionType;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TransactionHistoryEntity {
      private Integer id;
      private Long accNo;
      private TransactionType type;
      private Double amount;
      private LocalDateTime dt;

      public TransactionHistoryEntity(){}

      public TransactionHistoryEntity(Integer id, Long accNo, TransactionType type, Double amount, LocalDateTime dt) {
            this.id = id;
            this.accNo = accNo;
            this.type = type;
            this.amount = amount;
            this.dt = dt;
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

      public TransactionType getType() {
            return type;
      }

      public void setType(TransactionType type) {
            this.type = type;
      }

      public Double getAmount() {
            return amount;
      }

      public void setAmount(Double amount) {
            this.amount = amount;
      }

      public LocalDateTime getDt() {
            return dt;
      }

      public void setDt(LocalDateTime dt) {
            this.dt = dt;
      }
}
