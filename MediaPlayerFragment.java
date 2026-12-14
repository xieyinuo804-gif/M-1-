package com.example.a1130_xyn;

import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Locale;

public class MediaPlayerFragment extends Fragment {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private TextView tvCurrent, tvTotal;
    private Button btnPlay, btnPrev, btnControllerPlay, btnNext;
    private RadioGroup rgSource;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_media_player, container, false);

        seekBar = view.findViewById(R.id.seekBar);
        tvCurrent = view.findViewById(R.id.tvCurrent);
        tvTotal = view.findViewById(R.id.tvTotal);
        btnPlay = view.findViewById(R.id.btnPlay);
        btnPrev = view.findViewById(R.id.btnPrev);
        btnControllerPlay = view.findViewById(R.id.btnControllerPlay);
        btnNext = view.findViewById(R.id.btnNext);
        rgSource = view.findViewById(R.id.rgSource);

        loadPlayer(true);

        rgSource.setOnCheckedChangeListener((group, checkedId) -> {
            loadPlayer(false);
        });

        btnPlay.setOnClickListener(v -> togglePlay());
        btnControllerPlay.setOnClickListener(v -> togglePlay());

        btnPrev.setOnClickListener(v -> {
            if (mediaPlayer != null) mediaPlayer.seekTo(0);
        });
        btnNext.setOnClickListener(v -> {
            if (mediaPlayer != null) mediaPlayer.seekTo(mediaPlayer.getDuration());
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress);
                    tvCurrent.setText(timeFormat(progress));
                }
            }
            @Override public void onStartTrackingTouch(SeekBar sb) {}
            @Override public void onStopTrackingTouch(SeekBar sb) {}
        });

        return view;
    }

    private void loadPlayer(boolean first) {
        releasePlayer();
        mediaPlayer = new MediaPlayer();
        try {
            int checked = rgSource.getCheckedRadioButtonId();
            if (checked == R.id.radioAsset) {
                AssetFileDescriptor afd = requireContext().getAssets().openFd("konan.mp3");
                mediaPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
                afd.close();
            } else {
                mediaPlayer.setDataSource(getRawPath());
            }
            mediaPlayer.prepare();
            seekBar.setMax(mediaPlayer.getDuration());
            tvTotal.setText(timeFormat(mediaPlayer.getDuration()));
            tvCurrent.setText("00:00");

            mediaPlayer.setOnCompletionListener(mp -> {
                btnPlay.setText("재생");
                btnControllerPlay.setText("▶");
                seekBar.setProgress(0);
                tvCurrent.setText("00:00");
            });

            if (first) updateProgress();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String getRawPath() {
        int resId = R.raw.konan;
        return "android.resource://" + requireContext().getPackageName() + "/" + resId;
    }

    private void togglePlay() {
        if (mediaPlayer == null) return;
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            btnPlay.setText("재생");
            btnControllerPlay.setText("▶");
        } else {
            mediaPlayer.start();
            btnPlay.setText("정지");
            btnControllerPlay.setText("⏸");
            updateProgress();
        }
    }

    private void updateProgress() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    int cur = mediaPlayer.getCurrentPosition();
                    seekBar.setProgress(cur);
                    tvCurrent.setText(timeFormat(cur));
                    handler.postDelayed(this, 500);
                }
            }
        }, 500);
    }

    private String timeFormat(int ms) {
        int s = ms / 1000;
        int m = s / 60;
        s = s % 60;
        return String.format(Locale.getDefault(), "%02d:%02d", m, s);
    }

    private void releasePlayer() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        handler.removeCallbacksAndMessages(null);
        releasePlayer();
    }
}
