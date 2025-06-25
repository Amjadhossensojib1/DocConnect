package com.dalazu.docconnect.ui.userentry;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.dalazu.docconnect.ui.doctorsignin.DoctorSigninActivity;
import com.dalazu.docconnect.R;
import com.dalazu.docconnect.ui.doctorsignup.DoctorSignupActivity;
import com.dalazu.docconnect.ui.signIn.SigninActivity;

public class UserEntryActivity extends AppCompatActivity {
    private Button btnPatient;
    private Button btnDoctor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_entry);

        btnPatient = findViewById(R.id.btn_patient);
        btnDoctor = findViewById(R.id.btn_doctor);

        btnDoctor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(UserEntryActivity.this, DoctorSigninActivity.class));
            }
        });
        btnPatient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(UserEntryActivity.this, SigninActivity.class));
            }
        });

    }
}