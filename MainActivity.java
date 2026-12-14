package com.example.a1130_xyn;
import com.example.a1130_xyn.SoundPagerAdapter;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import android.os.Bundle;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        SoundPagerAdapter adapter = new SoundPagerAdapter(this);
        viewPager.setAdapter(adapter);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position){
                case 0: tab.setText("SoundPool"); break;
                case 1: tab.setText("MediaPlayer"); break;
                case 2: tab.setText("Intent"); break;
                case 3: tab.setText("AudioTrack"); break;
            }
        }).attach();
    }
}
