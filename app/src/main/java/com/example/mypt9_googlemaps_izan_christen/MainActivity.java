package com.example.mypt9_googlemaps_izan_christen;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnCoordinates, btnCity, btnCurrent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCoordinates = findViewById(R.id.btnCoordinates);
        btnCity = findViewById(R.id.btnCity);
        btnCurrent = findViewById(R.id.btnCurrent);

        btnCoordinates.setOnClickListener(v ->
                startActivity(new Intent(this, CoordinatesActivity.class)));

        btnCity.setOnClickListener(v ->
                startActivity(new Intent(this, CityActivity.class)));

        btnCurrent.setOnClickListener(v ->
                startActivity(new Intent(this, CurrentLocationActivity.class)));
    }
}