package com.example.mypt9_googlemaps_izan_christen;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class CoordinatesActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(v -> showDialog());
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
    }

    private void showDialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Introdueix Latitud i Longitud");

        final android.view.View view = getLayoutInflater()
                .inflate(R.layout.dialog_coordinates, null);

        builder.setView(view);

        builder.setPositiveButton("Anar", (dialog, which) -> {
            try {
                double lat = Double.parseDouble(
                        ((android.widget.EditText)view.findViewById(R.id.etLat)).getText().toString());
                double lng = Double.parseDouble(
                        ((android.widget.EditText)view.findViewById(R.id.etLng)).getText().toString());

                LatLng location = new LatLng(lat, lng);
                mMap.clear();
                mMap.addMarker(new MarkerOptions().position(location));
                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 12));

            } catch (Exception e) {
                Toast.makeText(this, "Coordenades incorrectes", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel·lar", null);
        builder.show();
    }
}