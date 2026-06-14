package com.lisyara.animallist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterAnimal extends RecyclerView.Adapter<AdapterAnimal.AnimalViewHolder> {
    List<Animal> animals;

    public AdapterAnimal(List<Animal> animals) {
        this.animals = animals;
    }

    public static class AnimalViewHolder extends RecyclerView.ViewHolder {
        TextView tvType;
        TextView tvName;

        public AnimalViewHolder(View view) {
            super(view);
            tvType = view.findViewById(R.id.type);
            tvName = view.findViewById(R.id.name);
        }
    }

    @NonNull
    @Override
    public AnimalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_item_animal, parent, false);
        return new AnimalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimalViewHolder holder, int position) {
        Animal animal=animals.get(position);
        holder.tvType.setText("Вид: "+animal.getType());
        holder.tvName.setText("Название: "+animal.getName());
    }

    @Override
    public int getItemCount() {
        return animals.size();
    }
}
