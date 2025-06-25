package com.dalazu.docconnect.ui.onboard;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.dalazu.docconnect.R;
import com.dalazu.docconnect.ui.signIn.SigninActivity;
import com.dalazu.docconnect.ui.userentry.UserEntryActivity;

public class OnboardActivity extends AppCompatActivity {
    private Button btnGetstarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboard);
        btnGetstarted = findViewById(R.id.btn_getstarted);
        btnGetstarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(OnboardActivity.this, UserEntryActivity.class));
//                return false;
            }
        });

    }
}