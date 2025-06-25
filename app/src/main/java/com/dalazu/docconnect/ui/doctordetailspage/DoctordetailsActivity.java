package com.dalazu.docconnect.ui.doctordetailspage;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.DateModel;
import com.dalazu.docconnect.utils.BaseActivity;
import com.dalazu.docconnect.utils.DateAdapter;

import java.util.ArrayList;

public class DoctordetailsActivity extends BaseActivity {
    private RecyclerView recyclerView;
    private ArrayList<DateModel> datelist;
    private DateAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctordetails);

        setupToolbar(R.id.toolbar);

        recyclerView = findViewById(R.id.recycler_view);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(layoutManager);

        datelist = new ArrayList<>();
        datelist.add(new DateModel("01", "Sun"));
        datelist.add(new DateModel("02", "Mon"));
        datelist.add(new DateModel("03", "Tue"));
        datelist.add(new DateModel("04", "Wed"));
        datelist.add(new DateModel("05", "Thu"));
        datelist.add(new DateModel("06", "Fri"));
        datelist.add(new DateModel("07", "Sat"));

        adapter = new DateAdapter(datelist);
        recyclerView.setAdapter(adapter);
    }
}
