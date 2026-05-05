package com.example.testdauh.service;

import com.example.testdauh.model.Wallet;

import com.example.testdauh.reponsitory.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional
    public void transferMoney(Long fromId, Long toId, BigDecimal amount) {

        Wallet from = walletRepository.findById(fromId).orElseThrow();
        from.setBalance(from.getBalance().subtract(amount));


        if (true) {
            throw new RuntimeException("Lỗi -> rollback");
        }

        Wallet to = walletRepository.findById(toId).orElseThrow();
        to.setBalance(to.getBalance().add(amount));

        walletRepository.save(from);
        walletRepository.save(to);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("LOG: " + message);
    }
}