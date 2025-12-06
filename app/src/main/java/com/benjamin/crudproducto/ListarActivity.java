package com.benjamin.crudproducto;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.ArrayList;
import java.util.List;

public class ListarActivity extends AppCompatActivity {

    ListView listView;
    List<Producto> listaProductos;
    List<String> listaNombres;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar);

        db = FirebaseFirestore.getInstance();
        listView = findViewById(R.id.lista_productos);
        Button btnAgregar = findViewById(R.id.btn_ir_agregar);

        listaProductos = new ArrayList<>();
        listaNombres = new ArrayList<>();

        // Botón Agregar
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ListarActivity.this, AgregarActivity.class));
            }
        });

        // Cargar Datos desde Firestore
        db.collection("productos").get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            listaProductos.clear();
                            listaNombres.clear();
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                Producto p = document.toObject(Producto.class);
                                p.setId(document.getId()); // Guardamos el ID de Firestore

                                listaProductos.add(p);
                                listaNombres.add(p.getNombre());
                            }
                            ArrayAdapter<String> adapter = new ArrayAdapter<>(ListarActivity.this, android.R.layout.simple_list_item_1, listaNombres);
                            listView.setAdapter(adapter);
                        } else {
                            Toast.makeText(ListarActivity.this, "Error al cargar lista", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

        // Click en item para ver detalle
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Producto seleccionado = listaProductos.get(position);
                Intent intent = new Intent(ListarActivity.this, VerActivity.class);
                intent.putExtra("ID_PRODUCTO", seleccionado.getId()); // Pasamos el ID String
                startActivity(intent);
            }
        });
    }
}