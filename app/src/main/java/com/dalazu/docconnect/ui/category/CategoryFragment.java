package com.dalazu.docconnect.ui.category;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.Category;
import com.dalazu.docconnect.utils.CategoryAdapter;

import java.util.ArrayList;

public class CategoryFragment extends Fragment {
    private RecyclerView recyclerView;
    private ArrayList<Category> categorylist;
    private CategoryAdapter adapter;

    public CategoryFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_category, container, false);

        recyclerView = view.findViewById(R.id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL,false);
        recyclerView.setLayoutManager(linearLayoutManager);

        categorylist = new ArrayList<>();
        categorylist.add(new Category("https://pngfre.com/wp-content/uploads/human-heart-45-300x300.png","Cardiologist"));
        categorylist.add(new Category("https://static.vecteezy.com/system/resources/previews/047/467/873/non_2x/human-kidney-internal-organ-donation-day-transparent-background-cut-out-free-png.png","kidney"));
        categorylist.add(new Category("https://static.vecteezy.com/system/resources/previews/047/078/588/non_2x/3d-human-liver-on-transparent-background-png.png","liver"));
        categorylist.add(new Category("https://png.pngtree.com/png-clipart/20210912/original/pngtree-human-ear-structure-png-image_6727752.jpg","Ent"));
        categorylist.add(new Category("https://pngfre.com/wp-content/uploads/human-heart-45-300x300.png","Cardiologist"));
        categorylist.add(new Category("https://pngfre.com/wp-content/uploads/human-heart-45-300x300.png","Cardiologist"));

        adapter = new CategoryAdapter(categorylist);
        recyclerView.setAdapter(adapter);

        return view;
    }
}