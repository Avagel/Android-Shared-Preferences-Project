package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ViewNotesActivity extends AppCompatActivity {
    SharedPreferences sp;


    FragmentManager fragmentManager = getSupportFragmentManager();


    Map<String,String> map;
    List<String> inputList;
    EditTextAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_notes);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    protected void onStart() {
        super.onStart();
        Intent intent = getIntent();
        String currentUser  = intent.getStringExtra("currentUser");

        Button addBtn = findViewById(R.id.addBtn);
        ImageView reload = findViewById(R.id.reload);
        reload.setClickable(true);
        reload.setOnClickListener((v)->{
            this.onStart();
        });

        sp = getApplicationContext().getSharedPreferences(currentUser, MODE_PRIVATE);

        map = (Map<String, String>) sp.getAll();

        inputList  = new ArrayList<>(map.keySet());
        adapter = new EditTextAdapter(map,inputList,getApplicationContext(),currentUser);

        AddTaskFragment fragment = new AddTaskFragment(adapter,currentUser);

        sp.registerOnSharedPreferenceChangeListener((sharedPreferences, key) -> {
            Log.d("Swipe new", "onStart: ");
            loadRecycle(map);
        });

        Log.d("Swipe start", "onStart: " + inputList);
        loadRecycle(map);

        addBtn.setOnClickListener((v)->{
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.setCustomAnimations(R.anim.slide_in_bottom,0);
            fragmentTransaction.replace(R.id.fragment_container, fragment);
            fragmentTransaction.commit();
        });




    }

    public void loadRecycle(Map<String,String> map){
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        ItemTouchHelper.SimpleCallback simpleCallback =
                new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {

                    @Override
                    public boolean onMove(RecyclerView recyclerView,
                                          RecyclerView.ViewHolder viewHolder,
                                          RecyclerView.ViewHolder target) {
                        return false; // no drag & drop here
                    }

                    @Override
                    public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                        int position = viewHolder.getAdapterPosition();
                        if (position == RecyclerView.NO_POSITION) {
                            return; // The item is no longer valid, so do nothing
                        }

                        if (direction == ItemTouchHelper.LEFT) {
                            // 🌀 Trigger animation or handler
                            String key = inputList.get(position);
                            Log.d("Swipe", "onSwiped: " + key);

                            SharedPreferences.Editor editor = sp.edit();
                            editor.remove(key);
                            editor.apply();
                            map.remove(key);
                            inputList.remove(position);
                            adapter.notifyItemRemoved(position);
                        }
                    }

                };

        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(simpleCallback);
        itemTouchHelper.attachToRecyclerView(recyclerView);


    }





}
