package com.benjamin.crudproducto;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class VerActivity extends AppCompatActivity {

    TextView tvNombre, tvDesc, tvCodigo;
    Button btnEditar, btnEliminar;
    FirebaseFirestore db;
    String idProducto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver);

        db = FirebaseFirestore.getInstance();

        // Recibir ID (String)
        idProducto = getIntent().getStringExtra("ID_PRODUCTO");

        tvCodigo = findViewById(R.id.tv_ver_codigo);
        tvNombre = findViewById(R.id.tv_ver_nombre);
        tvDesc = findViewById(R.id.tv_ver_desc);
        btnEditar = findViewById(R.id.btn_ir_editar);
        btnEliminar = findViewById(R.id.btn_eliminar);

        tvCodigo.setText("ID: " + idProducto);

        // Cargar datos
        db.collection("productos").document(idProducto).get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        if (documentSnapshot.exists()) {
                            Producto p = documentSnapshot.toObject(Producto.class);
                            tvNombre.setText("Nombre: " + p.getNombre());
                            tvDesc.setText("Descripción: " + p.getDescripcion());
                        }
                    }
                });

        // Eliminar
        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db.collection("productos").document(idProducto).delete()
                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                Toast.makeText(VerActivity.this, "Eliminado", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(VerActivity.this, ListarActivity.class));
                                finish();
                            }
                        });
            }
        });

        // Editar
        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VerActivity.this, EditarActivity.class);
                intent.putExtra("ID_PRODUCTO", idProducto);
                startActivity(intent);
            }
        });
    }
}