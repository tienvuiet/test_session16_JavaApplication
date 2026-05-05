package com.example.testdauh.controller;

import com.example.testdauh.model.Wallet;
import com.example.testdauh.reponsitory.TransactionHistoryRepository;
import com.example.testdauh.reponsitory.WalletRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/wallet")
public class WalletController {

    private final WalletRepository walletRepository;
    private final TransactionHistoryRepository transactionRepository;

    public WalletController(WalletRepository walletRepository,
                            TransactionHistoryRepository transactionRepository) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
    }


    @GetMapping
    public String list(Model model) {
        model.addAttribute("wallets", walletRepository.findAll());
        return "wallet/list";
    }


    @GetMapping("/create")
    public String createForm() {
        return "wallet/create";
    }


    @PostMapping("/save")
    public String save(@RequestParam BigDecimal balance) {
        Wallet w = new Wallet();
        w.setBalance(balance);
        walletRepository.save(w);
        return "redirect:/wallet";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id,
                         @RequestParam(defaultValue = "0") int page,
                         Model model) {

        Wallet w = walletRepository.findById(id).orElseThrow();

        Page<?> transactions =
                transactionRepository.findByWalletId(id, PageRequest.of(page, 5));

        model.addAttribute("wallet", w);
        model.addAttribute("transactions", transactions.getContent());
        model.addAttribute("currentPage", page);

        return "wallet/detail";
    }


    @GetMapping("/transactions/large")
    public String large(@RequestParam BigDecimal amount, Model model) {
        model.addAttribute("transactions",
                transactionRepository.findLargeTransactions(amount));
        return "wallet/detail";
    }


    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        walletRepository.deleteById(id);
        return "redirect:/wallet";
    }
}