package com.dalazu.docconnect.ui.signIn;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.dalazu.docconnect.dashboard.DashboardActivity;
import com.dalazu.docconnect.R;
import com.dalazu.docconnect.ui.signup.SignupActivity;

public class SigninActivity extends AppCompatActivity {
    private TextView tvSignIn;
    private Button btnSignIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        btnSignIn = findViewById(R.id.btn_sign_in);
        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SigninActivity.this, DashboardActivity.class));
//                return false;
            }
        });
        tvSignIn = findViewById(R.id.tv_signin);
        tvSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SigninActivity.this, SignupActivity.class));
//                return false;
            }
        });

    }
}