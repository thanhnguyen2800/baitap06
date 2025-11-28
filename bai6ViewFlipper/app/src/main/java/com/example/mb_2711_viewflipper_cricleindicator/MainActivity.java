package com.example.mb_2711_viewflipper_cricleindicator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnSlideImages, btnCircleIndicator, btnViewPager2, btnSliderView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSlideImages = findViewById(R.id.btnSlideImages);
        btnCircleIndicator = findViewById(R.id.btnCircleIndicator);
        btnViewPager2 = findViewById(R.id.btnViewPager2);
        btnSliderView = findViewById(R.id.btnSliderView);

        btnSlideImages.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ViewFlipperActivity.class));
            }
        });

        btnCircleIndicator.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, CircleIndicatorActivity.class));
            }
        });

        btnViewPager2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ViewPager2Activity.class));
            }
        });

        btnSliderView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, SliderViewActivity.class));
            }
        });
    }
}
