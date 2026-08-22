package com.example.recycler;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ClienteRetrofit {

    // Para pruebas locales, reemplaza con la IP de tu servidor (ej. http://192.168.1.226:8888/WebServiceEstadios/)
    private static final String URL_BASE = "http://10.0.2.2:8888/WebServiceEstadios/";
    private static Retrofit retrofit;

    public static Retrofit getCliente() {

        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(URL_BASE)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }

        return retrofit;
    }
}