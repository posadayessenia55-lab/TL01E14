package com.example.tl01examen323020014;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ListaContactosTL01Examen323020014 extends AppCompatActivity {

    private ContactDbHelper db;
    private List<Contact> lista;           // objetos Contact
    private ArrayList<String> nombres;     // textos mostrados en ListView
    private ArrayAdapter<String> adapter;
    private ListView listView;
    private EditText editBuscar;

    private Contact seleccionado = null;   // contacto actualmente seleccionado

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        db = new ContactDbHelper(this);

        Button btnAtras      = findViewById(R.id.btnAtras);
        editBuscar           = findViewById(R.id.editBuscar);
        listView             = findViewById(R.id.listViewContactos);
        Button btnCompartir  = findViewById(R.id.btnCompartir);
        Button btnVerImagen  = findViewById(R.id.btnVerImagen);
        Button btnEliminar   = findViewById(R.id.btnEliminar);
        Button btnEditar     = findViewById(R.id.btnEditar);
        Button btnLlamar     = findViewById(R.id.btnLlamar);

        // ← Atrás
        btnAtras.setOnClickListener(v -> finish());

        // Cargar datos
        cargarLista();

        // Selección en la lista
        listView.setOnItemClickListener((parent, view, position, id) -> {
            seleccionado = lista.get(position);
            Toast.makeText(this, "Seleccionado: " + seleccionado.getName(), Toast.LENGTH_SHORT).show();
        });

        // Buscar
        editBuscar.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (adapter != null) adapter.getFilter().filter(s);
            }
            @Override public void afterTextChanged(android.text.Editable s) {}
        });

        // Compartir
        btnCompartir.setOnClickListener(v -> {
            if (!verificarSeleccion()) return;
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT,
                    "Contacto:\n" + seleccionado.getName() + "\nTel: " + seleccionado.getPhone());
            startActivity(Intent.createChooser(share, "Compartir vía"));
        });

        // Ver imagen
        btnVerImagen.setOnClickListener(v -> {
            if (!verificarSeleccion()) return;

            String img = seleccionado.getImage();
            if (img == null || img.equals("no_imagen")) {
                Toast.makeText(this, "Este contacto no tiene imagen", Toast.LENGTH_SHORT).show();
                return;
            }

            ImageView iv = new ImageView(this);
            iv.setImageURI(Uri.parse(img));
            new AlertDialog.Builder(this)
                    .setView(iv)
                    .setPositiveButton("Cerrar", null)
                    .show();
        });

        // Eliminar
        btnEliminar.setOnClickListener(v -> {
            if (!verificarSeleccion()) return;

            new AlertDialog.Builder(this)
                    .setTitle("Eliminar")
                    .setMessage("¿Eliminar a " + seleccionado.getName() + "?")
                    .setPositiveButton("Sí", (d, w) -> {
                        // Asegúrate de tener este método en tu DbHelper
                        db.deleteContact(seleccionado.getId());
                        cargarLista();
                        seleccionado = null;
                        Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        // Editar (abre MainActivity con el id)
        btnEditar.setOnClickListener(v -> {
            if (!verificarSeleccion()) return;

            Intent i = new Intent(this, MainActivity.class);
            i.putExtra("editar_id", seleccionado.getId());
            startActivity(i);
        });

        // Llamar (abre pantalla de llamada que usa ACTION_CALL)
        btnLlamar.setOnClickListener(v -> {
            if (!verificarSeleccion()) return;

            new AlertDialog.Builder(this)
                    .setTitle("Llamar")
                    .setMessage("¿Deseas llamar a " + seleccionado.getName() + "?")
                    .setPositiveButton("Llamar", (d, w) -> {
                        Intent i = new Intent(this, LlamadaTL01Examen323020014.class);
                        i.putExtra("nombre", seleccionado.getName());
                        i.putExtra("telefono", seleccionado.getPhone());
                        startActivity(i);
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });
    }

    private boolean verificarSeleccion() {
        if (seleccionado == null) {
            Toast.makeText(this, "Seleccione un contacto de la lista", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void cargarLista() {
        lista = db.getContacts();
        nombres = new ArrayList<>();
        for (Contact c : lista) {
            // Muestra nombre y teléfono en dos líneas
            nombres.add(c.getName() + "\n" + c.getPhone());
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nombres);
        listView.setAdapter(adapter);
    }
}
