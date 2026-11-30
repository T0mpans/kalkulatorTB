
package com.example.kalkulator2tb;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editText1, editText2, editText3;
    Button buttonLosuj;
    ListView listView;

    ArrayAdapter<Integer> arrayAdapter;
    ArrayList<Integer> listaLosowe;

    Button buttonMediana, buttonDominanta, buttonSuma, buttonMax, buttonMin, buttonsrednia;
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText1 = findViewById(R.id.editTextText);
        editText2 = findViewById(R.id.editTextText2);
        editText3 = findViewById(R.id.editTextText3);

        buttonLosuj = findViewById(R.id.button);
        listView = findViewById(R.id.listView);

        buttonMediana = findViewById(R.id.button2);
        buttonDominanta = findViewById(R.id.button3);
        buttonSuma = findViewById(R.id.button4);
        buttonMax = findViewById(R.id.button5);
        buttonMin = findViewById(R.id.button6);
        buttonsrednia = findViewById(R.id.button7);
        textView = findViewById(R.id.textView3);

        listaLosowe = new ArrayList<>();

        arrayAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaLosowe
        );


        listView.setAdapter(arrayAdapter);

        buttonLosuj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int ile = Integer.parseInt(editText1.getText().toString());
                int a = Integer.parseInt(editText2.getText().toString());
                int b = Integer.parseInt(editText3.getText().toString());
                if (ile <= 0) {
                    Toast.makeText(MainActivity.this,
                            "Podaj liczbę większą od 0!",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                if (a > b) {
                    Toast.makeText(MainActivity.this,
                            "Pierwsza granica musi być mniejsza od drugiej!",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                listaLosowe.clear();

                Losowe.losuj(ile, a, b, listaLosowe);

                arrayAdapter.notifyDataSetChanged();
            }
        });

        buttonMediana.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        if (listaLosowe.size()%2==0){
                            int srodekL, srodekP;
                            srodekL = listaLosowe.get(listaLosowe.size()/2-1);
                            srodekP = listaLosowe.get(listaLosowe.size()/2);
                            double mediana = (srodekL+srodekP)/2;
                            textView.setText("srodekL: "+srodekL + ", srodekP: "+srodekP+", mediana: "+ mediana);
                        }else{
                            int srodek;
                            srodek = listaLosowe.get(listaLosowe.size()/2);
                            double mediana = (srodek);
                            textView.setText("Mediana: "+ mediana);
                        }
                    }
                }
        );
    }
}
