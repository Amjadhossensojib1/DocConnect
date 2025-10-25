package com.dalazu.docconnect.ui.doctorsfragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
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

import java.util.ArrayList;

public class DoctorsFragment extends Fragment {

    private RecyclerView recyclerView;
    private ArrayList<Doctor> doctorlist;
    private DoctorAdapter adapter;
    private DatabaseReference reference;

    public DoctorsFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_doctors, container, false);

        recyclerView = view.findViewById(R.id.recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        doctorlist = new ArrayList<>();
        adapter = new DoctorAdapter(getContext(), doctorlist);
        recyclerView.setAdapter(adapter);

        reference = FirebaseDatabase.getInstance().getReference("doctor");

        loadDoctors();

        return view;
    }

    private void loadDoctors() {
        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                doctorlist.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Doctor doctor = dataSnapshot.getValue(Doctor.class);

                    if (doctor != null) {
                        // ✅ Firebase key টা doctor ID হিসেবে সেট করো
                        doctor.setId(dataSnapshot.getKey());
                        doctorlist.add(doctor);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }
}
