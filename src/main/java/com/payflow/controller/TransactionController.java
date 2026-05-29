package com.payflow.controller;

import com.payflow.entity.Transaction;
import com.payflow.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // POST /transactions — Send money from one user to another
    @PostMapping
    public Transaction sendMoney(@RequestBody TransactionRequest request) {
        return transactionService.sendMoney(
                request.getSenderUpi(),
                request.getReceiverUpi(),
                request.getAmount(),
                request.getNote()
        );
    }

    // Inner class to capture the request body
    static class TransactionRequest {
        private String senderUpi;
        private String receiverUpi;
        private Double amount;
        private String note;

        public String getSenderUpi() { return senderUpi; }
        public void setSenderUpi(String senderUpi) { this.senderUpi = senderUpi; }

        public String getReceiverUpi() { return receiverUpi; }
        public void setReceiverUpi(String receiverUpi) { this.receiverUpi = receiverUpi; }

        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }

        public String getNote() { return note; }
        public void setNote(String note) { this.note = note; }
    }
}
