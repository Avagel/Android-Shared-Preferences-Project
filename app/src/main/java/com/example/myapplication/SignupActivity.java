package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SignupActivity extends AppCompatActivity {
    SharedPreferences sp;
    EditText email;
    EditText password;
    Button btn;
    TextView loginLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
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
        btn= findViewById(R.id.checkUser);
        loginLink = findViewById(R.id.signupLink);


        btn.setOnClickListener((v)->{
            String userEmail = email.getText().toString();
            String userPassword = password.getText().toString();

            if (!Patterns.EMAIL_ADDRESS.matcher(userEmail).matches() || userEmail.isEmpty()){
                Toast.makeText(this,"Invalid Email",Toast.LENGTH_SHORT).show();
                return;
            }

            boolean exists = !sp.getString(userEmail, "").isEmpty();

            if (exists){
                Toast.makeText(SignupActivity.this,"User Exists",Toast.LENGTH_SHORT).show();
                if (userPassword.isEmpty()){
                    Toast.makeText(this,"Invalid Password",Toast.LENGTH_SHORT).show();
                }
            }else{
                SharedPreferences.Editor editor = sp.edit();
                editor.putString(userEmail,userPassword);
                editor.apply();
                Log.d("All", "Not Exists");

                Toast.makeText(SignupActivity.this,"login complete ",Toast.LENGTH_SHORT).show();
                getSharedPreferences(userEmail,MODE_PRIVATE);
            }

        });
        loginLink.setClickable(true);
        loginLink.setOnClickListener((v)->{
            Intent intent = new Intent(SignupActivity.this,LoginActivity.class);
            startActivity(intent);
        });





    }
}