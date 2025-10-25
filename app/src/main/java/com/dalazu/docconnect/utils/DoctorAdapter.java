package com.dalazu.docconnect.utils;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

    private final List<Doctor> doctorList;
    private final Context context;

    public DoctorAdapter(Context context, List<Doctor> doctorList) {
        this.context = context;
        this.doctorList = doctorList;
    }

    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_layout_doctors, parent, false);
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

    class DoctorViewHolder extends RecyclerView.ViewHolder {

        private final ImageView doctorImg, favoriteIcon;
        private final TextView doctorName, doctorSpecialist;

        public DoctorViewHolder(@NonNull View itemView) {
            super(itemView);
            doctorImg = itemView.findViewById(R.id.doctor_img);
            doctorName = itemView.findViewById(R.id.doctor_name);
            doctorSpecialist = itemView.findViewById(R.id.doctor_deg);
            favoriteIcon = itemView.findViewById(R.id.iv_favorite);
        }

        public void bind(Doctor doctor) {
            // Doctor data
            Picasso.get().load(doctor.getDoctorImg()).into(doctorImg);
            doctorName.setText(doctor.getDoctorName());
            doctorSpecialist.setText(doctor.getDoctorSpecialist());

            // ✅ প্রতিবার bind() হলে favorite স্ট্যাটাস ঠিকভাবে সেট হবে
            boolean isFavorite = FavoriteSharedPreference.isFavorite(context, doctor.getId());
            favoriteIcon.setImageResource(isFavorite ? R.drawable.ic_fild_favorite : R.drawable.ic_favorite);

            // ✅ Favorite টগল
            favoriteIcon.setOnClickListener(v -> {
                boolean current = FavoriteSharedPreference.isFavorite(context, doctor.getId());

                if (current) {
                    FavoriteSharedPreference.removeFavorite(context, doctor.getId());
                } else {
                    FavoriteSharedPreference.addFavorite(context, doctor.getId());
                }

                // ✅ শুধু এই আইটেমের state আপডেট করো
                notifyItemChanged(getAdapterPosition());
            });

            // ✅ Doctor details পেজে যাওয়ার জন্য
            itemView.setOnClickListener(v -> {
                Intent intent = new Intent(context, DoctordetailsActivity.class);
                intent.putExtra("doctorId", doctor.getId());
                context.startActivity(intent);
            });
        }
    }
}
