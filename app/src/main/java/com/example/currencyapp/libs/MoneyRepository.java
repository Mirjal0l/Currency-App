package com.example.currencyapp.libs;

import com.example.currencyapp.model.Money;
import com.google.gson.Gson;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class MoneyRepository {
    private static String API_url = "";
    private OkHttpClient client = new OkHttpClient();

    public MoneyRepository(String fromCurrency, String toCurrency){
        API_url = "https://v6.exchangerate-api.com/v6/40b66cf98a1dbeeee81b45f4/pair/"
                + fromCurrency + "/" + toCurrency;
    }

    public Money getMoney() {
        Request request = new Request.Builder().url(API_url).build();
        try(Response response = client.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                String gsonData = response.body().string();
                return new Gson().fromJson(gsonData, Money.class);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
