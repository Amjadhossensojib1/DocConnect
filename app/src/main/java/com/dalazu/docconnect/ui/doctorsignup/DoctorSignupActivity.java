package com.dalazu.docconnect.ui.doctorsignup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.Doctor;
import com.dalazu.docconnect.ui.doctorsignin.DoctorSigninActivity;
import com.dalazu.docconnect.ui.homefragment.HomeFragment;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class DoctorSignupActivity extends AppCompatActivity {

    private FirebaseDatabase database;
    private DatabaseReference reference;

    private TextInputEditText etdoctorImg,etdoctorName,etdoctorSpecialist,etdoctorEmail,etdoctorPassword;
    private Button btnAddDoctor;
    private Doctor doctor;
    private TextView btntvSignin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_signup);


        // Get instance of Firebase database
        database = FirebaseDatabase.getInstance();

        // Get reference for the database
        reference = database.getReference("doctor");


        etdoctorImg = findViewById(R.id.et_doctor_img);
        etdoctorName = findViewById(R.id.et_doctor_name);
        etdoctorSpecialist = findViewById(R.id.et_doctor_specialist);
        etdoctorEmail = findViewById(R.id.et_doctor_email);
        etdoctorPassword = findViewById(R.id.et_doctor_password);

        btnAddDoctor = findViewById(R.id.btn_doctor_signup);
        btntvSignin = findViewById(R.id.tv_doctorsign_in);

        btntvSignin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(DoctorSignupActivity.this, DoctorSigninActivity.class));
            }
        });

        doctor = new Doctor();

        btnAddDoctor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String image = etdoctorImg.getText().toString().trim();
                String name = etdoctorName.getText().toString().trim();
                String specialist = etdoctorSpecialist.getText().toString().trim();
                String email = etdoctorEmail.getText().toString().trim();
                String password = etdoctorPassword.getText().toString().trim();

                addDoctorToDatabase(image, name, specialist,email,password);
            }
        });
    }

    private void addDoctorToDatabase(String image, String name, String specialist,String email,String password) {

        if (image.isEmpty() && name.isEmpty() && specialist.isEmpty() && email.isEmpty() && password.isEmpty() ){
            Toast.makeText(DoctorSignupActivity.this, "Please add some data.", Toast.LENGTH_SHORT).show();
        }else {
            addDataToFirebase(image, name, specialist,email,password);

        }
    }

    private void addDataToFirebase(String image, String name, String specialist,String email,String password) {

        doctor.setDoctorImg(image);
        doctor.setDoctorName(name);
        doctor.setDoctorSpecialist(specialist);
        doctor.setDoctorEmail(email);
        doctor.setDoctorPassword(password);


        reference.push().setValue(doctor).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Toast.makeText(DoctorSignupActivity.this, "Data added successfully!", Toast.LENGTH_SHORT).show();
            }
        }).addOnFailureListener(error ->
                Toast.makeText(DoctorSignupActivity.this, "Failed to add data: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );


        etdoctorImg.setText("");
        etdoctorName.setText("");
        etdoctorSpecialist.setText("");
        etdoctorEmail.setText("");
        etdoctorPassword.setText("");
    }

}