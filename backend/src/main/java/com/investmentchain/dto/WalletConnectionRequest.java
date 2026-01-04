package com.investmentchain.dto;

public class WalletConnectionRequest {
    private String walletAddress;

    // Constructors
    public WalletConnectionRequest() {}

    public WalletConnectionRequest(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    // Getters and Setters
    public String getWalletAddress() { return walletAddress; }
    public void setWalletAddress(String walletAddress) { this.walletAddress = walletAddress; }
}