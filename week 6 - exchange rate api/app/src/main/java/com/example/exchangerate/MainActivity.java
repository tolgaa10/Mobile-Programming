package com.example.exchangerate;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    // Açılır listelerde görünecek para birimleri
    private static final String[] CURRENCIES =
            {"USD", "EUR", "TRY", "GBP", "JPY", "CHF", "CAD", "AUD"};

    private EditText amountInput;
    private Spinner fromSpinner, toSpinner;
    private Button convertButton;
    private TextView resultText;
    private CurrencyApi api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        amountInput = findViewById(R.id.amountInput);
        fromSpinner = findViewById(R.id.fromSpinner);
        toSpinner = findViewById(R.id.toSpinner);
        convertButton = findViewById(R.id.convertButton);
        resultText = findViewById(R.id.resultText);


        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, CURRENCIES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        fromSpinner.setAdapter(adapter);
        toSpinner.setAdapter(adapter);
        fromSpinner.setSelection(0); // USD
        toSpinner.setSelection(2);   // TRY


        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.frankfurter.dev/v2/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        api = retrofit.create(CurrencyApi.class);

        convertButton.setOnClickListener(v -> convert());
    }

    private void convert() {
        String amountStr = amountInput.getText().toString().trim().replace(",", ".");
        if (amountStr.isEmpty()) {
            amountInput.setError("Lütfen bir tutar girin");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (NumberFormatException e) {
            amountInput.setError("Geçerli bir sayı girin");
            return;
        }

        String from = fromSpinner.getSelectedItem().toString();
        String to = toSpinner.getSelectedItem().toString();

        resultText.setText("Yükleniyor...");
        convertButton.setEnabled(false);


        api.getRate(from.toLowerCase(Locale.ROOT), to.toLowerCase(Locale.ROOT))
                .enqueue(new Callback<RateResponse>() {
                    @Override
                    public void onResponse(Call<RateResponse> call, Response<RateResponse> response) {
                        convertButton.setEnabled(true);

                        if (response.isSuccessful() && response.body() != null) {
                            RateResponse r = response.body();
                            double result = amount * r.rate;
                            Locale tr = new Locale("tr", "TR");
                            resultText.setText(
                                    String.format(tr, "%,.2f %s = %,.2f %s", amount, from, result, to)
                                            + "\n" + String.format(tr, "1 %s = %.4f %s", from, r.rate, to)
                                            + "\nTarih: " + r.date);
                        } else {
                            resultText.setText("Hata kodu: " + response.code());
                        }
                    }

                    @Override
                    public void onFailure(Call<RateResponse> call, Throwable t) {
                        convertButton.setEnabled(true);
                        resultText.setText("");
                        Toast.makeText(MainActivity.this, "Bağlantı hatası",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}