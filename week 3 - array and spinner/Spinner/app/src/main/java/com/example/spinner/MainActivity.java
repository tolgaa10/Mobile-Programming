package com.example.spinner;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
     final String[] iller = {"İstanbul", "Ankara", "İzmir"};
     final String[] istanbulIlceler = {"Kadıköy", "Beşiktaş", "Üsküdar"};
     final String[] ankaraIlceler = {"Çankaya", "Keçiören", "Yenimahalle"};
     final String[] izmirIlceler = {"Konak", "Karşıyaka", "Bornova"};
    TextView txtSecilenIl;
    TextView txtSecilenIlce;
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

        Button btnGoster = findViewById(R.id.btnGoster);
        Spinner spinnerIl = findViewById(R.id.spinnerIl);
        Spinner spinnerIlce = findViewById(R.id.spinnerIlce);
        txtSecilenIl = findViewById(R.id.txtSecilenIl);
        txtSecilenIlce = findViewById(R.id.txtSecilenIlce);

        ArrayAdapter<String> ilAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, iller);
        ilAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerIl.setAdapter(ilAdapter);

        spinnerIl.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String secilenil = iller[position];
                String[] aktifIlceler;

                if (secilenil.equals("İstanbul")) {
                    aktifIlceler = istanbulIlceler;
                } else if (secilenil.equals("Ankara")) {
                    aktifIlceler = ankaraIlceler;
                } else {
                    aktifIlceler = izmirIlceler;
                }
                ArrayAdapter<String> ilceAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_spinner_item, aktifIlceler);
                ilceAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinnerIlce.setAdapter(ilceAdapter);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }

        });

        btnGoster.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String il= spinnerIl.getSelectedItem().toString();
                String ilce = spinnerIlce.getSelectedItem().toString();

                txtSecilenIl.setText("Seçilen il: "+ il);
                txtSecilenIlce.setText("Seçilen ilçe: "+ ilce);

            }
        });
    }
}