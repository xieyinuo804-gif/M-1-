package com.example.a1130_xyn;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class IntentFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_intent,container,false);
        Button btn = view.findViewById(R.id.btnPlayExternal);

        btn.setOnClickListener(v->{
            Uri uri = Uri.parse("android.resource://"+requireContext().getPackageName()+"/"+R.raw.konan);
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(uri,"audio/*");
            startActivity(intent);
        });
        return view;
    }
}
