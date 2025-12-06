package com.benjamin.crudproducto;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class AgregarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar);

        // Inicializar Firestore
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        EditText edtNombre = findViewById(R.id.input_nuevo_nombre);
        EditText edtDesc = findViewById(R.id.input_nueva_descripcion);
        Button btnGuardar = findViewById(R.id.btn_guardar_nuevo);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = edtNombre.getText().toString();
                String desc = edtDesc.getText().toString();

                if (!nombre.isEmpty() && !desc.isEmpty()) {
                    // Crear mapa de datos
                    Map<String, Object> producto = new HashMap<>();
                    producto.put("nombre", nombre);
                    producto.put("descripcion", desc);

                    // Guardar en colección "productos"
                    db.collection("productos")
                            .add(producto)
                            .addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
                                @Override
                                public void onSuccess(DocumentReference documentReference) {
                                    Toast.makeText(AgregarActivity.this, "Guardado correctamente", Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(AgregarActivity.this, ListarActivity.class);
                                    startActivity(intent);
                                    finish();
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(Exception e) {
                                    Toast.makeText(AgregarActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
                                }
                            });
                } else {
                    Toast.makeText(AgregarActivity.this, "Complete los campos", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}