
package com.example.film_rate;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import android.widget.AdapterView;

import com.example.film_rate.R;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerFilm;
    ImageView imgFilm;
    RatingBar ratingBar;
    TextView tvPuan, tvOrtalama;
    Button btnGonder;

    float[] puanlar = new float[4];
    boolean[] puanlandi = new boolean[4];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        spinnerFilm = findViewById(R.id.spinnerFilm);
        imgFilm = findViewById(R.id.imgFilm);
        ratingBar = findViewById(R.id.ratingBar);
        tvPuan = findViewById(R.id.tvPuan);
        tvOrtalama = findViewById(R.id.tvOrtalama);
        btnGonder = findViewById(R.id.btnGonder);


        spinnerFilm.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (position == 0) {
                    imgFilm.setImageResource(R.drawable.interstellar);
                }
                else if (position == 1) {
                    imgFilm.setImageResource(R.drawable.inception);
                }
                else if (position == 2) {
                    imgFilm.setImageResource(R.drawable.matrix);
                }
                else if (position == 3) {
                    imgFilm.setImageResource(R.drawable.ironman);
                }


                if (puanlandi[position]) {
                    ratingBar.setRating(puanlar[position]);
                }
                else {
                    ratingBar.setRating(0);
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        // RatingBar puan değişimi
        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {

            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {

                if (rating <= 1.5) {
                    tvPuan.setText(rating + " / 5 · Kötü");
                }
                else if (rating <= 3) {
                    tvPuan.setText(rating + " / 5 · Orta");
                }
                else if (rating <= 4.5) {
                    tvPuan.setText(rating + " / 5 · İyi");
                }
                else {
                    tvPuan.setText(rating + " / 5 · Mükemmel");
                }

            }
        });

        // Gönder butonu
        btnGonder.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                int secilen = spinnerFilm.getSelectedItemPosition();

                float puan = ratingBar.getRating();

                if (puan == 0) {

                    Toast.makeText(MainActivity.this,
                            "Lütfen filme puan verin!",
                            Toast.LENGTH_SHORT).show();

                }
                else {


                    puanlar[secilen] = puan;
                    puanlandi[secilen] = true;

                    float toplam = 0;
                    int sayac = 0;

                    // Puanların ortalamasını hesapla
                    for (int i = 0; i < 4; i++) {

                        if (puanlandi[i]) {
                            toplam = toplam + puanlar[i];
                            sayac++;
                        }
                    }

                    float ortalama = toplam / sayac;

                    tvOrtalama.setText("Ortalama: " +
                            String.format("%.1f", ortalama) +
                            " (" + sayac + " film)");

                    Toast.makeText(MainActivity.this,
                            "Puanınız kaydedildi!",
                            Toast.LENGTH_SHORT).show();
                }

            }
        });

    }
}
