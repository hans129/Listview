package com.example.listview;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AdapterList adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recycler_view);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        List<ItemList> itemList = new ArrayList<>();
        
        itemList.add(new ItemList(
                "Indonesia Merdeka",
                "Indonesia Merdeka Tahun 1945",
                "https://via.placeholder.com/150"
        ));
        
        itemList.add(new ItemList(
                "Universitas Bandung",
                "Universitas Teknologi Bandung berdiri pada tahun 1991",
                "https://via.placeholder.com/150"
        ));
        
        itemList.add(new ItemList(
                "Lebaran Idul Adha 2026",
                "Hari Raya Idul Adha 1447 H jatuh pada hari Rabu, 27 Mei 2026",
                "https://via.placeholder.com/150"
        ));

        adapter = new AdapterList(itemList);
        recyclerView.setAdapter(adapter);
    }
}