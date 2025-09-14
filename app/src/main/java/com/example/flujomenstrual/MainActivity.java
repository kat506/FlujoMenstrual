package com.example.flujomenstrual;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected = null;
            if(item.getItemId() == R.id.nav_ciclo) selected = new FragmentCicloActivity();
            else if(item.getItemId() == R.id.nav_antojos) selected = new FragmentAntojosActivity();
            else if(item.getItemId() == R.id.nav_carinosos) selected = new FragmentCarinososActivity();

            getSupportFragmentManager().beginTransaction().replace(R.id.container, selected).commit();
            return true;
        });

        // default
        getSupportFragmentManager().beginTransaction().replace(R.id.container, new FragmentCicloActivity()).commit();
    }
}