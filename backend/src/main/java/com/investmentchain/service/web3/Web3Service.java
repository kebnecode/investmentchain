package com.investmentchain.service.web3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.protocol.core.methods.response.EthGetBalance;
import org.web3j.protocol.http.HttpService;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.CompletableFuture;

@Service
public class Web3Service {

    private Web3j web3j;

    @Value("${web3.provider-url}")
    private String providerUrl;

    public Web3Service(@Value("${web3.provider-url}") String providerUrl) {
        this.web3j = Web3j.build(new HttpService(providerUrl));
    }

    /**
     * Get the balance of an Ethereum address
     */
    public CompletableFuture<BigDecimal> getBalance(String address) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                EthGetBalance ethGetBalance = web3j
                        .ethGetBalance(address, DefaultBlockParameterName.LATEST)
                        .sendAsync()
                        .join();

                BigInteger balanceWei = ethGetBalance.getBalance();
                // Convert from Wei to Ether (18 decimals)
                return new BigDecimal(balanceWei).divide(new BigDecimal("1000000000000000000"), 8, BigDecimal.ROUND_HALF_UP);
            } catch (Exception e) {
                throw new RuntimeException("Error fetching balance: " + e.getMessage());
            }
        });
    }

    /**
     * Validate if an Ethereum address is valid
     */
    public boolean isValidAddress(String address) {
        if (address == null || address.isEmpty()) {
            return false;
        }
        
        // Basic validation: starts with 0x and has 42 characters
        if (!address.startsWith("0x") || address.length() != 42) {
            return false;
        }
        
        // Check if it's a valid hex string
        String hexPart = address.substring(2);
        return hexPart.matches("[0-9a-fA-F]+");
    }

    /**
     * Connect wallet - validate address and return basic info
     */
    public WalletInfo connectWallet(String address) {
        if (!isValidAddress(address)) {
            throw new IllegalArgumentException("Invalid Ethereum address: " + address);
        }

        try {
            BigDecimal balance = getBalance(address).join();
            return new WalletInfo(address, balance, true);
        } catch (Exception e) {
            return new WalletInfo(address, BigDecimal.ZERO, false);
        }
    }

    /**
     * Inner class to hold wallet information
     */
    public static class WalletInfo {
        private String address;
        private BigDecimal balance;
        private boolean valid;

        public WalletInfo(String address, BigDecimal balance, boolean valid) {
            this.address = address;
            this.balance = balance;
            this.valid = valid;
        }

        // Getters and Setters
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }

        public BigDecimal getBalance() { return balance; }
        public void setBalance(BigDecimal balance) { this.balance = balance; }

        public boolean isValid() { return valid; }
        public void setValid(boolean valid) { this.valid = valid; }
    }
}