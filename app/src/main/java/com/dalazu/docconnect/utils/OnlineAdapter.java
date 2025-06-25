package com.dalazu.docconnect.utils;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.Category;
import com.dalazu.docconnect.model.Online;
import com.squareup.picasso.Picasso;

import java.util.List;

public class OnlineAdapter extends RecyclerView.Adapter<OnlineAdapter.OnlineViewHolder>{

    private List<Online> onlinedoctorlist;
    private OnlineClickListener listener;

    public OnlineAdapter(List<Online> onlinedoctorlist) {
        this.onlinedoctorlist = onlinedoctorlist;
    }

    @NonNull
    @Override
    public OnlineAdapter.OnlineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout_online_doctor, parent, false);
        return new OnlineAdapter.OnlineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OnlineAdapter.OnlineViewHolder holder, int position) {
        Online online = onlinedoctorlist.get(position);
        holder.bind(online);

    }

    @Override
    public int getItemCount() {
        return onlinedoctorlist.size();
    }

    public class OnlineViewHolder extends RecyclerView.ViewHolder {
        private ImageView doctorImage,doctorOnline;
        public OnlineViewHolder(@NonNull View itemView) {
            super(itemView);
            doctorImage = itemView.findViewById(R.id.iv_doctor_img);
            doctorOnline = itemView.findViewById(R.id.iv_doctor_online);
        }

        public void bind(Online online) {
            Picasso.get().load(online.getDoctorImage()).into(doctorImage);
            Picasso.get().load(online.getOnlineButton()).into(doctorOnline);

        }
    }
}
