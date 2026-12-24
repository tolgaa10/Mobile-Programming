package com.example.animal_galleries;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    String[] kategoriler = {"Evcil", "Kuş", "Deniz", "Vahşi"};

     String[] evcilHayvanlar = {"Kedi", "Köpek", "Tavşan"};
     String[] kuslar = { "Papağan", "Kanarya", "Kartal"};
     String[] denizHayvanlari = {"Yunus", "Balina", "Köpekbalığı"};
     String[] Vahsihayvanlar = {"Aslan", "Kurt"};

     int[] evcilResimler = {
            R.drawable.kedi,
            R.drawable.kopek,
            R.drawable.tavsan
    };

     int[] kusResimler = {
            R.drawable.papagan,
            R.drawable.kanarya,
            R.drawable.kartal
    };

     int[] denizResimler = {
            R.drawable.yunus,
            R.drawable.balina,
            R.drawable.kopekbaligi
    };
    int[] Vahsiresimler = {
            R.drawable.aslan,
            R.drawable.kurt
    };

    String[] aktifHayvanlar = evcilHayvanlar;
    int[] aktifResimler = evcilResimler;

    ArrayList<String> hayvanListesi = new ArrayList<>();
    ArrayList<String> favoriler = new ArrayList<>();

    ArrayAdapter<String> hayvanAdapter;

    Button btnGeri, btnFavori, btnIleri;
    Spinner spinnerKategori, spinnerHayvan;
    ImageView imgHayvan;
    TextView tvBaslik, tvHayvanBilgi;
    SwitchCompat switchRastgele, switchKilit, switchKaranlikTema;

    Random random = new Random();
    int rastgeleSira = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        btnGeri = findViewById(R.id.btnGeri);
        btnFavori = findViewById(R.id.btnFavori);
        btnIleri = findViewById(R.id.btnIleri);

        spinnerKategori = findViewById(R.id.spinnerKategori);
        spinnerHayvan = findViewById(R.id.spinnerHayvan);

        imgHayvan = findViewById(R.id.imgHayvan);
        tvBaslik = findViewById(R.id.tvBaslik);
        tvHayvanBilgi = findViewById(R.id.tvHayvanBilgi);

        switchRastgele = findViewById(R.id.switchRastgele);
        switchKilit = findViewById(R.id.switchKilit);
        switchKaranlikTema = findViewById(R.id.switchKaranlikTema);

        ArrayAdapter<String> kategoriAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                kategoriler
        );

        kategoriAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerKategori.setAdapter(kategoriAdapter);

        for (int i = 0; i < evcilHayvanlar.length; i++) {
            hayvanListesi.add(evcilHayvanlar[i]);
        }

        hayvanAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                hayvanListesi
        );

        hayvanAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerHayvan.setAdapter(hayvanAdapter);

        // Kategori seçilince hayvan listesini değiştir.
        spinnerKategori.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        String secilenKategori = kategoriler[position];

                        if (secilenKategori.equals("Evcil")) {
                            aktifHayvanlar = evcilHayvanlar;
                            aktifResimler = evcilResimler;

                        } else if (secilenKategori.equals("Kuş")) {
                            aktifHayvanlar = kuslar;
                            aktifResimler = kusResimler;

                        }
                        else if (secilenKategori.equals("Vahşi")) {
                            aktifHayvanlar = Vahsihayvanlar;
                            aktifResimler = Vahsiresimler;
                        }
                        else {
                            aktifHayvanlar = denizHayvanlari;
                            aktifResimler = denizResimler;
                        }

                        hayvanListesi.clear();

                        for (int i = 0; i < aktifHayvanlar.length; i++) {
                            hayvanListesi.add(aktifHayvanlar[i]);
                        }

                        hayvanAdapter.notifyDataSetChanged();

                        int sira = 0;

                        if (rastgeleSira != -1) {
                            sira = rastgeleSira;
                            rastgeleSira = -1;
                        }

                        spinnerHayvan.setSelection(sira);
                        hayvaniGoster(sira);
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );

        // Hayvan seçilince resmi göster.
        spinnerHayvan.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        if (position >= 0 && position < aktifHayvanlar.length) {
                            hayvaniGoster(position);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );

        btnIleri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int sira = spinnerHayvan.getSelectedItemPosition();
                int kategori = spinnerKategori.getSelectedItemPosition();

                if (switchRastgele.isChecked()) {

                    int yeniKategori;
                    int yeniSira;

                    do {
                        // Dört kategoriden birini seç.
                        yeniKategori = random.nextInt(kategoriler.length);

                        // O kategoriden bir hayvan seç.
                        if (yeniKategori == 0) {
                            yeniSira = random.nextInt(evcilHayvanlar.length);

                        } else if (yeniKategori == 1) {
                            yeniSira = random.nextInt(kuslar.length);

                        } else if (yeniKategori == 2) {
                            yeniSira = random.nextInt(denizHayvanlari.length);

                        } else {
                            yeniSira = random.nextInt(Vahsihayvanlar.length);
                        }

                        // Aynı hayvan art arda gelmesin.
                    } while (yeniKategori == kategori && yeniSira == sira);

                    if (yeniKategori == kategori) {

                        spinnerHayvan.setSelection(yeniSira);
                        hayvaniGoster(yeniSira);

                    } else {

                        // Kategori değişince kategori listener'ı
                        // listeyi doldurup bu hayvanı seçecek.
                        rastgeleSira = yeniSira;
                        spinnerKategori.setSelection(yeniKategori);
                    }

                } else {

                    sira++;

                    if (sira == aktifHayvanlar.length) {
                        sira = 0;
                    }

                    spinnerHayvan.setSelection(sira);
                    hayvaniGoster(sira);
                }
            }
        });


        btnGeri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int sira = spinnerHayvan.getSelectedItemPosition();

                sira--;

                if (sira < 0) {
                    sira = aktifHayvanlar.length - 1;
                }

                spinnerHayvan.setSelection(sira);
                hayvaniGoster(sira);
            }
        });

        btnFavori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int sira = spinnerHayvan.getSelectedItemPosition();
                String secilenHayvan = aktifHayvanlar[sira];

                if (favoriler.contains(secilenHayvan)) {
                    favoriler.remove(secilenHayvan);
                } else {
                    favoriler.add(secilenHayvan);
                }

                hayvaniGoster(sira);
            }
        });

        switchKilit.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {

                    @Override
                    public void onCheckedChanged(
                            CompoundButton buttonView,
                            boolean isChecked) {

                        if (isChecked) {
                            btnGeri.setEnabled(false);
                            btnIleri.setEnabled(false);
                            btnFavori.setEnabled(false);
                            spinnerKategori.setEnabled(false);
                            spinnerHayvan.setEnabled(false);

                        } else {
                            btnGeri.setEnabled(true);
                            btnIleri.setEnabled(true);
                            btnFavori.setEnabled(true);
                            spinnerKategori.setEnabled(true);
                            spinnerHayvan.setEnabled(true);
                        }
                    }
                }
        );

        switchKaranlikTema.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {

                    @Override
                    public void onCheckedChanged(
                            CompoundButton buttonView,
                            boolean isChecked) {

                        int sira = spinnerHayvan.getSelectedItemPosition();

                        if (sira >= 0) {
                            hayvaniGoster(sira);
                        }
                    }
                }
        );
    }

    // Resmi, bilgi yazısını ve renkleri günceller.
    private void hayvaniGoster(int sira) {

        imgHayvan.setImageResource(aktifResimler[sira]);

        String kategori = spinnerKategori.getSelectedItem().toString();
        String hayvan = aktifHayvanlar[sira];

        tvHayvanBilgi.setText(
                kategori + " · " + (sira + 1) + "/"
                        + aktifHayvanlar.length + " · " + hayvan
        );

        int arkaPlan;
        int yaziRengi;

        if (switchKaranlikTema.isChecked()) {
            arkaPlan = Color.BLACK;
            yaziRengi = Color.WHITE;
        } else {
            arkaPlan = Color.WHITE;
            yaziRengi = Color.BLACK;
        }

        findViewById(R.id.main).setBackgroundColor(arkaPlan);

        tvHayvanBilgi.setTextColor(yaziRengi);
        switchRastgele.setTextColor(yaziRengi);
        switchKilit.setTextColor(yaziRengi);
        switchKaranlikTema.setTextColor(yaziRengi);

        TextView kategoriYazisi =
                (TextView) spinnerKategori.getSelectedView();

        TextView hayvanYazisi =
                (TextView) spinnerHayvan.getSelectedView();

        if (kategoriYazisi != null) {
            kategoriYazisi.setTextColor(yaziRengi);
        }

        if (hayvanYazisi != null) {
            hayvanYazisi.setTextColor(yaziRengi);
        }

        if (favoriler.contains(hayvan)) {
            imgHayvan.setBackgroundColor(Color.RED);
            btnFavori.setText("Favoriden Çıkar");
        } else {
            imgHayvan.setBackgroundColor(arkaPlan);
            btnFavori.setText("Favorilere Ekle");
        }

        View cerceve = (View) imgHayvan.getParent();
        cerceve.setBackgroundColor(arkaPlan);
    }
}