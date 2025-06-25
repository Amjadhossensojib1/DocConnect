package com.dalazu.docconnect.ui.chattingActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.ui.adieocall.AdieocallActivity;
import com.dalazu.docconnect.ui.videocallActivity.VideocallActivity;
import com.dalazu.docconnect.utils.BaseActivity;

public class ChattingActivity extends BaseActivity {
    private ImageView btnVideoCall;
    private ImageView btnadieoCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatting);

        setupToolbar(R.id.toolbar);

        btnadieoCall = findViewById(R.id.adio_cell);
        btnadieoCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ChattingActivity.this, AdieocallActivity.class));
            }
        });

        btnVideoCall = findViewById(R.id.video_cell);
        btnVideoCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ChattingActivity.this, VideocallActivity.class));
//                return false;
            }
        });
    }
}