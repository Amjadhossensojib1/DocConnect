package com.dalazu.docconnect.utils;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.model.Message;
import com.dalazu.docconnect.ui.chattingActivity.ChattingActivity;
import com.dalazu.docconnect.ui.doctordetailspage.DoctordetailsActivity;
import com.squareup.picasso.Picasso;

import java.util.List;

public class MessageAdapter  extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder>{
    private List<Message> messageList;
    private MessageClickListener listener;

    public MessageAdapter(List<Message> messageList) {
        this.messageList = messageList;
    }

    @NonNull
    @Override
    public MessageAdapter.MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout_message, parent, false);
        return new MessageAdapter.MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageAdapter.MessageViewHolder holder, int position) {
        Message message = messageList.get(position);
        holder.bind(message);

    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    public class MessageViewHolder extends RecyclerView.ViewHolder {
        private ImageView messagedocImg,messagedoctorOnline;
        private TextView messagedocName;
        private TextView messagedocRecentmess;
        public MessageViewHolder(@NonNull View itemView) {
            super(itemView);
            messagedocImg = itemView.findViewById(R.id.iv_online_doctorImg);
            messagedoctorOnline = itemView.findViewById(R.id.message_doctor_online);
            messagedocName = itemView.findViewById(R.id.doctor_name);
            messagedocRecentmess =itemView.findViewById(R.id.recent_message);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(view.getContext(), ChattingActivity.class);
                    view.getContext().startActivity(intent);
//                    return false;
                }
            });
        }

        public void bind(Message message) {

            Picasso.get().load(message.getMessagedocImg()).into(messagedocImg);
            Picasso.get().load(message.getMessagedocOnline()).into(messagedoctorOnline);
            messagedocName.setText(message.getMessagedocName());
            messagedocRecentmess.setText(message.getRecentMessage());
        }
    }
}
