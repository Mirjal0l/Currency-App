package com.example.currencyapp.controller;

import android.annotation.SuppressLint;
import android.os.AsyncTask;

import com.example.currencyapp.libs.CurrencyView;
import com.example.currencyapp.libs.MoneyRepository;
import com.example.currencyapp.model.Money;

public class CurrencyController {
    private CurrencyView view;
    private MoneyRepository moneyRepository;

    public CurrencyController(CurrencyView view, String fromCurrency, String toCurrency) {
        this.view = view;
        this.moneyRepository = new MoneyRepository(fromCurrency, toCurrency);
    }

    // 2.
    public void fetchMoney() {
        new FetchMoneyTask().execute();
    }
    @SuppressLint("StaticFieldLeak")
    private class FetchMoneyTask extends AsyncTask<Void, Void, Money> {
        @Override
        protected Money doInBackground(Void... voids) {
            return moneyRepository.getMoney();
        }
        @Override
        protected void onPostExecute(Money money) {
            if(money != null) {
                view.displayRates(money);
            }else {
                view.displayError("Xatolik yuz berdi");
            }
        }
    }
}
