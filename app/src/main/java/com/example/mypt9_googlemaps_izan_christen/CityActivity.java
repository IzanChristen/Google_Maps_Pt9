package com.example.mypt9_googlemaps_izan_christen;

import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class CityActivity extends AppCompatActivity implements OnMapReadyCallback {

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
        builder.setTitle("Introdueix una població");

        final android.widget.EditText input = new android.widget.EditText(this);
        builder.setView(input);

        builder.setPositiveButton("Buscar", (dialog, which) -> {
            String city = input.getText().toString();

            Geocoder geocoder = new Geocoder(this, Locale.getDefault());

            try {
                List<Address> list = geocoder.getFromLocationName(city, 1);

                if (list != null && !list.isEmpty()) {
                    Address address = list.get(0);
                    LatLng location = new LatLng(address.getLatitude(), address.getLongitude());

                    mMap.clear();
                    mMap.addMarker(new MarkerOptions().position(location).title(city));
                    mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 12));
                } else {
                    Toast.makeText(this, "Població no trobada", Toast.LENGTH_SHORT).show();
                }

            } catch (IOException e) {
                Toast.makeText(this, "Error Geocoder", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel·lar", null);
        builder.show();
    }
}