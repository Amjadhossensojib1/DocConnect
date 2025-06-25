package com.dalazu.docconnect.ui.favoriteFragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.Doctor;
import com.dalazu.docconnect.utils.DoctorAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class FavoriteFragment extends Fragment {

    private RecyclerView recyclerView;
    private DoctorAdapter adapter;
    private ArrayList<Doctor> favoriteDoctors;

    public FavoriteFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorite, container, false);

        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        favoriteDoctors = new ArrayList<>();

//        loadFavoriteDoctors(favoriteDoctors);


        recyclerView.setAdapter(adapter);

        return view;
    }

    private void loadFavoriteDoctors() {
//        Set<String> favoriteIds = FavoriteSharedPreference.getAllFavorites(getContext());
//        for (Doctors doctors : allDoctors) {
//            if (favoriteIds.contains(doctors.getId())) {
//                favoriteDoctors.add(doctors);
//            }
//        }
    }
}
