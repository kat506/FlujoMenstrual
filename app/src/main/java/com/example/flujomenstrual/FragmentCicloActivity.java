package com.example.flujomenstrual;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class FragmentCicloActivity extends Fragment {

    TextView tvResultado;
    Button btnCalcular, btnFecha;
    EditText etCiclo, etSangrado;
    CardView resultCard;
    Calendar fechaUltimoPeriodo = Calendar.getInstance();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.activity_fragment_ciclo, container, false);

        tvResultado = v.findViewById(R.id.tvResultado);
        btnCalcular = v.findViewById(R.id.btnCalcular);
        btnFecha = v.findViewById(R.id.btnFecha);
        etCiclo = v.findViewById(R.id.etCiclo);
        etSangrado = v.findViewById(R.id.etSangrado);
        resultCard = v.findViewById(R.id.result_card);

        resultCard.setVisibility(View.GONE);

        // Elegir fecha
        btnFecha.setOnClickListener(view -> {
            int year = fechaUltimoPeriodo.get(Calendar.YEAR);
            int month = fechaUltimoPeriodo.get(Calendar.MONTH);
            int day = fechaUltimoPeriodo.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog picker = new DatePickerDialog(getContext(), (datePicker, y, m, d) -> {
                fechaUltimoPeriodo.set(y, m, d);
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                btnFecha.setText("Fecha: " + sdf.format(fechaUltimoPeriodo.getTime()));
            }, year, month, day);
            picker.show();
        });

        // Calcular próximos días
        btnCalcular.setOnClickListener(view -> {
            String cicloStr = etCiclo.getText().toString().trim();

            if (cicloStr.isEmpty()) {
                tvResultado.setText("Ingresa la duración de tu ciclo (días entre períodos)");
                resultCard.setVisibility(View.VISIBLE);
                return;
            }

            int duracionCiclo = Integer.parseInt(cicloStr);
            int diasSangrado = 0;
            String sangradoStr = etSangrado.getText().toString().trim();
            if (!sangradoStr.isEmpty()) {
                diasSangrado = Integer.parseInt(sangradoStr);
            }

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

            // Próximo período
            Calendar proximoPeriodo = (Calendar) fechaUltimoPeriodo.clone();
            proximoPeriodo.add(Calendar.DAY_OF_MONTH, duracionCiclo);

            String resultado = "Inicio del período: " + sdf.format(fechaUltimoPeriodo.getTime()) + "\n" +
                    "Duración del sangrado: " + diasSangrado + " días\n" +
                    "Próximo período estimado: " + sdf.format(proximoPeriodo.getTime()) + "\n";

            // Ovulación y ventana fértil
            if (duracionCiclo < 14) {
                resultado += "Ciclo demasiado corto para estimar ovulación y ventana fértil.";
            } else {
                Calendar ovulacion = (Calendar) fechaUltimoPeriodo.clone();
                ovulacion.add(Calendar.DAY_OF_MONTH, duracionCiclo - 14);

                Calendar ventanaFertilInicio = (Calendar) ovulacion.clone();
                ventanaFertilInicio.add(Calendar.DAY_OF_MONTH, -5); // ventana fértil 5 días
                Calendar ventanaFertilFin = (Calendar) ovulacion.clone();

                resultado += "Ovulación estimada: " + sdf.format(ovulacion.getTime()) + "\n" +
                        "Ventana fértil: " + sdf.format(ventanaFertilInicio.getTime()) +
                        " - " + sdf.format(ventanaFertilFin.getTime());
            }

            tvResultado.setText(resultado);
            resultCard.setVisibility(View.VISIBLE);
        });

        return v;
    }
}
