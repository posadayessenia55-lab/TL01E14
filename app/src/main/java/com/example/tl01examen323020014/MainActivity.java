package com.example.tl01examen323020014;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView img;
    Uri imagenURI = null;
    ContactDbHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new ContactDbHelper(this);

        EditText txtNombre = findViewById(R.id.txtNombre);
        EditText txtTelefono = findViewById(R.id.txtTelefono);
        EditText txtNota = findViewById(R.id.txtNota);
        Spinner spinnerPais = findViewById(R.id.spinnerPais);
        img = findViewById(R.id.imgContacto);

        Button btnImagen = findViewById(R.id.btnImagen);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnVer = findViewById(R.id.btnVerContactos);

        String[] paises = {"Seleccionar pais", "Honduras (+504)", "Guatemala (+502)", "El Salvador (+503)", "Nicaragua (+505)", "Costa Rica (+506)", "México (+52)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, paises);
        spinnerPais.setAdapter(adapter);

        btnImagen.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_PICK);
            i.setType("image/*");
            startActivityForResult(i, 1);
        });

        btnGuardar.setOnClickListener(v -> {
            if (txtNombre.getText().toString().isEmpty() ||
                    txtTelefono.getText().toString().isEmpty() ||
                    txtNota.getText().toString().isEmpty()) {
                Toast.makeText(this, "Completar todos los datos", Toast.LENGTH_SHORT).show();
                return;
            }

            String imgFinal = (imagenURI != null) ? imagenURI.toString() : "no_imagen";

            db.addContact(new Contact(
                    txtNombre.getText().toString(),
                    txtTelefono.getText().toString(),
                    imgFinal
            ));

            Toast.makeText(this, "Guardado correctamente", Toast.LENGTH_SHORT).show();

            txtNombre.setText("");
            txtTelefono.setText("");
            txtNota.setText("");
            img.setImageResource(android.R.drawable.ic_menu_gallery);
        });

        btnVer.setOnClickListener(v -> startActivity(new Intent(this, ListaContactosTL01Examen323020014.class)));
    }

    @Override
    protected void onActivityResult(int rq, int rs, Intent data) {
        super.onActivityResult(rq, rs, data);
        if (rq == 1 && rs == RESULT_OK && data != null) {
            imagenURI = data.getData();
            img.setImageURI(imagenURI);
        }
    }
}
