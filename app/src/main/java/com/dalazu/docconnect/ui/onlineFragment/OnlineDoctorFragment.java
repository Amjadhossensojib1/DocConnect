package com.dalazu.docconnect.ui.onlineFragment;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.Online;
import com.dalazu.docconnect.utils.OnlineAdapter;

import java.util.ArrayList;


public class OnlineDoctorFragment extends Fragment {
    private RecyclerView recyclerView;
    private ArrayList<Online> doctoronlineList;
    private OnlineAdapter adapter;



    public OnlineDoctorFragment() {
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view =  inflater.inflate(R.layout.fragment_online_doctor, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL,false);
        recyclerView.setLayoutManager(linearLayoutManager);

        doctoronlineList = new ArrayList<>();
        doctoronlineList.add(new Online("https://www.pngall.com/wp-content/uploads/8/Man-PNG-Free-Download.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png"));
        doctoronlineList.add(new Online("https://www.pngall.com/wp-content/uploads/8/Man-PNG-Free-Download.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png"));
        doctoronlineList.add(new Online("https://www.pngall.com/wp-content/uploads/8/Man-PNG-Free-Download.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png"));
        doctoronlineList.add(new Online("https://www.pngall.com/wp-content/uploads/8/Man-PNG-Free-Download.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png"));
        doctoronlineList.add(new Online("https://www.pngall.com/wp-content/uploads/8/Man-PNG-Free-Download.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png"));
        doctoronlineList.add(new Online("https://www.pngall.com/wp-content/uploads/8/Man-PNG-Free-Download.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png"));
        doctoronlineList.add(new Online("https://www.pngall.com/wp-content/uploads/8/Man-PNG-Free-Download.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png"));
        doctoronlineList.add(new Online("https://www.pngall.com/wp-content/uploads/8/Man-PNG-Free-Download.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png"));

        adapter = new OnlineAdapter(doctoronlineList);
        recyclerView.setAdapter(adapter);

        return view;
    }
}