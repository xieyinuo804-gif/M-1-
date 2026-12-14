package com.example.a1130_xyn;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.io.IOException;

public class SoundPoolFragment extends Fragment {
    private static final int MAX_STREAMS = 5;
    private SoundPool soundPool;
    private int[] soundId = new int[4];
    private boolean isLoaded = false;
    private Button btnRaw1,btnAsset1,btnRaw2,btnAsset2;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_soundpool,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ToggleButton toggleBtn = view.findViewById(R.id.toggleBtn);
        btnRaw1 = view.findViewById(R.id.btnRaw1);
        btnAsset1 = view.findViewById(R.id.btnAsset1);
        btnRaw2 = view.findViewById(R.id.btnRaw2);
        btnAsset2 = view.findViewById(R.id.btnAsset2);

        toggleBtn.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if(isChecked){
                AudioAttributes attr = new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build();
                soundPool = new SoundPool.Builder()
                        .setMaxStreams(MAX_STREAMS)
                        .setAudioAttributes(attr)
                        .build();

                soundPool.setOnLoadCompleteListener((soundPool1, sampleId, status) -> isLoaded = true);

                soundId[0] = soundPool.load(getContext(), R.raw.destroy,1);
                soundId[2] = soundPool.load(getContext(), R.raw.one,1);
                try {
                    soundId[1] = loadAssetSound("gun.wav");
                    soundId[3] = loadAssetSound("two.wav");
                } catch (IOException e) { e.printStackTrace(); }
                setButtonEnable(true);
            }else{
                if(soundPool != null){
                    soundPool.release();
                    soundPool = null;
                }
                isLoaded = false;
                setButtonEnable(false);
            }
        });

        btnRaw1.setOnClickListener(v->{
            if(isLoaded) soundPool.play(soundId[0],1f,1f,1,0,1f);
        });
        btnAsset1.setOnClickListener(v->{
            if(isLoaded) soundPool.play(soundId[1],1f,1f,1,0,1f);
        });
        btnRaw2.setOnClickListener(v->{
            if(isLoaded) soundPool.play(soundId[2],1f,1f,1,0,1f);
        });
        btnAsset2.setOnClickListener(v->{
            if(isLoaded) soundPool.play(soundId[3],1f,1f,1,0,1f);
        });
    }

    private int loadAssetSound(String fileName) throws IOException {
        AssetFileDescriptor afd = requireContext().getAssets().openFd(fileName);
        return soundPool.load(afd,1);
    }

    private void setButtonEnable(boolean b){
        btnRaw1.setEnabled(b);
        btnAsset1.setEnabled(b);
        btnRaw2.setEnabled(b);
        btnAsset2.setEnabled(b);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if(soundPool!=null){
            soundPool.release();
            soundPool=null;
        }
    }
}
