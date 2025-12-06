package com.benjamin.crudproducto;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class EditarActivity extends AppCompatActivity {

    EditText edtNombre, edtDesc;
    Button btnActualizar;
    FirebaseFirestore db;
    String idProducto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        db = FirebaseFirestore.getInstance();
        idProducto = getIntent().getStringExtra("ID_PRODUCTO");

        edtNombre = findViewById(R.id.edt_editar_nombre);
        edtDesc = findViewById(R.id.edt_editar_desc);
        btnActualizar = findViewById(R.id.btn_actualizar_final);

        // Cargar datos actuales
        db.collection("productos").document(idProducto).get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        if (documentSnapshot.exists()) {
                            Producto p = documentSnapshot.toObject(Producto.class);
                            edtNombre.setText(p.getNombre());
                            edtDesc.setText(p.getDescripcion());
                        }
                    }
                });

        // Actualizar
        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nuevoNombre = edtNombre.getText().toString();
                String nuevaDesc = edtDesc.getText().toString();

                db.collection("productos").document(idProducto)
                        .update("nombre", nuevoNombre, "descripcion", nuevaDesc)
                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                Toast.makeText(EditarActivity.this, "Actualizado", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(EditarActivity.this, ListarActivity.class));
                                finish();
                            }
                        });
            }
        });
    }
}