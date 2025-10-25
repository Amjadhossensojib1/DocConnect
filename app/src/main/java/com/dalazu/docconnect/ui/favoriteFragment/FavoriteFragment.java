package com.dalazu.docconnect.ui.favoriteFragment;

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
import java.util.Set;

public class FavoriteFragment extends Fragment {

    private RecyclerView recyclerView;
    private DoctorAdapter adapter;
    private ArrayList<Doctor> favoriteDoctors;
    private DatabaseReference reference;

    public FavoriteFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorite, container, false);

        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        favoriteDoctors = new ArrayList<>();
        adapter = new DoctorAdapter(getContext(), favoriteDoctors);
        recyclerView.setAdapter(adapter);

        reference = FirebaseDatabase.getInstance().getReference("doctor");
        loadFavoriteDoctors();

        return view;
    }

    private void loadFavoriteDoctors() {
        Set<String> favoriteIds = FavoriteSharedPreference.getAllFavorites(getContext());
        if (favoriteIds == null || favoriteIds.isEmpty()) {
            favoriteDoctors.clear();
            adapter.notifyDataSetChanged();
            return;
        }

        reference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                favoriteDoctors.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Doctor doctor = dataSnapshot.getValue(Doctor.class);
                    if (doctor != null) {
                        doctor.setId(dataSnapshot.getKey());
                        if (favoriteIds.contains(doctor.getId())) {
                            favoriteDoctors.add(doctor);
                        }
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }
}
