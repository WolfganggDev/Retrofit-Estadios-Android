package com.example.recycler;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivityRecyclerView extends AppCompatActivity {

    private static final int REQUEST_PERMISSIONS_CODE = 100;

    RecyclerView recyclerView;
    EstadiosAdapter adaptador;
    List<ItemEstadio> listaContenedorEstadios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_recycler);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.rvEstadios);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        listaContenedorEstadios = new ArrayList<>();

        adaptador = new EstadiosAdapter(listaContenedorEstadios, this);
        recyclerView.setAdapter(adaptador);

        verificarYSolicitarPermisos();

        cargarDatos();
    }

    private void cargarDatos() {

        ApiService api = ClienteRetrofit.getCliente().create(ApiService.class);

        Call<List<ItemEstadio>> llamada = api.obtenerEstadios();

        llamada.enqueue(new Callback<List<ItemEstadio>>() {
            @Override
            public void onResponse(Call<List<ItemEstadio>> call, Response<List<ItemEstadio>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    listaContenedorEstadios.clear();
                    listaContenedorEstadios.addAll(response.body());

                    adaptador.notifyDataSetChanged();

                } else {
                    Toast.makeText(
                            MainActivityRecyclerView.this,
                            "No se encontraron datos",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(Call<List<ItemEstadio>> call, Throwable t) {
                Toast.makeText(
                        MainActivityRecyclerView.this,
                        "Error al conectar con la base de datos",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private void verificarYSolicitarPermisos() {

        List<String> permisosNecesarios = new ArrayList<>();

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {
            permisosNecesarios.add(Manifest.permission.CALL_PHONE);
        }

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            permisosNecesarios.add(Manifest.permission.ACCESS_FINE_LOCATION);
        }

        if (!permisosNecesarios.isEmpty()) {
            ActivityCompat.requestPermissions(
                    this,
                    permisosNecesarios.toArray(new String[0]),
                    REQUEST_PERMISSIONS_CODE
            );
        }
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_PERMISSIONS_CODE) {
            for (int resultado : grantResults) {
                if (resultado != PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(
                            this,
                            "Permisos denegados",
                            Toast.LENGTH_SHORT
                    ).show();
                    break;
                }
            }
        }
    }
}