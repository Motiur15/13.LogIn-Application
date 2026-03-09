package com.example.loginapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText usernameEditText, passwordEditText;
    TextView attemptsTextView;
    int counter=3;

    Button loginButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        usernameEditText = (EditText) findViewById(R.id.usernameEditTextId);
        passwordEditText = (EditText) findViewById(R.id.passwordEditTextId);
        attemptsTextView=(TextView)findViewById(R.id.attemptsTextViewId);

        loginButton = (Button) findViewById(R.id.loginButtonId);
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = usernameEditText.getText().toString().trim();// trim use for delete white space at start and end
                String password = passwordEditText.getText().toString().trim();


                if (username.equals("Android") && password.equals("cse1234")) {
                    Intent intent = new Intent(MainActivity.this, ProfilePage.class);
                    startActivity(intent);
                }

             else
                {


                    counter--;
                    attemptsTextView.setText("Remainning attempts:"+counter);
                    if(counter==0)
                    {
                        loginButton.setEnabled(false);
                    }




                }


            }


        });

    }
}