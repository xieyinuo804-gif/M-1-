package com.example.a1130_xyn;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class SoundPagerAdapter extends FragmentStateAdapter {

    public SoundPagerAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        Fragment fragment;
        switch (position){
            case 0:
                fragment = new SoundPoolFragment();
                break;
            case 1:
                fragment = new MediaPlayerFragment();
                break;
            case 2:
                fragment = new IntentFragment();
                break;
            case 3:
                fragment = new AudioTrackFragment();
                break;
            default:
                fragment = new SoundPoolFragment();
        }
        return fragment;
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
