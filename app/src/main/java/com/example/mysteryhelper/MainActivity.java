package com.example.mysteryhelper;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mysteryhelper.databinding.ActivityMainBinding;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private String[] storyFragments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        storyFragments = getResources().getStringArray(R.array.story_fragments);
    }

    public void onClickMe(View v) {
        getFragment();
    }

    private void getFragment() {
        Random random = new Random();
        int randomIndex = random.nextInt(storyFragments.length);
        String randomFragment = storyFragments[randomIndex];
        binding.tvFragment.setText(randomFragment);
    }
}