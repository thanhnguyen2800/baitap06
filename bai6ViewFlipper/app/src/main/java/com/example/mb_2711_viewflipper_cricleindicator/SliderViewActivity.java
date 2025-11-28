package com.example.mb_2711_viewflipper_cricleindicator;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import org.imaginativeworld.whynotimagecarousel.ImageCarousel;
import org.imaginativeworld.whynotimagecarousel.model.CarouselItem;

import java.util.ArrayList;
import java.util.List;

public class SliderViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slider_view);

        ImageCarousel carousel = findViewById(R.id.carousel);

        // The list of items to be displayed in the carousel.
        List<CarouselItem> list = new ArrayList<>();

        // Use mock data
        list.add(new CarouselItem("https://picsum.photos/400/220?random=5"));
        list.add(new CarouselItem("https://picsum.photos/400/220?random=6"));
        list.add(new CarouselItem("https://picsum.photos/400/220?random=7"));
        list.add(new CarouselItem("https://picsum.photos/400/220?random=8"));

        carousel.setData(list);

    }
}
