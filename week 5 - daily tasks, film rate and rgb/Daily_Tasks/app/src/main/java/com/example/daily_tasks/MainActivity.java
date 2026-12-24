package com.example.daily_tasks;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    CheckBox cbKitap, cbSpor, cbOdev, cbSu, cbUyku;

    ProgressBar progressBar;

    TextView tvDurum;

    Button btnSifirla;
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

        cbKitap = findViewById(R.id.cbKitap);
        cbSpor = findViewById(R.id.cbSpor);
        cbOdev = findViewById(R.id.cbOdev);
        cbSu = findViewById(R.id.cbSu);
        cbUyku = findViewById(R.id.cbUyku);

        progressBar = findViewById(R.id.progressBar);
        progressBar.setProgress(0);

        tvDurum = findViewById(R.id.tvDurum);
        tvDurum.setText("0 / 5 görev · %0");

        btnSifirla = findViewById(R.id.btnSifirla);

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int sayac = 0;

                if (cbKitap.isChecked()) sayac++;
                if (cbSpor.isChecked()) sayac++;
                if (cbOdev.isChecked()) sayac++;
                if (cbSu.isChecked()) sayac++;
                if (cbUyku.isChecked()) sayac++;

                progressBar.setProgress(sayac);

                int yuzde = sayac * 20;

                tvDurum.setText(sayac + " / 5 görev · %" + yuzde);

                if (sayac == 5) {
                    Toast.makeText(MainActivity.this,
                            "Tebrikler!", Toast.LENGTH_SHORT).show();
                }
            }
        };

        cbKitap.setOnClickListener(listener);
        cbSpor.setOnClickListener(listener);
        cbOdev.setOnClickListener(listener);
        cbSu.setOnClickListener(listener);
        cbUyku.setOnClickListener(listener);

        btnSifirla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cbSpor.setChecked(false);
                cbKitap.setChecked(false);
                cbOdev.setChecked(false);
                cbSu.setChecked(false);
                cbUyku.setChecked(false);

                progressBar.setProgress(0);

                tvDurum.setText("0 / 5 görev · %0");
            }
        });
    }
}