package com.example.tl01examen323020014;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class LlamadaTL01Examen323020014 extends AppCompatActivity {

    String telefono, nombre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_llamada_tl01_examen323020014); // ✅ CORREGIDO

        TextView txtNombre = findViewById(R.id.txtNombreLlamada);
        TextView txtTelefono = findViewById(R.id.txtNumeroLlamada);
        Button btnMarcar = findViewById(R.id.btnMarcar);
        Button btnAtras = findViewById(R.id.btnAtrasLlamada);

        nombre = getIntent().getStringExtra("nombre");
        telefono = getIntent().getStringExtra("telefono");

        txtNombre.setText(nombre);
        txtTelefono.setText(telefono);

        btnMarcar.setOnClickListener(v -> hacerLlamada());
        btnAtras.setOnClickListener(v -> finish());
    }

    private void hacerLlamada() {
        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + telefono));

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CALL_PHONE}, 1);
        } else {
            startActivity(intent);
        }
    }
}
