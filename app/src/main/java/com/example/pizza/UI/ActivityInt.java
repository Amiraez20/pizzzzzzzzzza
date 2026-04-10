package com.example.pizza.UI;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizza.R;
import android.os.Handler;
import android.os.Looper;

public class ActivityInt extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activityint);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(ActivityInt.this, ListPizza.class));
            finish();
        }, 3000);
    }
}
