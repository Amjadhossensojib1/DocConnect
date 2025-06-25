package com.dalazu.docconnect.ui.editeFragment;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface EditFragment {
    @NonNull
    Dialog onCreateDialog(@Nullable Bundle savedInstanceState);

    void setCancelable(boolean b);

}
