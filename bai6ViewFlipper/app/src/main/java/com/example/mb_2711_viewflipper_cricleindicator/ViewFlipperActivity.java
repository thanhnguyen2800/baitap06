package com.example.mb_2711_viewflipper_cricleindicator;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ViewFlipper;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ViewFlipperActivity extends AppCompatActivity {
    ViewFlipper viewFlipperMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_flipper);
        viewFlipperMain = findViewById(R.id.viewFlipperMain);
        ActionViewFlipperMain();
    }

    private void ActionViewFlipperMain() {
        List<Integer> arrayListFlipper = new ArrayList<>();
        arrayListFlipper.add(R.drawable.image_placeholder_1);
        arrayListFlipper.add(R.drawable.image_placeholder_2);
        arrayListFlipper.add(R.drawable.image_placeholder_3);
        arrayListFlipper.add(R.drawable.image_placeholder_4);

        for (int drawableId : arrayListFlipper) {
            ImageView imageView = new ImageView(getApplicationContext());
            imageView.setImageResource(drawableId);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            viewFlipperMain.addView(imageView);
        }

        viewFlipperMain.setFlipInterval(3000);
        viewFlipperMain.setAutoStart(true);
        viewFlipperMain.setInAnimation(this, R.anim.slide_in_right);
        viewFlipperMain.setOutAnimation(this, R.anim.slide_out_right);
    }
}
