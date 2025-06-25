package com.dalazu.docconnect.utils;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.Doctor;
import com.dalazu.docconnect.ui.doctordetailspage.DoctordetailsActivity;
import com.dalazu.docconnect.ui.favoriteFragment.FavoriteSharedPreference;
import com.squareup.picasso.Picasso;

import java.util.List;

public class DoctorAdapter extends RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder> {
    private List<Doctor> doctorList;
    private DoctorClickListener listener;

    public DoctorAdapter(List<Doctor> doctorList, DoctorClickListener listener) {
        this.doctorList = doctorList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout_doctors, parent, false);
        return new DoctorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoctorViewHolder holder, int position) {
        Doctor doctor = doctorList.get(position);
        holder.bind(doctor);
    }

    @Override
    public int getItemCount() {
        return doctorList.size();
    }

    public class DoctorViewHolder extends RecyclerView.ViewHolder {

//        private ImageView favoriteIcon;
        private ImageView doctorImg;
        private TextView doctorName, doctorSpecialist;

        public DoctorViewHolder(@NonNull View itemView) {
            super(itemView);

            doctorImg = itemView.findViewById(R.id.doctor_img);
            doctorName = itemView.findViewById(R.id.doctor_name);
            doctorSpecialist = itemView.findViewById(R.id.doctor_deg);
//            favoriteIcon = itemView.findViewById(R.id.iv_favorite);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Context context = itemView.getContext();
                    Intent intent = new Intent(context, DoctordetailsActivity.class);
                    context.startActivity(intent);
                }
            });

        }

        public void bind(Doctor doctor) {
            Picasso.get().load(doctor.getDoctorImg()).into(doctorImg);
            doctorName.setText(doctor.getDoctorName());
            doctorSpecialist.setText(doctor.getDoctorSpecialist());
        }
    }

    public interface DoctorClickListener {

        void onItemClick(Doctor doctor);

        void onLongClick(Doctor doctor);
    }
}
