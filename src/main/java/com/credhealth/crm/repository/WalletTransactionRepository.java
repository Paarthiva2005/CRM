package com.credhealth.crm.repository;

import com.credhealth.crm.entity.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Reads and saves rows in the wallet_transactions table
public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, String> {

    // Newest first (WTX-90821, WTX-90818, ...), the same order as the frontend's sample data
    List<WalletTransaction> findAllByOrderByIdDesc();
}
