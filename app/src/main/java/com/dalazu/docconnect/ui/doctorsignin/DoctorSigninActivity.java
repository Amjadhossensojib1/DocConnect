package com.dalazu.docconnect.ui.doctorsignin;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.dashboard.DashboardActivity;
import com.dalazu.docconnect.ui.doctorsignup.DoctorSignupActivity;
import com.dalazu.docconnect.ui.homefragment.HomeFragment;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class DoctorSigninActivity extends AppCompatActivity {

    private Button signinDoctor;
    private TextView btntvSignup;
    private EditText etEmail, etPassword;
    private FirebaseDatabase database;
    private DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_signin);

        signinDoctor = findViewById(R.id.btn_doctor_signin);
        btntvSignup = findViewById(R.id.tv_doctorsingup);
        etEmail = findViewById(R.id.et_email_address);
        etPassword = findViewById(R.id.et_password);

        btntvSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(DoctorSigninActivity.this, DoctorSignupActivity.class));
            }
        });
        database = FirebaseDatabase.getInstance();
        reference = database.getReference("doctor");


        signinDoctor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
                    Toast.makeText(DoctorSigninActivity.this, "Please enter both email and password", Toast.LENGTH_SHORT).show();
                    return;
                }

                reference.orderByChild("doctorEmail").equalTo(email)
                        .addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if (snapshot.exists()) {
                                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                        String dbPassword = dataSnapshot.child("doctorPassword").getValue(String.class);

                                        if (dbPassword != null && dbPassword.equals(password)) {
                                            // Login successful
                                            Toast.makeText(DoctorSigninActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                                            startActivity(new Intent(DoctorSigninActivity.this, DashboardActivity.class));
                                            finish();
                                        } else {
                                            Toast.makeText(DoctorSigninActivity.this, "Incorrect Password", Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                } else {
                                    Toast.makeText(DoctorSigninActivity.this, "Email not found", Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {
                                Toast.makeText(DoctorSigninActivity.this, "Database Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });
    }
}
