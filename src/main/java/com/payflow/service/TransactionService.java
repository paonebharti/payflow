package com.payflow.service;

import com.payflow.entity.Transaction;
import com.payflow.entity.User;
import com.payflow.repository.TransactionRepository;
import com.payflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction sendMoney(String senderUpi, String receiverUpi, Double amount, String note) {

        User sender = userRepository.findByUpiId(senderUpi);
        User receiver = userRepository.findByUpiId(receiverUpi);

        if (sender == null || receiver == null) {
            throw new RuntimeException("Sender or receiver not found");
        }

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Deduct from sender, credit to receiver
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        userRepository.save(sender);
        userRepository.save(receiver);

        // Record the transaction
        Transaction transaction = new Transaction();
        transaction.setSenderUpiId(senderUpi);
        transaction.setReceiverUpiId(receiverUpi);
        transaction.setAmount(amount);
        transaction.setNote(note);

        return transactionRepository.save(transaction);
    }
}
