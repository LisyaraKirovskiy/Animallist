package com.lisyara.animallist;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class recycle extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycle);

        RecyclerView rv=findViewById(R.id.animals);
        List<Animal> animals=new ArrayList<>();
        animals.add(new Animal("Шарик", "Собака"));
        animals.add(new Animal("Пушок", "Кот"));
        animals.add(new Animal("Кеша", "Попугай"));
        animals.add(new Animal("Стив", "Хомяк"));
        animals.add(new Animal("Крош", "Кролик"));

        AdapterAnimal adapter = new AdapterAnimal(animals);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

    }
}