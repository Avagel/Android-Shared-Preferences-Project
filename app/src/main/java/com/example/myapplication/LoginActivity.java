package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {
    SharedPreferences sp;
    EditText email;
    EditText password;
    TextView signupLink;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onStart() {
        super.onStart();

        sp = getSharedPreferences("Users",MODE_PRIVATE);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        btn= findViewById(R.id.loginBtn);
        signupLink = findViewById(R.id.signupLink);
        signupLink.setClickable(true);
        signupLink.setOnClickListener((v)->{
            finish();
        });

        btn.setOnClickListener((v)->{
            String userEmail = email.getText().toString();
            String userPassword = password.getText().toString();

            boolean exists = !sp.getString(userEmail, "").isEmpty();


            if (exists){
                if(sp.getString(userEmail, "").equals(userPassword)){
                    Toast.makeText(this,"Login Complete",Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this,ViewNotesActivity.class);
                    intent.putExtra("currentUser",userEmail);
                    startActivity(intent);
                }
                else {
                    Toast.makeText(this,"Invalid Password",Toast.LENGTH_SHORT).show();

                }
            }else{
                Toast.makeText(this,"Check Email Again",Toast.LENGTH_SHORT).show();
            }

        });





    }
}