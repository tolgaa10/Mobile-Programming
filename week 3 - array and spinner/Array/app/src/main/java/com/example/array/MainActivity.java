package com.example.array;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

     TextView txtDizi, txtEnBuyuk, txtEnKucuk, txtOrtalama, txtTekler, txtCiftler ,txtToplam;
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


        Button btnHesapla = findViewById(R.id.btnHesapla);
        txtDizi = findViewById(R.id.txtDizi);
        txtEnBuyuk = findViewById(R.id.txtEnBuyuk);
        txtEnKucuk = findViewById(R.id.txtEnKucuk);
        txtOrtalama = findViewById(R.id.txtOrtalama);
        txtTekler = findViewById(R.id.txtTekler);
        txtCiftler = findViewById(R.id.txtCiftler);
        txtToplam = findViewById(R.id.txtToplam);

        //int sayılar[] = {15,25,35,55,50,60,80,95,5,40};

        btnHesapla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int[] sayılar = new int[10];
                Random r = new Random();
                for (int i = 0; i < sayılar.length; i++) {
                    sayılar[i] = r.nextInt(100);
                }

                int Enbüyük = sayılar[0];
                int Enkücük = sayılar[0];
                double Ortalama;
                int toplam = 0;


                StringBuilder strDizi = new StringBuilder("Dizinin kendisi: ");
                StringBuilder strTekler = new StringBuilder("Tek Elemanlar: ");
                StringBuilder strCiftler = new StringBuilder("Çift Elemanlar: ");

                for(int i =0;i<sayılar.length;i++){

                    int number = sayılar[i];

                    strDizi.append(number).append(", ");

                    toplam += number;

                    if(number > Enbüyük){
                        Enbüyük = number;
                    }
                    if(number < Enkücük){
                        Enkücük = number;
                    }
                    if (number % 2 == 0) {
                        strCiftler.append(number).append(" ");
                    } else {
                        strTekler.append(number).append(" ");
                    }

                    Ortalama = toplam/10;

                    txtDizi.setText(strDizi.toString());
                    txtEnBuyuk.setText("En Büyük: " + Enbüyük);
                    txtEnKucuk.setText("En Küçük: " + Enkücük);
                    txtOrtalama.setText("Ortalama: " + Ortalama);
                    txtTekler.setText(strTekler.toString());
                    txtCiftler.setText(strCiftler.toString());
                    txtToplam.setText("Dizinin Toplamı:"+ toplam);
                }
            }
        });
    }
}