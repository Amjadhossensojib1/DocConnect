//package com.dalazu.docconnect.ui.editeFragment;
//
//import android.app.Dialog;
//import android.content.Intent;
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.Button;
//
//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.appcompat.app.AlertDialog;
//import androidx.fragment.app.Fragment;
//
//import com.dalazu.docconnect.R;
//import com.dalazu.docconnect.model.Doctor;
//import com.dalazu.docconnect.ui.homefragment.HomeFragment;
//import com.google.android.material.textfield.TextInputEditText;
//import com.google.firebase.database.DataSnapshot;
//import com.google.firebase.database.DatabaseError;
//import com.google.firebase.database.DatabaseReference;
//import com.google.firebase.database.FirebaseDatabase;
//import com.google.firebase.database.ValueEventListener;
//
//public class EditeFragment extends Fragment implements EditFragment {
//
//    private FirebaseDatabase database;
//    private DatabaseReference reference;
//    private Doctor doctor;
//
//    private TextInputEditText etDoctorImage, etDoctorName, etDoctorSpecialist, etDoctorEmail, etDoctorPassword;
//    private Button btnEditprofile;
//
//    public EditeFragment() {
//        // Required empty public constructor
//    }
//
//    @Override
//    public View onCreateView(LayoutInflater inflater, ViewGroup container,
//                             Bundle savedInstanceState) {
//        return inflater.inflate(R.layout.fragment_edite, container, false);
//    }
//
//
//        @NonNull
//        @Override
//        public Dialog onCreateDialog(@Nullable Bundle savedInstanceState){
//            LayoutInflater inflater = LayoutInflater.from(getContext());
//            View view = inflater.inflate(R.layout.fragment_edite, null);
//
//            database = FirebaseDatabase.getInstance();
//            reference = database.getReference("doctor");
//
//
////            etDoctorImage = view.findViewById(R.id.et_edite_doctor_img);
//            etDoctorName = view.findViewById(R.id.et_edit_doctor_name);
//            etDoctorSpecialist = view.findViewById(R.id.et_doctor_specialist);
//            etDoctorEmail = view.findViewById(R.id.et_edit_doctoremail);
//            etDoctorPassword = view.findViewById(R.id.et_edite_doctorpassword);
//
//            btnEditprofile = view.findViewById(R.id.btn_edit_profile);
//
//
//            if (doctor != null) {
//                etDoctorImage.setText(doctor.getDoctorImg());
//                etDoctorName.setText(doctor.getDoctorName());
//                etDoctorSpecialist.setText(doctor.getDoctorSpecialist());
//                etDoctorEmail.setText(doctor.getDoctorEmail());
//                etDoctorPassword.setText(doctor.getDocotorPassword());
//            }
//
//            btnEditprofile.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//
//                    String image = etDoctorImage.getText().toString().trim();
//                    String name = etDoctorName.getText().toString().trim();
//                    String specialist = etDoctorSpecialist.getText().toString().trim();
//                    String email = etDoctorEmail.getText().toString().trim();
//                    String password = etDoctorPassword.getText().toString().trim();
//
//                    updateDoctorData(image, name, specialist, email, password);
//                }
//            });
//            AlertDialog alertDialog = new AlertDialog.Builder(getContext(), R.style.CustomDialogTheme).create();
//            alertDialog.setView(view);
//            return alertDialog;
//
//        }
//
//    @Override
//    public void setCancelable(boolean b) {
//
//    }
//
//    private void updateDoctorData(String image, String name, String specialist, String email, String password) {
//        reference.orderByChild("doctorName").equalTo(doctor.getDoctorName())
//                .addListenerForSingleValueEvent(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                        for (DataSnapshot docSnapshot : snapshot.getChildren()) {
//                            docSnapshot.getRef().child("doctorImage").setValue(image);
//                            docSnapshot.getRef().child("doctorName").setValue(name);
//                            docSnapshot.getRef().child("doctorSpecialist").setValue(specialist);
//                            docSnapshot.getRef().child("doctorEmail").setValue(email);
//                            docSnapshot.getRef().child("doctorPassword").setValue(password);
//                        }
//                        startActivity(new Intent(getContext(), HomeFragment.class));
////                        dismiss();
//                    }
//                    @Override
//                    public void onCancelled(@NonNull DatabaseError error) {
//                    }
//
//                });
//
//    }
//
//    public void show(Object supportFragmentManager, String editDialogFragment) {
//
//    }
//}
