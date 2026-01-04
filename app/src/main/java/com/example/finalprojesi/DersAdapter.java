package com.example.finalprojesi;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;



public class DersAdapter extends RecyclerView.Adapter<DersAdapter.ViewHolder> {

    List<Ders> liste;

    public DersAdapter(List<Ders> liste) {
        this.liste = liste;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Ders d = liste.get(position);
        holder.t1.setText("Kredi: " + d.kredi + "  Harf: " + d.harf);
        holder.t2.setText("Ort: " + d.ortalama);
    }

    @Override
    public int getItemCount() {
        return liste.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView t1, t2;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            t1 = itemView.findViewById(android.R.id.text1);
            t2 = itemView.findViewById(android.R.id.text2);
        }
    }
}

