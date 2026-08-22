package com.example.recycler;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class EstadiosAdapter extends RecyclerView.Adapter<EstadiosAdapter.ViewHolder> {

    private List<ItemEstadio> itemList;
    private Context context;

    public EstadiosAdapter(List<ItemEstadio> itemList, Context context) {
        this.itemList = itemList;
        this.context = context;
    }

    @NonNull
    @Override
    public EstadiosAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EstadiosAdapter.ViewHolder holder, int position) {
        ItemEstadio item = itemList.get(position);

        holder.textViewTitle.setText(item.getTitulo());

        Glide.with(context)
                .load("http://10.0.2.2:8888/WebServiceEstadios/" + item.getImagen())
                .into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        ImageView imageView;
        TextView textViewTitle;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.imgLogo);
            textViewTitle = itemView.findViewById(R.id.txtTit);

            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {

            int position = getAdapterPosition();

            if (position != RecyclerView.NO_POSITION) {

                ItemEstadio item = itemList.get(position);

                Intent intent = new Intent(context, Panel.class);

                intent.putExtra("img", item.getImagen());
                intent.putExtra("titulo", item.getTitulo());
                intent.putExtra("desc", item.getDescripcion());
                intent.putExtra("tel", item.getTel());
                intent.putExtra("correo", "nfl_tickets@nfl.com");
                intent.putExtra("web", item.getWeb());
                intent.putExtra("mapa", item.getMapa());

                context.startActivity(intent);
            }
        }
    }
}