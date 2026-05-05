package com.mygroup.elephantalert.ui; // ✅ Correct package

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mygroup.elephantalert.adapter.TipsAdapter; // ✅ Fixed import
import com.mygroup.elephantalert.databinding.ActivityTipsBinding; // ✅ Fixed import
import com.mygroup.elephantalert.model.Tip; // ✅ Fixed import
import java.util.ArrayList;
import java.util.List;

public class SafetyTipsActivity extends AppCompatActivity {
    private ActivityTipsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTipsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        loadMockTips();
    }

    private void loadMockTips() {
        List<Tip> tips = new ArrayList<>();
        tips.add(new Tip("Slow Down", "Reduce speed in forested areas, especially at dawn & dusk.", "🐘"));
        tips.add(new Tip("Honk Gently", "Use short honks to alert elephants. Avoid sudden loud noises.", "📢"));
        tips.add(new Tip("Never Block Path", "Elephants are unpredictable. Keep distance, never trap them.", "⚠️"));
        tips.add(new Tip("Use High Beam", "Switch to high beam at night to spot eye reflections early.", "🔦"));
        tips.add(new Tip("Reverse Safely", "If blocked, reverse slowly in a straight line. Do not panic.", "🔄"));

        binding.rvTips.setLayoutManager(new LinearLayoutManager(this));
        binding.rvTips.setAdapter(new TipsAdapter(tips));
    }
}