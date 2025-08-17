package com.example.myapplication;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class AddTaskFragment extends Fragment {
    EditTextAdapter adapter;
    String currentUser;
    public AddTaskFragment(EditTextAdapter adapter,String currentUser){
        this.adapter = adapter;
        this.currentUser = currentUser;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the fragment layout
        return inflater.inflate(R.layout.activity_add_notes, container, false);
    }

    @Override
    public void onStart() {

        super.onStart();
        SharedPreferences sp;
        TextView doneBtn = getActivity().findViewById(R.id.doneBtn);
        doneBtn.setClickable(true);

        sp = getActivity().getSharedPreferences(currentUser,MODE_PRIVATE);

        SharedPreferences.Editor editor = sp.edit();
        SharedPreferences.Editor editor1 = sp.edit();

        doneBtn.setOnClickListener((v)->{

            Log.d("NewTask", sp.getAll().toString());


            EditText input = getActivity().findViewById(R.id.inputNewTask);
            String taskName = input.getText().toString();
            if (taskName.isEmpty())
                return;
            TaskModel task = new TaskModel(taskName);
            
            editor.putString(task.getID(),task.getText());
            editor.apply();
            Toast.makeText(getContext(),"Task Added",Toast.LENGTH_SHORT).show();

            input.setText("");
            requireActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(0,R.anim.slide_out_top).remove(AddTaskFragment.this).commit();

        });

        Button closeAddBtn = getActivity().findViewById(R.id.closeAddBtn);


        closeAddBtn.setOnClickListener((v)->{
            requireActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(0,R.anim.slide_out_top).remove(AddTaskFragment.this).commit();
        });

    }



}
