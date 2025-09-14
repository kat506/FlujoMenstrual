package com.example.flujomenstrual;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FragmentAntojosActivity extends Fragment {

    TextView tvAntojos;
    Button btnCargarAntojos, btnAgregarAntojo;
    EditText etNuevoAntojo;

    // Lista dinámica de antojos
    List<String> listaAntojos = new ArrayList<>(Arrays.asList("Chocolate", "Helado", "Pizza", "Donas"));

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.activity_fragment_antojos, container, false);
        tvAntojos = v.findViewById(R.id.tvAntojos);
        btnCargarAntojos = v.findViewById(R.id.btnCargarAntojos);
        btnAgregarAntojo = v.findViewById(R.id.btnAgregarAntojo);
        etNuevoAntojo = v.findViewById(R.id.etNuevoAntojo);

        // Botón para agregar antojo
        btnAgregarAntojo.setOnClickListener(view -> {
            String nuevo = etNuevoAntojo.getText().toString().trim();
            if(!nuevo.isEmpty()){
                listaAntojos.add(nuevo);
                etNuevoAntojo.setText("");
            }
        });

        // Botón para mostrar antojos
        btnCargarAntojos.setOnClickListener(view -> {
            tvAntojos.setText("Antojos: " + listaAntojos);
        });

        return v;
    }
}
