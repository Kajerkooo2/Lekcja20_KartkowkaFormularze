package com.example.kartkowkaformularze;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etNazwa, etGdzie, etOdDni, etDoDni;
    private SeekBar seekBarCena;
    private Spinner spinnerOd, spinnerDo;
    private Button btnDodaj;
    private ListView listViewWycieczki;

    private List<Wakacje> listaWakacji;
    private WakacjeAdapter adapter;
    private TextView tvCena;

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

        etNazwa = findViewById(R.id.etNazwa);
        etGdzie = findViewById(R.id.etGdzie);
        etOdDni = findViewById(R.id.etOdDni);
        etDoDni = findViewById(R.id.etDoDni);
        seekBarCena = findViewById(R.id.seekBarCena);
        spinnerOd = findViewById(R.id.spinnerOd);
        spinnerDo = findViewById(R.id.spinnerDo);
        btnDodaj = findViewById(R.id.btnDodaj);
        listViewWycieczki = findViewById(R.id.listViewWycieczki);
        tvCena = findViewById(R.id.tvCena);

        listaWakacji = new ArrayList<>();
        adapter = new WakacjeAdapter(this, listaWakacji);
        listViewWycieczki.setAdapter(adapter);

        btnDodaj.setOnClickListener(v -> {
            String nazwa = etNazwa.getText().toString().trim();
            String gdzie = etGdzie.getText().toString().trim();
            int cena = seekBarCena.getProgress();
            String miesiacOd = spinnerOd.getSelectedItem().toString();
            String miesiacDo = spinnerDo.getSelectedItem().toString();
            String dniOdStr = etOdDni.getText().toString().trim();
            String dniDoStr = etDoDni.getText().toString().trim();

            if (nazwa.isEmpty() || gdzie.isEmpty() || dniOdStr.isEmpty() || dniDoStr.isEmpty()) {
                Toast.makeText(MainActivity.this, "Wypeleni wszystkie pola", Toast.LENGTH_SHORT).show();
                return;
            }

            int dzienOd = Integer.parseInt(dniOdStr);
            int dzienDo = Integer.parseInt(dniDoStr);

            int miesiacOdLiczba = spinnerOd.getSelectedItemPosition();
            int miesiacDoLiczba = spinnerDo.getSelectedItemPosition();

            if (miesiacOdLiczba > miesiacDoLiczba || (miesiacOdLiczba == miesiacDoLiczba && dzienOd > dzienDo)) {
                Toast.makeText(MainActivity.this, "Niepoprawna data", Toast.LENGTH_SHORT).show();
                return;
            }

            if (czyTerminZajety(miesiacOdLiczba, dzienOd, miesiacDoLiczba, dzienDo)) {
                Toast.makeText(MainActivity.this, "W tym terminie jest juz wyjazd", Toast.LENGTH_SHORT).show();
                return;
            }

            Wakacje noweWakacje = new Wakacje(nazwa, gdzie, cena, miesiacOd, miesiacDo, dzienOd, dzienDo);
            listaWakacji.add(noweWakacje);
            adapter.notifyDataSetChanged();

            czyscFormularz();
        });

        seekBarCena.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                tvCena.setText(String.valueOf(i));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    private void czyscFormularz() {
        etNazwa.setText("");
        etGdzie.setText("");
        etOdDni.setText("");
        etDoDni.setText("");
        seekBarCena.setProgress(0);
        spinnerOd.setSelection(0);
        spinnerDo.setSelection(0);
    }
    private boolean czyTerminZajety(int nowyMiesiacOd, int nowyDzienOd, int nowyMiesiacDo, int nowyDzienDo) {
        int nowyStart = nowyMiesiacOd * 31 + nowyDzienOd;
        int nowyKoniec = nowyMiesiacDo * 31 + nowyDzienDo;

        for (Wakacje w : listaWakacji) {
            int istnStart = pobierzIndeksMiesiaca(w.getMiesiacOd()) * 31 + w.getDzienOd();
            int istnKoniec = pobierzIndeksMiesiaca(w.getMiesiacDo()) * 31 + w.getDzienDo();

            if (nowyStart <= istnKoniec && nowyKoniec >= istnStart) {
                return true;
            }
        }
        return false;
    }

    private int pobierzIndeksMiesiaca(String nazwaMiesiaca) {
        String[] miesiace = getResources().getStringArray(R.array.dates);
        for (int i = 0; i < miesiace.length; i++) {
            if (miesiace[i].equals(nazwaMiesiaca)) {
                return i;
            }
        }
        return 0;
    }


}
