package com.example.styczen2023;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import java.util.Random;

public class MainActivity extends Activity {

    EditText etImie, etNazwisko, etDlugosc;
    Spinner spStanowisko;
    CheckBox cbLitery, cbCyfry, cbZnaki;
    Button btnGeneruj, btnZatwierdz;

    String haslo = "";

    String maleLitery = "abcdefghijklmnopqrstuvwxyz";
    String wielkieLitery = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    String cyfry = "0123456789";
    String znakiSpecjalne = "!@#$%^&*()_+-=";

    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etImie = findViewById(R.id.etImie);
        etNazwisko = findViewById(R.id.etNazwisko);
        etDlugosc = findViewById(R.id.etDlugosc);

        spStanowisko = findViewById(R.id.spStanowisko);

        cbLitery = findViewById(R.id.cbLitery);
        cbCyfry = findViewById(R.id.cbCyfry);
        cbZnaki = findViewById(R.id.cbZnaki);

        btnGeneruj = findViewById(R.id.btnGeneruj);
        btnZatwierdz = findViewById(R.id.btnZatwierdz);

        String[] stanowiska = {
                "Kierownik",
                "Starszy programista",
                "Młodszy programista",
                "Tester"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                stanowiska
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spStanowisko.setAdapter(adapter);

        btnGeneruj.setOnClickListener(v -> generujHaslo());

        btnZatwierdz.setOnClickListener(v -> zatwierdzDane());
    }

    private void generujHaslo() {
        int dlugosc = Integer.parseInt(etDlugosc.getText().toString());

        String dostepneZnaki = maleLitery;
        StringBuilder wynik = new StringBuilder();

        if (cbLitery.isChecked()) {
            wynik.append(wielkieLitery.charAt(
                    random.nextInt(wielkieLitery.length())
            ));
        }

        if (cbCyfry.isChecked()) {
            wynik.append(cyfry.charAt(
                    random.nextInt(cyfry.length())
            ));
        }

        if (cbZnaki.isChecked()) {
            wynik.append(znakiSpecjalne.charAt(
                    random.nextInt(znakiSpecjalne.length())
            ));
        }

        while (wynik.length() < dlugosc) {
            wynik.append(dostepneZnaki.charAt(
                    random.nextInt(dostepneZnaki.length())
            ));
        }

        char[] znakiHasla = wynik.toString().toCharArray();

        for (int i = znakiHasla.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = znakiHasla[i];
            znakiHasla[i] = znakiHasla[j];
            znakiHasla[j] = temp;
        }

        haslo = new String(znakiHasla);

        Toast.makeText(
                this,
                "Wygenerowane hasło: " + haslo,
                Toast.LENGTH_LONG
        ).show();
    }

    private void zatwierdzDane() {
        String imie = etImie.getText().toString();
        String nazwisko = etNazwisko.getText().toString();
        String stanowisko = spStanowisko.getSelectedItem().toString();

        String komunikat = "Dane pracownika: " +
                imie + " " + nazwisko +
                "\nStanowisko: " + stanowisko +
                "\nHasło: " + haslo;

        Toast.makeText(
                this,
                komunikat,
                Toast.LENGTH_LONG
        ).show();
    }
}
