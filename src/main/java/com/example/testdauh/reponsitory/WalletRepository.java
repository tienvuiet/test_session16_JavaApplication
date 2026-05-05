package com.example.testdauh.reponsitory;

import com.example.testdauh.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;


public interface WalletRepository extends JpaRepository<Wallet, Long> {

}
