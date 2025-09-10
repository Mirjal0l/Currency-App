package com.example.currencyapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.currencyapp.controller.CurrencyController;
import com.example.currencyapp.libs.CurrencyView;
import com.example.currencyapp.model.Money;

public class MainActivity extends AppCompatActivity implements CurrencyView {
    private ImageView miqdor_image;
    private ImageView natija_image;
    private Spinner miqdor_spinner;
    private Spinner natija_spinner;
    private EditText miqdor_edit;
    private EditText natija_edit;
    private TextView info_text;
    private String fromCurrency = "USD";
    private String toCurrency = "UZS";
    private CurrencyController controller;
    private Money money;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        miqdor_image = findViewById(R.id.miqdor_image);
        natija_image = findViewById(R.id.natija_image);
        miqdor_spinner = findViewById(R.id.miqdor_spinner);
        natija_spinner = findViewById(R.id.natija_spinner);
        miqdor_edit = findViewById(R.id.miqdor_edit);
        natija_edit = findViewById(R.id.natija_edit);
        info_text = findViewById(R.id.info_text);

        loadData();

        miqdor_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (adapterView.getSelectedItemId() == 0) {
                    fromCurrency = "USD";
                    miqdor_image.setImageResource(R.drawable.usd);
                    hisobla();
                } else if (adapterView.getSelectedItemId() == 1){
                    fromCurrency = "UZS";
                    miqdor_image.setImageResource(R.drawable.uzb);
                    hisobla();
                } else if (adapterView.getSelectedItemId() == 2) {
                    fromCurrency = "EUR";
                    miqdor_image.setImageResource(R.drawable.eur);
                    hisobla();
                } else if (adapterView.getSelectedItemId() == 3) {
                    fromCurrency = "RUB";
                    miqdor_image.setImageResource(R.drawable.rub);
                    hisobla();
                } else if (adapterView.getSelectedItemId() == 4) {
                    fromCurrency = "TRY";
                    miqdor_image.setImageResource(R.drawable.turkey);
                    hisobla();
                } else {
                    fromCurrency = "KZT";
                    miqdor_image.setImageResource(R.drawable.kzt);
                    hisobla();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                fromCurrency = "USD";
                miqdor_image.setImageResource(R.drawable.usd);
                hisobla();
            }
        });

        natija_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (adapterView.getSelectedItemId() == 0) {
                    toCurrency = "UZS";
                    natija_image.setImageResource(R.drawable.uzb);
                    hisobla();
                } else if (adapterView.getSelectedItemId() == 1){
                    toCurrency = "USD";
                    natija_image.setImageResource(R.drawable.usd);
                    hisobla();
                } else if (adapterView.getSelectedItemId() == 2) {
                    toCurrency = "EUR";
                    natija_image.setImageResource(R.drawable.eur);
                    hisobla();
                } else if (adapterView.getSelectedItemId() == 3) {
                    toCurrency = "RUB";
                    natija_image.setImageResource(R.drawable.rub);
                    hisobla();
                } else if (adapterView.getSelectedItemId() == 4) {
                    toCurrency = "TRY";
                    natija_image.setImageResource(R.drawable.turkey);
                    hisobla();
                } else {
                    toCurrency = "KZT";
                    natija_image.setImageResource(R.drawable.kzt);
                    hisobla();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                toCurrency = "UZS";
                natija_image.setImageResource(R.drawable.uzb);
                hisobla();
            }
        });

        miqdor_edit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.length() > 0) {
                    double k = Double.parseDouble(miqdor_edit.getText().toString());
                    double natija = k * money.getConversion_rate();
                    natija_edit.setText(String.valueOf(natija));
                } else {
                    natija_edit.setText("");
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });
    }

    private void loadData() {
        natija_edit.setEnabled(false);
        String[] dataMiqdor = new String[] {
                "USD", "UZS", "EUR", "RUB", "TRY", "KZT"
        };
        String[] dataNatija = new String[] {
                "UZS", "USD", "EUR", "RUB", "TRY", "KZT"

        };
        ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, dataMiqdor);
        ArrayAdapter<String> adapter2 = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, dataNatija);
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        miqdor_spinner.setAdapter(adapter1);
        natija_spinner.setAdapter(adapter2);


    }


    public void ViseVurse(View view){

    }


    @SuppressLint("SetTextI18n")
    @Override
    public void displayRates(Money money) {
        this.money = money;
        info_text.setText("1 " + fromCurrency + " = " + money.getConversion_rate() + " " + toCurrency);
    }

    @Override
    public void displayError(String errorMessage) {

    }

    private void hisobla() {
        controller = new CurrencyController(this, fromCurrency, toCurrency);
        controller.fetchMoney();
    }
}
