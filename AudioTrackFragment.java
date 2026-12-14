package com.example.a1130_xyn;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.io.InputStream;

public class AudioTrackFragment extends Fragment {
    private AudioTrack audioTrack;
    private Thread playThread;
    private boolean isPlaying = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_audio_track,container,false);
        Button btnPlay = view.findViewById(R.id.btnAtPlay);
        Button btnStop = view.findViewById(R.id.btnAtStop);

        int sampleRate = 44100;
        int channelCfg = AudioFormat.CHANNEL_OUT_STEREO;
        int audioFormat = AudioFormat.ENCODING_PCM_16BIT;
        int minBufSize = AudioTrack.getMinBufferSize(sampleRate,channelCfg,audioFormat);

        audioTrack = new AudioTrack.Builder()
                .setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build())
                .setAudioFormat(new AudioFormat.Builder()
                        .setSampleRate(sampleRate)
                        .setChannelMask(channelCfg)
                        .setEncoding(audioFormat).build())
                .setBufferSizeInBytes(minBufSize)
                .build();

        btnPlay.setOnClickListener(v->{
            if(isPlaying) return;
            isPlaying = true;
            audioTrack.play();
            playThread = new Thread(()->{
                try {
                    requireActivity().runOnUiThread(() -> {
                        Toast.makeText(requireContext(), "请放入 test.pcm 到 raw 文件夹才能播放PCM音频", Toast.LENGTH_SHORT).show();
                    });

                }catch (Exception e){e.printStackTrace();}
            });
            playThread.start();
        });

        btnStop.setOnClickListener(v->{
            isPlaying = false;
            if(playThread!=null) playThread.interrupt();
            if(audioTrack!=null){
                audioTrack.stop();
                audioTrack.flush();
            }
        });

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        isPlaying = false;
        if(playThread!=null) playThread.interrupt();
        if(audioTrack!=null){
            audioTrack.release();
            audioTrack=null;
        }
    }
}
