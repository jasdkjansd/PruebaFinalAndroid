package com.benjamin.crudproducto;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Tu XML de bienvenida

        // Hilo de 5 segundos (Requisito 1)
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Redirigir a ListarActivity
                Intent intent = new Intent(MainActivity.this, ListarActivity.class);
                startActivity(intent);
                finish();
            }
        }, 5000);
    }
}