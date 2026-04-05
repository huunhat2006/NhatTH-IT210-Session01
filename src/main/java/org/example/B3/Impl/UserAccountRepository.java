package org.example.B3.Impl;

public interface UserAccountRepository {
    double getBalance(String username);
    void deductBalance(String username, double amount);
}
