package com.lusia.kotek;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public int karuzela=0;

    private String[] zdjecia = {"alezigma", "_20210", "chuck", "lick"};
    private ArrayList<String> posty = new ArrayList<>();
    private static final String KLUCZ_POSTY = "posty";
    private static final String KLUCZ_POZYCJA = "pozycja";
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
        Switch switch1 = findViewById(R.id.switch1);
        EditText editText = findViewById(R.id.editTextNumber);
        LinearLayout linearLayout = findViewById(R.id.main);
        switch1.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener(){
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if(b){
                            linearLayout.setBackgroundColor(Color.parseColor("#1565c0"));
                        }
                        else{
                            linearLayout.setBackgroundColor(Color.parseColor("#00796B"));
                        }
                    }
                }
        );
        editText.addTextChangedListener(
                new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if(!charSequence.toString().isEmpty()){
                            karuzela = Integer.parseInt(charSequence.toString());
                            if(karuzela>=1 && karuzela <= 4){
                                karuzela = (karuzela - 1 + zdjecia.length) % zdjecia.length;
                                aktualizujWidok(zdjecie);
                            }
                        }
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                }
        );

        if (savedInstanceState != null) {
            ArrayList<String> zapisanePosty = savedInstanceState.getStringArrayList(KLUCZ_POSTY);
            if (zapisanePosty != null) {
                posty = zapisanePosty;
            } else {
                inicjalizujPosty();
            }
            karuzela = savedInstanceState.getInt(KLUCZ_POZYCJA, 0);
        } else {
            inicjalizujPosty();
        }
        PREV.setOnClickListener(v -> {
            karuzela = (karuzela - 1 + zdjecia.length) % zdjecia.length;
            aktualizujWidok(zdjecie);
        });

        // Przycisk "Następne" – przejście do następnego zdjęcia
        NEXT.setOnClickListener(v -> {
            karuzela = (karuzela + 1) % zdjecia.length;
            aktualizujWidok(zdjecie);
        });
    }

    private void inicjalizujPosty() {
        posty.clear();
        for (String nazwa : zdjecia) {
            posty.add(nazwa + ":0");
        }
        karuzela = 0;
    }
    private void aktualizujWidok(ImageView zdjecie) {
        String[] dane = posty.get(karuzela).split(":");
        String nazwaZdjecia = dane[0];

        int idZdjecia = getResources().getIdentifier(nazwaZdjecia, "drawable", getPackageName());
        zdjecie.setImageResource(idZdjecia);
    }

}