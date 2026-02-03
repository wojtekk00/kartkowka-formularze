package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText editTextNazwa;
    private EditText editTextCena;
    private CheckBox checkBoxPromocja;
    private SeekBar seekBarProcent;
    private RadioGroup radioGroupKategoria;
    private Button buttonZapisz;
    private TextView textViewProdukt;
    private int procent;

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

        editTextNazwa = findViewById(R.id.editTextNazwa);
        editTextCena = findViewById(R.id.editTextCena);
        checkBoxPromocja = findViewById(R.id.checkBoxPromocja);
        seekBarProcent = findViewById(R.id.seekBarProcent);
        radioGroupKategoria = findViewById(R.id.radioGroupKategoria);
        buttonZapisz = findViewById(R.id.buttonZapisz);
        textViewProdukt = findViewById(R.id.textViewProdukt);

        seekBarProcent.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                procent = i;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        buttonZapisz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nazwa = editTextNazwa.getText().toString();
                int cena = Integer.parseInt(editTextCena.getText().toString());
                boolean czyPromocja;
                if (checkBoxPromocja.isChecked()){
                    czyPromocja = true;
                }
                else{
                    czyPromocja = false;
                }
                if(czyPromocja == false){
                    procent = 0;
                }
                int id = radioGroupKategoria.getCheckedRadioButtonId();
                RadioButton kategoriaRB = radioGroupKategoria.findViewById(id);
                String kategoria = kategoriaRB.getText().toString();

                Produkt produkt = new Produkt(nazwa, cena, czyPromocja, procent, kategoria);

                textViewProdukt.setText(produkt.toString());
            }
        });
    }
}