package com.example.myapplication;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Map;

public class EditTextAdapter extends RecyclerView.Adapter<EditTextAdapter.ViewHolder> {

    private List<String> editTextValues;
    Context context;
    Map<String,String> map;
    List<String> inputList;
    String currentUser;
    public EditTextAdapter(Map<String,String> map,List<String> inputList, Context context,String currentUser) {
//        this.editTextValues = editTextValues;
        this.context = context;
        this.map = map;
        this.inputList  = inputList;
        this.currentUser = currentUser;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        EditText editText;
        CheckBox isDone;


        public ViewHolder(View itemView) {
            super(itemView);
            editText = itemView.findViewById(R.id.editText);
            isDone = itemView.findViewById(R.id.isDone);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_edit_text_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        String key = inputList.get(position);
        String value = map.get(key);

        holder.editText.setText(value.trim());
        holder.editText.setTag(key);

        holder.editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                String key = inputList.get(holder.getAdapterPosition());
                map.put(key, s.toString());

                SharedPreferences sp = context.getSharedPreferences(currentUser, MODE_PRIVATE);
                sp.edit().putString(key, s.toString()).apply();
            }

            // other methods can be empty
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });
        if(checkHolder(holder.editText)){
            removeTask(holder.editText, holder.isDone);
        }

        holder.isDone.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String text = holder.editText.getText().toString();
            if (isChecked){
                Log.d("TaskJustCompleted",Integer.toString(holder.getAdapterPosition()));
                removeTask(holder.editText,holder.isDone);
            }else {
                reAddTask(holder.editText);
            }
        });
    }

    @Override
    public int getItemCount() {
        return inputList.size();
    }

    public Boolean checkHolder(EditText editText){
        Boolean isDone = false;
        SharedPreferences sp = context.getSharedPreferences("NotesIsDone",MODE_PRIVATE);
        String text = editText.getText().toString();

        return sp.getAll().containsKey(text);


    }
    public void reAddTask(EditText editText){
        SharedPreferences sp = context.getSharedPreferences("NotesIsDone",MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        String text = editText.getText().toString();

        sp.getAll().forEach((k,v)->{
            if (k.equals(text)){
                editor.remove(k);
                editor.apply();
            }
        });

        editText.setPaintFlags(editText.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        editText.setTextColor(Color.WHITE);
    }
    public void removeTask(EditText editText,CheckBox isDone){
        SharedPreferences sp = context.getSharedPreferences("NotesIsDone",MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        String text = editText.getText().toString();

        editor.putString(text,"true");
        editor.apply();
        editText.setTextColor(Color.RED);
        editText.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
        isDone.setChecked(true);

    }


}

