package com.lusia.kotek;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public int karuzela=0;

    private String[] zdjecia = {"alezigma", "220210", "chuck", "lick"};
    private ArrayList<String> posty = new ArrayList<>();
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
        Button PREV = findViewById(R.id.PREV);
        Button NEXT = findViewById(R.id.NEXT);
        ImageView zdjecie = findViewById(R.id.zdjecie);

        aktualizujWidok(ImageView zdjecie);
        PREV.setOnClickListener(v -> {
            karuzela = (karuzela-1 + zdjecia.length) % zdjecia.length;
            aktualizujWidok(zdjecie);
        });
        NEXT.setOnClickListener(v -> {
            karuzela = (karuzela+1) % zdjecia.length;
            aktualizujWidok(zdjecie);
        });
    }

    public aktualizujWidok(ImageView zdjecie){
        String[] dane = posty.get(karuzela).split(":");
        String nazwaZdjecia = dane[0];

        int idZdjecia = getResources().getIdentifier(nazwaZdjecia, "drawable", getPackageName());
        zdjecie.setImageResource(idZdjecia);
    }

    // Przycisk "Poprzednie" – przejście do poprzedniego zdjęcia
    /*    PREV.setOnClickListener(v -> {
        wybranyPost = (wybranyPost - 1 + zdjecia.length) % zdjecia.length;
        aktualizujWidok(zdjecie, tekstPolubienia);
    });

    // Przycisk "Następne" – przejście do następnego zdjęcia
        przyciskNastepne.setOnClickListener(v -> {
        wybranyPost = (wybranyPost + 1) % zdjecia.length;
        aktualizujWidok(zdjecie, tekstPolubienia);
    });

    private void aktualizujWidok(ImageView zdjecie, TextView tekstPolubienia) {
        String[] dane = posty.get(wybranyPost).split(":");
        String nazwaZdjecia = dane[0];
        String polubienia = dane[1];

        tekstPolubienia.setText("Polubienia: " + polubienia);

        int idZdjecia = getResources().getIdentifier(nazwaZdjecia, "drawable", getPackageName());
        zdjecie.setImageResource(idZdjecia);
    }
    */
}