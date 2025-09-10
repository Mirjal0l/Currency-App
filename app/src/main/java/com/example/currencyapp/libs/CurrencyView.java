package com.example.currencyapp.libs;

import com.example.currencyapp.model.Money;

public interface CurrencyView {
    void displayRates(Money money);
    void displayError(String errorMessage);
}
