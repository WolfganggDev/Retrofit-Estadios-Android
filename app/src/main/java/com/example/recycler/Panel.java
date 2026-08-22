package com.example.recycler;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class Panel extends AppCompatActivity {

    // Para pruebas locales, reemplaza con la IP de tu servidor (ej. http://192.168.1.226:8888/WebServiceEstadios/)
    String ip = "http://10.0.2.2:8888/WebServiceEstadios/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_panel);

        ImageView imgDetalle = findViewById(R.id.imgDetalle);
        TextView txtTitulo = findViewById(R.id.txtTituloDetalle);
        TextView txtDesc = findViewById(R.id.txtDescDetalle);

        Button btnMapa = findViewById(R.id.btnMapa);
        Button btnLlamar = findViewById(R.id.btnLlamar);
        Button btnWeb = findViewById(R.id.btnWeb);

        Bundle datos = getIntent().getExtras();

        if (datos != null) {

            String imagen = datos.getString("img");
            String titulo = datos.getString("titulo");
            String descripcion = datos.getString("desc");
            String telefono = datos.getString("tel");
            String urlWeb = datos.getString("web");
            String uriMapa = datos.getString("mapa");

            String urlImagen = "http://" + ip + ":8888/WebServiceEstadios/imagenes/" + imagen;

            Glide.with(this)
                    .load(urlImagen)
                    .into(imgDetalle);

            txtTitulo.setText(titulo);
            txtDesc.setText(descripcion);

            btnMapa.setOnClickListener(v -> {
                Intent intentMapa = new Intent(Intent.ACTION_VIEW, Uri.parse(uriMapa));
                startActivity(intentMapa);
            });

            btnLlamar.setOnClickListener(v -> {
                try {
                    Intent intentLlamada = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + telefono));
                    startActivity(intentLlamada);
                } catch (SecurityException e) {
                    Toast.makeText(this, "Permiso de llamada denegado", Toast.LENGTH_SHORT).show();

                    Intent intentDial = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telefono));
                    startActivity(intentDial);
                }
            });

            btnWeb.setOnClickListener(v -> {
                Intent intentWeb = new Intent(Intent.ACTION_VIEW, Uri.parse(urlWeb));
                startActivity(intentWeb);
            });
        }
    }
}