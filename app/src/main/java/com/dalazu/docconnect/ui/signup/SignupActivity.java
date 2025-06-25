package com.dalazu.docconnect.ui.signup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.dalazu.docconnect.dashboard.DashboardActivity;
import com.dalazu.docconnect.R;
import com.dalazu.docconnect.ui.signIn.SigninActivity;

public class SignupActivity extends AppCompatActivity {
    private Button btnSignUp;
    private TextView tvsignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        btnSignUp = findViewById(R.id.btn_sign_up);
        tvsignUp = findViewById(R.id.tv_sign_up);

        tvsignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SignupActivity.this, SigninActivity.class));
            }
        });

        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SignupActivity.this, DashboardActivity.class));
//                return false;
            }
        });

    }
}