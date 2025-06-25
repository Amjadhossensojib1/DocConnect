package com.dalazu.docconnect.ui.homefragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.ui.category.CategoryFragment;
import com.dalazu.docconnect.ui.doctorsfragment.DoctorsFragment;


public class HomeFragment extends Fragment {

    public HomeFragment() {

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        View view = inflater.inflate(R.layout.fragment_home, container, false);

        Fragment categoryFragment = new CategoryFragment();
        Fragment doctorFragment = new DoctorsFragment();

        FragmentTransaction transaction = getChildFragmentManager().beginTransaction();
        transaction.add(R.id.category_container, categoryFragment);
        transaction.add(R.id.doctorlist_container, doctorFragment);
        transaction.commit();
        return view;
    }
}