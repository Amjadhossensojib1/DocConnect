package com.dalazu.docconnect.ui.doctorsfragment;

import static androidx.core.app.ActivityCompat.recreate;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.Doctor;
import com.dalazu.docconnect.utils.DoctorAdapter;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.io.Serializable;
import java.util.ArrayList;

public class DoctorsFragment extends Fragment {

    private FirebaseDatabase database;
    private DatabaseReference reference;
    private RecyclerView recyclerView;
    private ArrayList<Doctor> doctorlist;
    private DoctorAdapter adapter;

    public DoctorsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_doctors, container, false);

        // Get instance of Firebase database
        database = FirebaseDatabase.getInstance();

        // Get reference for the database
        reference = database.getReference("doctor");

        recyclerView = view.findViewById(R.id.recyclerview);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        };
        recyclerView.setLayoutManager(layoutManager);

        doctorlist = new ArrayList<>();
        retrieveDataFromFirebase();

        return view;
    }

    private void retrieveDataFromFirebase() {

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        Doctor doctor = dataSnapshot.getValue(Doctor.class);

                        doctorlist.add(doctor);


                        adapter = new DoctorAdapter(doctorlist, new DoctorAdapter.DoctorClickListener() {
                            @Override
                            public void onItemClick(Doctor doctor) {
                            }

                            private Object getSupportFragmentManager() {
                                return null;
                            }

                            @Override
                            public void onLongClick(Doctor doctor) {
                                showDeleteDialog(doctor);
                            }
                        });

                        recyclerView.setAdapter(adapter);

                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }
    private void showDeleteDialog(Doctor doctor) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Delete Food");
        builder.setMessage("Are you sure you want to delete this item?");

        builder.setPositiveButton("Yes", (dialog, which) -> {
            deleteDoctorData(doctor.getDoctorName());
        });

        builder.setNegativeButton("No", (dialog, which) -> {
            dialog.dismiss();
        });

        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }

    private void deleteDoctorData(String doctorName) {
        reference.orderByChild("doctorName").equalTo(doctorName)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        for (DataSnapshot dcotorSnapshot : snapshot.getChildren()) {
                            dcotorSnapshot.getRef().removeValue()
                                    .addOnSuccessListener(aVoid -> {
                                        recreate();
                                    })
                                    .addOnFailureListener(e -> {

                                    });
                        }
                    }

                    private void recreate() {
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });
    }
}
