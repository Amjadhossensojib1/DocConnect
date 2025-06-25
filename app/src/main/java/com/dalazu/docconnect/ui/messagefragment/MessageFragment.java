package com.dalazu.docconnect.ui.messagefragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.dalazu.docconnect.ui.onlineFragment.OnlineDoctorFragment;
import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.Message;
import com.dalazu.docconnect.utils.MessageAdapter;

import java.util.ArrayList;

public class MessageFragment extends Fragment {
    private RecyclerView recyclerView;
    private ArrayList<Message> messagelist;
    private MessageAdapter adapter;


    public MessageFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_message, container, false);

        Fragment onlineFragment = new OnlineDoctorFragment();

        FragmentTransaction transaction = getChildFragmentManager().beginTransaction();
        transaction.add(R.id.online_container, onlineFragment);
        transaction.commit();

        recyclerView = view.findViewById(R.id.recycler_view);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        };
        recyclerView.setLayoutManager(layoutManager);

        messagelist = new ArrayList<>();
        messagelist.add(new Message("https://www.pngall.com/wp-content/uploads/2018/05/Doctor-PNG-Clipart.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Jahide Hasan","Recent message"));
        messagelist.add(new Message("https://www.freepnglogos.com/uploads/doctor-png/png-woman-doctor-transparent-woman-doctor-images-40.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Saima Islam","Recent message"));
        messagelist.add(new Message("https://pngimg.com/uploads/doctor/small/doctor_PNG16030.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Rabiul Alam","Recent message"));
        messagelist.add(new Message("https://www.freepnglogos.com/uploads/doctor-png/doctor-bulk-billing-doctors-chapel-hill-health-care-medical-3.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Shabnam Jahan","Recent message"));
        messagelist.add(new Message("https://www.pngmart.com/files/21/Male-Doctor-PNG-Photos.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Mizanur Rahman","Recent message"));
        messagelist.add(new Message("https://static.vecteezy.com/system/resources/thumbnails/041/408/858/small/ai-generated-a-smiling-doctor-with-glasses-and-a-white-lab-coat-isolated-on-transparent-background-free-png.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Nazmul Karim","Recent message"));
        messagelist.add(new Message("https://static.vecteezy.com/system/resources/thumbnails/041/408/858/small/ai-generated-a-smiling-doctor-with-glasses-and-a-white-lab-coat-isolated-on-transparent-background-free-png.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Nazmul Karim","Recent message"));
        messagelist.add(new Message("https://static.vecteezy.com/system/resources/thumbnails/041/408/858/small/ai-generated-a-smiling-doctor-with-glasses-and-a-white-lab-coat-isolated-on-transparent-background-free-png.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Nazmul Karim","Recent message"));
        messagelist.add(new Message("https://static.vecteezy.com/system/resources/thumbnails/041/408/858/small/ai-generated-a-smiling-doctor-with-glasses-and-a-white-lab-coat-isolated-on-transparent-background-free-png.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Nazmul Karim","Recent message"));
        messagelist.add(new Message("https://static.vecteezy.com/system/resources/thumbnails/041/408/858/small/ai-generated-a-smiling-doctor-with-glasses-and-a-white-lab-coat-isolated-on-transparent-background-free-png.png","https://www.onlygfx.com/wp-content/uploads/2022/03/green-circle-round-3d-button-1.png","Dr. Nazmul Karim","Recent message"));

        adapter = new MessageAdapter(messagelist);
        recyclerView.setAdapter(adapter);

        return view;
    }
}